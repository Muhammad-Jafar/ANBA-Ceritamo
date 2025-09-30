package id.arizona.ceritamo.features.home.dashboard.pagingview

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.arizona.ceritamo.components.units.LSpace
import id.arizona.ceritamo.components.units.XlSpace
import id.arizona.ceritamo.components.widgets.CLazyStaggeredGrid
import id.arizona.ceritamo.features.home.dashboard.ItemEmpty
import id.arizona.ceritamo.features.home.dashboard.ItemError
import id.arizona.ceritamo.features.home.dashboard.ItemLoading

/**
 * Created by: Muhammad Jafar
 * At: 04.09.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun PagingLayoutRefreshLoading() {
    CLazyStaggeredGrid {
        items(10) {
            ItemLoading()
        }
    }
}

@Composable
fun PagingLayoutRefreshEmpty() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item { ItemEmpty() }
    }
}

@Composable
fun PagingLayoutRefreshError() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item { ItemError() }
    }
}

@Composable
fun PagingLayoutAppendLoading() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .size(XlSpace),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(LSpace),
            strokeWidth = 2.dp
        )
    }
}

@Composable
fun PagingLayoutAppendError() {
    ItemError()
}
