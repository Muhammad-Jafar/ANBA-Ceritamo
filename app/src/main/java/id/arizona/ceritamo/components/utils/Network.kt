package id.arizona.ceritamo.components.utils

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.auth.authProvider
import io.ktor.client.plugins.auth.providers.BearerAuthProvider
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.request
import io.ktor.client.request.url
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.content.PartData
import io.ktor.http.contentType

/**
 * Created by: Muhammad Jafar
 * At: 01.09.25
 * Reach me: 131.powerfull@gmail.com
 */

enum class Method {
    GET,
    POST,
}

suspend inline fun <reified T> HttpClient.handle(
    block: HttpClient.() -> HttpResponse
): Result<T> = try {
    val response = block(this)

    when (response.status) {
        HttpStatusCode.OK,
        HttpStatusCode.Created,
        HttpStatusCode.BadRequest,
        HttpStatusCode.Unauthorized,
        HttpStatusCode.RequestTimeout,
        HttpStatusCode.BadGateway,
        HttpStatusCode.PayloadTooLarge -> Result.success(response.body())

        else -> Result.failure(Exception("Unhandled ${response.status}: ${response.bodyAsText()}"))

    }
} catch (e: Exception) {
    Result.failure(e)
}

suspend inline fun <reified T> HttpClient.getResult(
    method: Method,
    url: String,
    bodyRequest: HttpRequestBuilder.() -> Unit = {},
): Result<T> = handle {
    request {
        this.method = when (method) {
            Method.GET -> HttpMethod.Get
            Method.POST -> HttpMethod.Post
        }
        this.url(url)
        contentType(ContentType.Application.Json)
        bodyRequest()
    }
}

suspend inline fun <reified T> HttpClient.getResultWithFile(
    url: String,
    formData: List<PartData>
): Result<T> = handle {
    submitFormWithBinaryData(
        url = url,
        formData = formData
    )
}

fun HttpClient.inivalidateToken() =
    authProvider<BearerAuthProvider>()?.clearToken()
