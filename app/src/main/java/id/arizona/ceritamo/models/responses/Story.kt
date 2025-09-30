package id.arizona.ceritamo.models.responses

import androidx.compose.runtime.Immutable
import androidx.room.Entity
import androidx.room.PrimaryKey
import id.arizona.ceritamo.data.local.db.EntityName.STORY_TABLE
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Immutable
@Serializable
@Entity(tableName = STORY_TABLE)
data class Story(
    @PrimaryKey
    @SerialName("id")
    val id: String = "",
    @SerialName("name")
    val name: String = "",
    @SerialName("description")
    val description: String = "",
    @SerialName("photoUrl")
    val photoUrl: String = "",
    @SerialName("createdAt")
    val createdAt: String = "",
    @SerialName("lat")
    val lat: Double? = null,
    @SerialName("lon")
    val lon: Double? = null,
)
