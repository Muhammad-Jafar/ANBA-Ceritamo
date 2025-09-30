package id.arizona.ceritamo.features.home.detail

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.arizona.ceritamo.components.widgets.CScaffold
import id.arizona.ceritamo.features.home.HomeViewModel
import id.arizona.ceritamo.models.requests.GetStoryByIdRequest
import id.arizona.ceritamo.models.uistate.DetailUiState
import id.arizona.ceritamo.models.uistate.UiState.Loading
import id.arizona.ceritamo.models.uistate.UiState.Success
import org.koin.androidx.compose.koinViewModel

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun DetailStoryScreen(
    modifier: Modifier = Modifier,
    goback: () -> Unit,
    storyId: String,
) {
    val viewModel = koinViewModel<HomeViewModel>()
    val storyId = GetStoryByIdRequest(storyId)
    val getStoryById by viewModel.storyById.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.getStoryById(storyId)
    }

    CScaffold(
        modifier = Modifier
            .navigationBarsPadding()
            .then(modifier),
        isScrollable = true
    ) {
        DetailContent(
            state = getStoryById,
            goback = goback,
        )
    }

    BackHandler { goback() }
}

@Composable
private fun DetailContent(
    state: DetailUiState,
    goback: () -> Unit,
) {
    when (state) {
        is Loading -> DetailLayoutLoading()
        is Success -> DetailLayoutFilled(
            story = state.data,
            goback = goback,
        )

        else -> DetailLayoutError()
    }
}
