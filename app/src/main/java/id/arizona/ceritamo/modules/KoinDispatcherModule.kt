package id.arizona.ceritamo.modules

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.dsl.module

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

val koinDispatcherModule =
    module {
        single { Dispatchers.IO }
        single { CoroutineScope(SupervisorJob() + Dispatchers.IO) }
    }
