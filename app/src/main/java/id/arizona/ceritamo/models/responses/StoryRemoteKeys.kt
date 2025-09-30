package id.arizona.ceritamo.models.responses

import androidx.room.Entity
import androidx.room.PrimaryKey
import id.arizona.ceritamo.data.local.db.EntityName.STORY_REMOTE_KEY_TABLE

/**
 * Created by: Muhammad Jafar
 * At: 01.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Entity(tableName = STORY_REMOTE_KEY_TABLE)
data class StoryRemoteKeys(
    @PrimaryKey val id: String,
    val prevKey: Int?,
    val nextKey: Int?,
)
