package id.arizona.ceritamo.modules

import id.arizona.ceritamo.features.auth.AuthViewModel
import id.arizona.ceritamo.features.home.HomeViewModel
import id.arizona.ceritamo.features.profile.ProfileViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

val viewModelModule =
    module {
        viewModelOf(::AuthViewModel)
        viewModelOf(::HomeViewModel)
        viewModelOf(::ProfileViewModel)
    }
