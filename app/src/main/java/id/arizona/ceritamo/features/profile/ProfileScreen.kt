package id.arizona.ceritamo.features.profile

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.arizona.ceritamo.components.widgets.CScaffoldScreen
import org.koin.compose.viewmodel.koinViewModel

/**
 * Created by: Muhammad Jafar
 * At: 31.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    goback: () -> Unit,
    gotoWelcome: () -> Unit,
) {
    val viewModel = koinViewModel<ProfileViewModel>()
    val state by viewModel.container.stateFlow.collectAsStateWithLifecycle()
    val session by viewModel.getSession.collectAsStateWithLifecycle()

    CScaffoldScreen(
        modifier = Modifier.then(modifier),
        goback = goback,
        isScrollable = true,
    ) {
        ProfileHeader(session)
        Logout(
            viewModel = viewModel,
            state = state,
            gotoWelcome = gotoWelcome,
        )
    }

    BackHandler { goback() }
}
