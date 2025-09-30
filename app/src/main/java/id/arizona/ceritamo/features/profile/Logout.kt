package id.arizona.ceritamo.features.profile

import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.widgets.CBottomSheetDialog
import id.arizona.ceritamo.components.widgets.CFilledButton
import org.koin.compose.viewmodel.koinViewModel

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun Logout(
    viewModel: ProfileViewModel = koinViewModel(),
    state: ProfileScreenState,
    gotoWelcome: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState()

    CFilledButton(
        modifier = Modifier.testTag("toLogoutButton"),
        title = R.string.logout_label,
        onClick = { viewModel.openLogoutDialog() },
    )

    if (state.logout) {
        CBottomSheetDialog(
            title = R.string.logout_title,
            desc = R.string.logout_desc,
            positiveButtonLabel = R.string.logout_button,
            isSingleButton = false,
            isHaveNegativeButton = true,
            bottomSheetState = sheetState,
            onDissmiss = { viewModel.closeLogoutDialog() },
            action = { viewModel.logout(gotoWelcome) }
        )
    }
}
