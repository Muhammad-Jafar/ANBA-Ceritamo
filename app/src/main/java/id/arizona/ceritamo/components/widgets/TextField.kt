@file:OptIn(FlowPreview::class)

package id.arizona.ceritamo.components.widgets

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Density
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.icons.CIcons
import id.arizona.ceritamo.components.units.LargeRounded
import id.arizona.ceritamo.components.utils.FormType
import id.arizona.ceritamo.components.utils.rememberFormValidated
import kotlinx.coroutines.FlowPreview

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun CUsernameTextField(
    @StringRes placeholder: Int? = null,
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
) {
    val isUserNameError by rememberFormValidated(
        type = FormType.USERNAME,
        value = value.text,
    )

    CompositionLocalProvider(
        LocalDensity provides Density(
            density = LocalDensity.current.density,
            fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.25F),
        )
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("usernameTextField"),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ),
            shape = LargeRounded,
            value = value,
            placeholder = {
                if (placeholder != null) {
                    Text(text = stringResource(placeholder))
                }
            },
            supportingText = {
                if (isUserNameError) {
                    Text(
                        text = stringResource(R.string.form_validation_username),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            onValueChange = { onValueChange(it) },
            isError = isUserNameError,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
        )
    }
}

@Composable
fun CEmailTextField(
    @StringRes placeholder: Int? = null,
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
) {
    val isEmailError by rememberFormValidated(
        type = FormType.EMAIL,
        value = value.text
    )

    CompositionLocalProvider(
        LocalDensity provides Density(
            density = LocalDensity.current.density,
            fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.25F),
        )
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("emailTextField"),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ),
            shape = LargeRounded,
            value = value,
            placeholder = {
                if (placeholder != null) {
                    Text(text = stringResource(id = placeholder))
                }
            },
            supportingText = {
                if (isEmailError) {
                    Text(
                        text = stringResource(R.string.form_validation_email),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            onValueChange = { onValueChange(it) },
            isError = isEmailError,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
        )
    }
}

@Composable
fun CPasswordTextField(
    @StringRes placeholder: Int? = null,
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    val isPasswordError by rememberFormValidated(
        type = FormType.PASSWORD,
        value = value.text
    )

    CompositionLocalProvider(
        LocalDensity provides Density(
            density = LocalDensity.current.density,
            fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.25F),
        )
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("passwordTextField"),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ),
            shape = LargeRounded,
            value = value,
            placeholder = {
                if (placeholder != null) {
                    Text(text = stringResource(id = placeholder))
                }
            },
            supportingText = {
                if (isPasswordError) {
                    Text(
                        text = stringResource(R.string.form_validation_password),
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            onValueChange = { onValueChange(it) },
            isError = isPasswordError,
            visualTransformation =
                if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
            trailingIcon = {
                val image = if (passwordVisible) {
                    CIcons.visibilityOn
                } else {
                    CIcons.visibilityOff
                }

                IconButton(
                    onClick = { passwordVisible = !passwordVisible }
                ) {
                    Icon(
                        painter = painterResource(image),
                        contentDescription = null
                    )
                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = { keyboardController?.hide() }
            )
        )
    }
}

@Composable
fun CTextField(
    modifier: Modifier = Modifier,
    @StringRes placeholder: Int? = null,
    testTag: String = "",
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    maxLines: Int = 1,
) {
    CompositionLocalProvider(
        LocalDensity provides Density(
            density = LocalDensity.current.density,
            fontScale = LocalDensity.current.fontScale.coerceIn(1F, 1.25F),
        )
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .testTag(testTag)
                .then(modifier),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
            ),
            shape = LargeRounded,
            value = value,
            placeholder = {
                if (placeholder != null) {
                    Text(text = stringResource(id = placeholder))
                }
            },
            onValueChange = { onValueChange(it) },
            maxLines = maxLines,
        )
    }
}
