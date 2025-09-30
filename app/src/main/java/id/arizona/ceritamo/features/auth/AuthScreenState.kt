package id.arizona.ceritamo.features.auth

import androidx.compose.ui.text.input.TextFieldValue

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

data class AuthScreenState(
    val name: TextFieldValue = TextFieldValue(),
    val email: TextFieldValue = TextFieldValue(),
    val password: TextFieldValue = TextFieldValue(),
    val isLoading: Boolean = false,
    val snackbar: Boolean = false,
    val isError: Boolean = false,
    val message: String = "",
    val gotoHome: Boolean = false,
    val gotoLogin: Boolean = false,
    val isLogin: Boolean = false,
)

sealed class AuthScreenSideEffect
