package id.arizona.ceritamo.models.responses

import androidx.compose.runtime.Immutable
import id.arizona.ceritamo.models.session.User
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Immutable
@Serializable
data class LoginResponse(
    @SerialName("error")
    val error: Boolean = false,
    @SerialName("message")
    val message: String = "",
    @SerialName("loginResult")
    val loginResult: User? = null,
)
