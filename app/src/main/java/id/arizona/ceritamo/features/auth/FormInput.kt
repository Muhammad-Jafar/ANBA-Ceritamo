package id.arizona.ceritamo.features.auth

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.widgets.CEmailTextField
import id.arizona.ceritamo.components.widgets.CPasswordTextField
import id.arizona.ceritamo.components.widgets.CUsernameTextField

/**
 * Created by: Muhammad Jafar
 * At: 02.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun NameTextFieldSection(
    name: TextFieldValue,
    onNameChage: (TextFieldValue) -> Unit,
) {
    Text(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("nameTextField"),
        text = stringResource(R.string.log_screen_text_name),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Start
    )
    SSpacer()
    CUsernameTextField(
        value = name,
        placeholder = R.string.log_screen_textfield_name,
        onValueChange = { onNameChage(it) }
    )
}

@Composable
fun EmailTextFieldSection(
    email: TextFieldValue,
    onEmailChange: (TextFieldValue) -> Unit,
) {
    Text(
        modifier = Modifier.fillMaxWidth(),
        text = stringResource(R.string.log_screen_text_email),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Start
    )
    SSpacer()
    CEmailTextField(
        value = email,
        placeholder = R.string.log_screen_textfield_email,
        onValueChange = { onEmailChange(it) }
    )
}

@Composable
fun PasswordTextFieldSection(
    password: TextFieldValue,
    onPasswordChange: (TextFieldValue) -> Unit,
) {
    Text(
        modifier = Modifier.fillMaxWidth(),
        text = stringResource(R.string.log_screen_text_password),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurface,
        fontWeight = FontWeight.Medium,
        textAlign = TextAlign.Start
    )
    SSpacer()
    CPasswordTextField(
        value = password,
        placeholder = R.string.log_screen_textfield_password,
        onValueChange = { onPasswordChange(it) }
    )
}
