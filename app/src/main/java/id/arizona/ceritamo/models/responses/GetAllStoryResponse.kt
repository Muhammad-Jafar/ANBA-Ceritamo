package id.arizona.ceritamo.models.responses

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
data class GetAllStoryResponse(

    @SerialName("error")
    val error: Boolean = false,
    @SerialName("message")
    val message: String = "",
    @SerialName("listStory")
    val listStory: List<Story> = listOf(),
)
