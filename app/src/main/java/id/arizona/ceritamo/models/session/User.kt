package id.arizona.ceritamo.models.session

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
data class User(
    @SerialName("userId")
    val userId: String = "",
    @SerialName("name")
    val name: String = "",
    @SerialName("token")
    val token: String = "",
    @SerialName("email")
    val email: String = "",
    @SerialName("theme")
    val theme: String = "auto",
    @SerialName("lang")
    val lang: String = "ind",
)
