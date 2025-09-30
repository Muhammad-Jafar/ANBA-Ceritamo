package id.arizona.ceritamo.features.auth.welcomescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.SSpace
import id.arizona.ceritamo.components.units.XLSpacer
import id.arizona.ceritamo.components.units.XXLSpacer
import id.arizona.ceritamo.components.units.XlSpace
import id.arizona.ceritamo.components.widgets.CFilledButton
import id.arizona.ceritamo.components.widgets.COutlineButton
import id.arizona.ceritamo.components.widgets.CScaffold

/**
 * Created by: Muhammad Jafar
 * At: 28.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    gotoLogin: () -> Unit,
    gotoSignup: () -> Unit,
) {
    Box(modifier = Modifier
        .testTag("childWelcomeScreen")
        .then(modifier)) {
        CScaffold {
            OnboardingSection(modifier = Modifier.weight(.7F))
            WelcomeScreenContent(
                gotoLogin = { gotoLogin() },
                gotoSignup = { gotoSignup() }
            )
        }
    }
}

@Composable
private fun WelcomeScreenContent(
    modifier: Modifier = Modifier,
    gotoLogin: () -> Unit,
    gotoSignup: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(XlSpace)
            .navigationBarsPadding()
            .then(modifier),
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                text = stringResource(R.string.wel_screen_title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = stringResource(R.string.wel_screen_desc),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Normal,
            )
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            XXLSpacer()
            CFilledButton(
                modifier = Modifier
                    .testTag("toLoginScreenButton"),
                title = R.string.wel_screen_login,
                onClick = { gotoLogin() }
            )
            Text(
                modifier = Modifier.padding(vertical = SSpace),
                text = stringResource(R.string.wel_screen_or),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Normal,
            )
            COutlineButton(
                title = R.string.wel_screen_signup,
                onClick = { gotoSignup() }
            )
        }
        XLSpacer()
    }
}
