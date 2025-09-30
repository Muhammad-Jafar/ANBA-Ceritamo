package id.arizona.ceritamo.models.responses

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Immutable
@Serializable
data class PostStoryResponse(
    @SerialName("error")
    val error: Boolean = false,
    @SerialName("message")
    val message: String = "",
)
