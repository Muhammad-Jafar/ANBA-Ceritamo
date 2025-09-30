package id.arizona.ceritamo.features.home.dashboard

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import id.arizona.ceritamo.R
import id.arizona.ceritamo.components.units.MIconSize
import id.arizona.ceritamo.components.units.XlSpace
import id.arizona.ceritamo.components.widgets.CScaffold
import id.arizona.ceritamo.components.widgets.CSnackbar
import id.arizona.ceritamo.features.home.HomeScreenState
import id.arizona.ceritamo.features.home.HomeViewModel
import id.arizona.ceritamo.features.home.dashboard.mapsview.CMapsView
import id.arizona.ceritamo.features.home.dashboard.pagingview.PagingView
import id.arizona.ceritamo.models.responses.Story
import org.koin.compose.viewmodel.koinViewModel

/**
 * Created by: Muhammad Jafar
 * At: 29.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    gotoDetailStory: (String) -> Unit,
    gotoProfile: () -> Unit,
    gotoAddStory: () -> Unit,
) {
    val viewModel = koinViewModel<HomeViewModel>()
    val state by viewModel.container.stateFlow.collectAsStateWithLifecycle()
    val getAllStory = viewModel.getAllStory.collectAsLazyPagingItems()
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { 2 })

    Box(
        modifier = Modifier.then(modifier),
    ) {
        HorizontalPager(
            state = pagerState,
            pageSize = PageSize.Fill
        ) { page ->
            when (page) {
                0 -> HomeScreen(
                    getAllStory = getAllStory,
                    gotoProfile = gotoProfile,
                    gotoDetailStory = gotoDetailStory,
                    gotoAddStory = gotoAddStory,
                )

                else -> MapsScreen(
                    state = state,
                    viewModel = viewModel,
                    getAllStory = getAllStory,
                )
            }
        }
        CSnackbar(
            isShow = state.snackbar,
            message = state.message,
            onDismiss = { viewModel.showSnackbar() }
        )
    }

}

@Composable
fun HomeScreen(
    getAllStory: LazyPagingItems<Story>,
    gotoProfile: () -> Unit,
    gotoDetailStory: (String) -> Unit,
    gotoAddStory: () -> Unit,
) {
    Box(
        modifier = Modifier
            .navigationBarsPadding(),
    ) {
        CScaffold(
            isConsumeInsets = true
        ) {
            HomeHeader(
                gotoProfile = { gotoProfile() },
            )
            PagingView(
                getAllStory = getAllStory,
                gotoDetail = gotoDetailStory,
            )
        }
        ExtendedFloatingActionButton(
            modifier = Modifier
                .testTag("toaddStoryScreen")
                .align(Alignment.BottomEnd)
                .padding(bottom = MIconSize, end = XlSpace),
            onClick = { gotoAddStory() },
            icon = {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Floating action button."
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.add_story_screen_title),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        )
    }
}

@Composable
fun MapsScreen(
    state: HomeScreenState,
    viewModel: HomeViewModel = koinViewModel(),
    getAllStory: LazyPagingItems<Story>,
) {
    CScaffold {
        CMapsView(
            data = getAllStory,
            state = state,
            viewModel = viewModel
        )
    }

}
