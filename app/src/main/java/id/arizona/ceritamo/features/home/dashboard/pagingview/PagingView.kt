package id.arizona.ceritamo.features.home.dashboard.pagingview

import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import id.arizona.ceritamo.components.widgets.CLazyStaggeredGrid
import id.arizona.ceritamo.features.home.dashboard.ItemFilled
import id.arizona.ceritamo.features.home.dashboard.pagingview.PagingLayoutState.*
import id.arizona.ceritamo.models.responses.Story

/**
 * Created by: Muhammad Jafar
 * At: 04.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun PagingView(
    getAllStory: LazyPagingItems<Story>,
    gotoDetail: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val refreshState = rememberPullToRefreshState()

    PullToRefreshBox(
        modifier = modifier,
        isRefreshing = getAllStory.loadState.refresh is LoadState.Loading,
        onRefresh = { getAllStory.refresh() },
        state = refreshState,
        indicator = {
            Indicator(
                modifier = Modifier.align(Alignment.TopCenter),
                isRefreshing = getAllStory.loadState.refresh is LoadState.Loading,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                state = refreshState
            )
        }
    ) {
        PagingBaseLayout(
            data = getAllStory,
        ) {
            ItemFilled(
                story = it,
                gotoDetail = gotoDetail,
            )
        }
    }
}

@Composable
fun <T : Any> PagingBaseLayout(
    data: LazyPagingItems<T>,
    content: @Composable (T) -> Unit
) {
    val state = rememberLazyStaggeredGridState()
    val pagingState = data.loadState

    with(pagingState) {
        when {
            refresh is LoadState.NotLoading && data.itemCount < 1 ->
                PagingLayoutRefreshEmpty()

            refresh is LoadState.Loading && data.itemCount < 1 ->
                PagingLayoutRefreshLoading()

            refresh is LoadState.Loading ->
                PagingLayoutRefreshLoading()

            refresh is LoadState.Error ->
                PagingLayoutRefreshError()

            hasError -> PagingLayoutRefreshError()
            else -> {
                CLazyStaggeredGrid(
                    gridState = state
                ) {
                    items(data.itemCount) { index ->
                        val item = data[index]
                        item?.let { content(it) }
                    }

                    with(pagingState) {
                        when {
                            refresh is LoadState.Loading && data.itemCount > 0 ->
                                pagingLayoutState(LOADING)

                            append is LoadState.Error ->
                                pagingLayoutState(ERROR)

                            append is LoadState.Loading ->
                                pagingLayoutState(LOADING)
                        }
                    }
                }
            }
        }
    }
}

enum class PagingLayoutState {
    LOADING,
    ERROR,
}

fun LazyStaggeredGridScope.pagingLayoutState(
    state: PagingLayoutState = LOADING,
    span: StaggeredGridItemSpan = StaggeredGridItemSpan.SingleLane,
) {
    when (state) {
        ERROR -> item(span = span) { PagingLayoutAppendError() }
        else -> item(span = span) { PagingLayoutAppendLoading() }
    }
}
