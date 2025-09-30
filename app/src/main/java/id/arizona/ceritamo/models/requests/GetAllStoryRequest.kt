package id.arizona.ceritamo.models.requests

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Immutable
@Serializable
data class GetAllStoryRequest(
    @SerialName("page")
    val page: String = "1",
    @SerialName("size")
    val size: String =  "10",
    @SerialName("location")
    val location: String = "1",
)
