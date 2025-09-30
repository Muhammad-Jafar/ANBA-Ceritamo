package id.arizona.ceritamo.models.requests

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Immutable
@Serializable
data class LoginRequest(
    @SerialName("email")
    val email: String = "",
    @SerialName("password")
    val password: String = "",
)
