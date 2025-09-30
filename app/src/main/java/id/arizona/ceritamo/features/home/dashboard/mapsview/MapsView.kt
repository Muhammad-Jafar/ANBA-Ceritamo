package id.arizona.ceritamo.features.home.dashboard.mapsview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import id.arizona.ceritamo.features.home.HomeScreenState
import id.arizona.ceritamo.features.home.HomeViewModel
import id.arizona.ceritamo.models.responses.Story
import org.koin.compose.viewmodel.koinViewModel

/**
 * Created by: Muhammad Jafar
 * At: 02.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun CMapsView(
    data: LazyPagingItems<Story>,
    state: HomeScreenState,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val stories by remember {
        derivedStateOf {
            data.itemSnapshotList.items.filter { item ->
                item.lat != null
                        && item.lon != null
                        && item.lat in -90.0..90.0
                        && item.lon in -180.0..180.0
            }
        }
    }

    when (data.loadState.refresh) {
        is LoadState.Loading -> MapsLayoutLoading()
        is LoadState.Error -> MapsLayoutError()
        is LoadState.NotLoading ->
            MapsLayoutFilled(
                stories = stories,
                state = state,
                viewModel = viewModel
            )

    }
}
