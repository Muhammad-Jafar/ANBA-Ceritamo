package id.arizona.ceritamo.data.remote

import android.annotation.SuppressLint
import id.arizona.ceritamo.components.utils.inivalidateToken
import id.arizona.ceritamo.data.local.SessionManager
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.http.headers
import io.ktor.serialization.kotlinx.json.json
import java.security.cert.X509Certificate
import javax.net.ssl.X509TrustManager
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

class ApiClient(
    private val session: SessionManager
) {
    private var tokenFromLogin: String? = null

    fun retrieveToken(token: String) =
        runBlocking {
            tokenFromLogin = token
        }

    fun invalidateToken() = build.inivalidateToken()

    val build by lazy {
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(
                    json =
                        Json {
                            prettyPrint = true
                            isLenient = true
                            ignoreUnknownKeys = true
                            explicitNulls = false
                        },
                    contentType = ContentType.Application.Json
                )
            }
            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.HEADERS
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 10_000L
                connectTimeoutMillis = 10_000L
                socketTimeoutMillis = 10_000L
            }
            install(HttpRequestRetry) {
                retryOnExceptionOrServerErrors(maxRetries = 3)
                exponentialDelay()
            }
            install(Auth) {
                bearer {
                    loadTokens {
                        BearerTokens(tokenFromLogin ?: session.getToken(), "")
                    }
                    refreshTokens {
                        BearerTokens(tokenFromLogin!!, "")
                    }
                }
            }
            defaultRequest {
                headers {
                    append(HttpHeaders.ContentType, "application/json")
                }
                url { protocol = URLProtocol.HTTPS }
            }
            engine {
                https {
                    trustManager =
                        @SuppressLint("CustomX509TrustManager")
                        object : X509TrustManager {
                            @SuppressLint("TrustAllX509TrustManager")
                            override fun checkClientTrusted(
                                chain: Array<out X509Certificate>?,
                                authType: String?,
                            ) {
                            }

                            @SuppressLint("TrustAllX509TrustManager")
                            override fun checkServerTrusted(
                                chain: Array<out X509Certificate>?,
                                authType: String?,
                            ) {
                            }

                            override fun getAcceptedIssuers(): Array<X509Certificate>? = null
                        }
                }
            }
        }
    }

}
