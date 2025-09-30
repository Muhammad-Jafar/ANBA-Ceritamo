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
data class GetStoryByIdRequest(
    @SerialName("id")
    val id: String = "",
)
