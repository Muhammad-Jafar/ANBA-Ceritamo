package id.arizona.ceritamo.data.remote.repositories

import id.arizona.ceritamo.BuildConfig.CLIENT_API
import id.arizona.ceritamo.components.utils.Method.POST
import id.arizona.ceritamo.components.utils.getResult
import id.arizona.ceritamo.data.remote.ApiClient
import id.arizona.ceritamo.data.local.SessionManager
import id.arizona.ceritamo.models.contracts.AuthRepository
import id.arizona.ceritamo.models.requests.LoginRequest
import id.arizona.ceritamo.models.requests.SignupRequest
import id.arizona.ceritamo.models.responses.LoginResponse
import id.arizona.ceritamo.models.responses.SignupResponse
import id.arizona.ceritamo.models.session.User
import io.ktor.client.request.setBody

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

class AuthRepo(
    private val client: ApiClient,
    private val session: SessionManager
) : AuthRepository {
    val isTokenExist = session.isTokenExist()

    override suspend fun login(loginRequest: LoginRequest): Result<String> =
        client.build
            .getResult<LoginResponse>(
                method = POST,
                url = "$CLIENT_API/login"
            ) { setBody(loginRequest) }
            .mapCatching { response ->
                when (response.loginResult) {
                    null -> throw Exception(response.message)
                    else -> {
                        with(response.loginResult) {
                            val user = User(
                                name = name,
                                userId = userId,
                                token = token,
                                email = loginRequest.email,
                            )
                            session.store(user)
                            client.retrieveToken(token)
                        }

                        response.message
                    }
                }
            }

    override suspend fun signup(signupRequest: SignupRequest): Result<String> =
        client.build
            .getResult<SignupResponse>(
                method = POST,
                url = "$CLIENT_API/register"
            ) { setBody(signupRequest) }
            .mapCatching { response ->
                when (response.error) {
                    true -> throw Exception(response.message)
                    else -> response.message
                }
            }

}
