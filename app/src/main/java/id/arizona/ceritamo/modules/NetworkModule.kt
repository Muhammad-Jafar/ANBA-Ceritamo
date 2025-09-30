package id.arizona.ceritamo.modules

import id.arizona.ceritamo.data.remote.ApiClient
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

val networkModule =
    module {
        includes(koinDispatcherModule)
        singleOf(::ApiClient)
        single { Json { ignoreUnknownKeys = true } }
    }
