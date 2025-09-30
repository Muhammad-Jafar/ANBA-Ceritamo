package id.arizona.ceritamo.modules

import id.arizona.ceritamo.data.local.db.provideDb
import id.arizona.ceritamo.data.local.db.provideStoryDao
import id.arizona.ceritamo.data.local.db.provideStoryRemoteKeysDao
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Created by: Muhammad Jafar
 * At: 01.09.25
 * Reach me: 131.powerfull@gmail.com
 */

val databaseModule =
    module {
        single { provideDb(androidContext()) }
        single { provideStoryDao(get()) }
        single { provideStoryRemoteKeysDao(get()) }
    }
