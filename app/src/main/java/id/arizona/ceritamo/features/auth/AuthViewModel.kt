package id.arizona.ceritamo.features.auth

import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.arizona.ceritamo.data.remote.repositories.AuthRepo
import id.arizona.ceritamo.models.requests.LoginRequest
import id.arizona.ceritamo.models.requests.SignupRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.container

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

class AuthViewModel(
    private val authRepo: AuthRepo
) : ViewModel(),
    ContainerHost<AuthScreenState, AuthScreenSideEffect> {
    override val container: Container<AuthScreenState, AuthScreenSideEffect> =
        viewModelScope.container(AuthScreenState())

    val hasLogin = authRepo.isTokenExist

    fun setName(
        name: TextFieldValue
    ) = intent {
            reduce { state.copy(name = name) }
        }

    fun setEmail(
        email: TextFieldValue
    ) = intent {
            reduce { state.copy(email = email) }
        }

    fun setPassword(
        password: TextFieldValue
    ) = intent {
            reduce { state.copy(password = password) }
        }

    fun login(
        data: LoginRequest,
        gotoHome: () -> Unit,
    ) = intent {
        reduce { state.copy(isLoading = true) }

        authRepo.login(data)
            .onSuccess { message ->
                showMessage("success: $message")
                gotoHome { gotoHome() }
            }.onFailure { error ->
                showMessage("failure: ${error.message ?: "Check your connection"}")
            }
    }

    fun signup(
        data: SignupRequest,
        gotoLogin: () -> Unit
    ) = intent {
        reduce { state.copy(isLoading = true) }

        authRepo.signup(data)
            .onSuccess { message ->
                showMessage("success: $message")
                gotoLogin { gotoLogin() }
            }.onFailure { error ->
                showMessage("failure: ${error.message ?: "Check your connection"}")
            }
    }

    fun closeSnackbar() =
        intent {
            reduce { state.copy(snackbar = !state.snackbar) }
        }

    private fun gotoHome(
        goto: () -> Unit
    ) = intent {
        reduce { state.copy(email = TextFieldValue(text = ""), password = TextFieldValue(text = "")) }
        withContext(Dispatchers.Main) {
            delay(3_000L)
            goto()
        }
    }

    private fun gotoLogin(
        goto: () -> Unit
    ) = intent {
        reduce {
            state.copy(
                name = TextFieldValue(text = ""),
                email = TextFieldValue(text = ""),
                password = TextFieldValue(text = "")
            )
        }
        withContext(Dispatchers.Main) {
            delay(4_000L)
            goto()
        }
    }

    private fun showMessage(
        message: String
    ) = intent {
        reduce {
            state.copy(
                isLoading = false,
                snackbar = true,
                message = message,
            )
        }
        delay(5_000L)
        reduce {
            state.copy(
                snackbar = false,
                message = ""
            )
        }
    }

}
