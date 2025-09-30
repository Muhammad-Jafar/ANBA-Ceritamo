package id.arizona.ceritamo.components.utils

import android.util.Patterns
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshotFlow
import id.arizona.ceritamo.components.utils.FormType.EMAIL
import id.arizona.ceritamo.components.utils.FormType.PASSWORD
import id.arizona.ceritamo.components.utils.FormType.USERNAME
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

fun String.isUserNameValid() =
    this.matches(("^[a-zA-Z0-9._]+$").toRegex())

fun String.isEmailValid() =
    Patterns.EMAIL_ADDRESS.matcher(this).matches()

fun String.isPasswordValid() =
    this.length >= 8

enum class FormType {
    NONE,
    USERNAME,
    EMAIL,
    PASSWORD
}

@OptIn(FlowPreview::class)
@Composable
fun rememberFormValidated(
    type: FormType = FormType.NONE,
    value: String,
    delay: Long = 300L,
): State<Boolean> {
    val isError = rememberSaveable { mutableStateOf(false) }
    val latestValue by rememberUpdatedState(value)

    LaunchedEffect(Unit) {
        snapshotFlow { latestValue }
            .debounce(delay)
            .collect { latestWord ->
                when (type) {
                    USERNAME ->
                        isError.value = latestWord.let {
                            it.isNotBlank() && !it.isUserNameValid()
                        }

                    EMAIL ->
                        isError.value = latestWord.let {
                            it.isNotBlank() && !it.isEmailValid()
                        }

                    PASSWORD ->
                        isError.value = latestWord.let {
                            it.isNotBlank() && !it.isPasswordValid()
                        }

                    else -> isError.value = latestWord.isNotBlank()
                }
            }
    }

    return isError
}
