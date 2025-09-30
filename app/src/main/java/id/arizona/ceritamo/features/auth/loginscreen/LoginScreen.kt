package id.arizona.ceritamo.features.auth.loginscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.SSpacer
import id.arizona.ceritamo.components.units.XLSpacer
import id.arizona.ceritamo.components.utils.isEmailValid
import id.arizona.ceritamo.components.utils.isPasswordValid
import id.arizona.ceritamo.components.widgets.CLoadingButton
import id.arizona.ceritamo.components.widgets.CScaffold
import id.arizona.ceritamo.components.widgets.CSnackbar
import id.arizona.ceritamo.components.widgets.bounceClick
import id.arizona.ceritamo.components.widgets.vibrate
import id.arizona.ceritamo.features.auth.AuthScreenHeader
import id.arizona.ceritamo.features.auth.AuthScreenState
import id.arizona.ceritamo.features.auth.AuthViewModel
import id.arizona.ceritamo.features.auth.EmailTextFieldSection
import id.arizona.ceritamo.features.auth.PasswordTextFieldSection
import id.arizona.ceritamo.models.requests.LoginRequest
import org.koin.compose.viewmodel.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    gotoSignup: () -> Unit = {},
    gotoHome: () -> Unit = {},
) {
    val viewModel = koinViewModel<AuthViewModel>()
    val state by viewModel.collectAsState()
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .testTag("childLoginScreen")
            .then(modifier)
    ) {
        CScaffold(
            modifier = Modifier
                .padding(horizontal = LSpace),
            isConsumeInsets = true
        ) {
            AuthScreenHeader()
            LoginScreenContent(
                modifier = modifier.weight(.8F),
                viewModel = viewModel,
                state = state,
                gotoSignup = { gotoSignup() },
                gotoHome = { gotoHome() }
            )
        }

        CSnackbar(
            isShow = state.snackbar,
            message = state.message,
            onDismiss = { viewModel.closeSnackbar() }
        )
        context.vibrate(state.snackbar)

    }
}

@Composable
private fun LoginScreenContent(
    modifier: Modifier = Modifier,
    viewModel: AuthViewModel = koinViewModel(),
    state: AuthScreenState = AuthScreenState(),
    gotoSignup: () -> Unit,
    gotoHome: () -> Unit,
) {
    Column(
        modifier = modifier.then(modifier),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.log_screen_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )
        XLSpacer()
        EmailTextFieldSection(
            email = state.email,
            onEmailChange = { viewModel.setEmail(it) }
        )
        SSpacer()
        PasswordTextFieldSection(
            password = state.password,
            onPasswordChange = { viewModel.setPassword(it) }
        )
        XLSpacer()
        CLoadingButton(
            modifier = Modifier
                .testTag("loginButton"),
            title = R.string.log_screen_title,
            animateLoading = state.isLoading,
            isEnable = state.email.text.isEmailValid()
                    && state.password.text.isPasswordValid(),
            onClick = {
                val loginRequest = LoginRequest(
                    email = state.email.text,
                    password = state.password.text
                )
                viewModel.login(
                    data = loginRequest,
                    gotoHome = { gotoHome() }
                )
            }
        )

        ForSignup(
            gotoSignup = { gotoSignup() }
        )
    }
}

@Composable
private fun ForSignup(
    modifier: Modifier = Modifier,
    gotoSignup: () -> Unit
) {
    Row(
        modifier = modifier
            .wrapContentSize()
            .padding(vertical = LSpace),
    ) {
        Text(
            text = stringResource(R.string.log_screen_text_first_time),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        SSpacer()
        Text(
            modifier = modifier
                .wrapContentSize()
                .bounceClick { gotoSignup() },
            text = stringResource(R.string.log_screen_text_to_signup),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Medium,
            textDecoration = TextDecoration.Underline
        )
    }
}
