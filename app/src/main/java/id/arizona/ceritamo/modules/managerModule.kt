package id.arizona.ceritamo.modules

import id.arizona.ceritamo.data.local.SessionManager
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Created by: Muhammad Jafar
 * At: 04.09.25
 * Reach me: 131.powerfull@gmail.com
 */

val managerModule =
    module {
        singleOf(::SessionManager)
    }
