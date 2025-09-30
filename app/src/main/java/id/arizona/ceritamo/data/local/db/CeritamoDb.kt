package id.arizona.ceritamo.data.local.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import id.arizona.ceritamo.models.responses.Story
import id.arizona.ceritamo.models.responses.StoryRemoteKeys
import id.arizona.ceritamo.data.local.db.EntityName.DATABASE_NAME

/**
 * Created by: Muhammad Jafar
 * At: 01.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Database(
    entities = [
        Story::class,
        StoryRemoteKeys::class,
    ],
    version = 1,
    exportSchema = false
)
abstract class CeritamoDb : RoomDatabase() {
    abstract fun StoryDao(): StoryDao
    abstract fun StoryRemoteKeysDao(): StoryRemoteKeysDao
}

fun provideDb(context: Context) =
    Room.databaseBuilder(
        context = context,
        klass = CeritamoDb::class.java,
        name = DATABASE_NAME
    ).allowMainThreadQueries()
        .fallbackToDestructiveMigration(false)
        .build()

fun provideStoryDao(db: CeritamoDb) = db.StoryDao()
fun provideStoryRemoteKeysDao(db: CeritamoDb) = db.StoryRemoteKeysDao()
