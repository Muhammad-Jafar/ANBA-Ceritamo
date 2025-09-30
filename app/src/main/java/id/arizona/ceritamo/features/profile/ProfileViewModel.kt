package id.arizona.ceritamo.features.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.arizona.ceritamo.components.utils.mapWithStateInWhileSubscribed
import id.arizona.ceritamo.data.remote.repositories.ProfileRepo
import id.arizona.ceritamo.models.session.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.container

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

class ProfileViewModel(
    private val repo: ProfileRepo,
) : ViewModel(),
    ContainerHost<ProfileScreenState, ProfileScreenSideEffect> {
    override val container: Container<ProfileScreenState, ProfileScreenSideEffect> =
        viewModelScope.container(ProfileScreenState())

    val getSession = repo.getSession()
        .mapWithStateInWhileSubscribed(User())

    fun logout(
        gotoWelcome: () -> Unit
    ) = intent {
        repo.logout()
        delay(800L)

        withContext(Dispatchers.Main) {
            gotoWelcome()
        }
    }

    fun openLogoutDialog() =
        intent {
            reduce { state.copy(logout = true) }
        }

    fun closeLogoutDialog() =
        intent {
            reduce { state.copy(logout = false) }
        }

}
