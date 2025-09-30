package id.arizona.ceritamo.models.contracts

import id.arizona.ceritamo.models.requests.LoginRequest
import id.arizona.ceritamo.models.requests.SignupRequest

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

interface AuthRepository {
    suspend fun login(loginRequest: LoginRequest): Result<String>
    suspend fun signup(signupRequest: SignupRequest): Result<String>

}
