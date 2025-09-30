package id.arizona.ceritamo.modules

import id.arizona.ceritamo.data.remote.repositories.AuthRepo
import id.arizona.ceritamo.data.remote.repositories.HomeRepo
import id.arizona.ceritamo.data.remote.repositories.ProfileRepo
import id.arizona.ceritamo.models.contracts.AuthRepository
import id.arizona.ceritamo.models.contracts.HomeRepository
import id.arizona.ceritamo.models.contracts.ProfileRepository
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

val repositoryModule =
    module {
        singleOf(::AuthRepo) { bind<AuthRepository>() }
        singleOf(::HomeRepo) { bind<HomeRepository>() }
        singleOf(::ProfileRepo) { bind<ProfileRepository>() }
    }
