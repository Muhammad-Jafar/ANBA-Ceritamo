package id.arizona.ceritamo.components.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import id.arizona.ceritamo.components.units.AdaptiveMediumViewSize
import id.arizona.ceritamo.components.units.XSSpace

/**
 * Created by: Muhammad Jafar
 * At: 30.08.25
 * Reach me: 131.powerfull@gmail.com
 */

@Composable
fun CLazyStaggeredGrid(
    modifier: Modifier = Modifier,
    gridState: LazyStaggeredGridState = rememberLazyStaggeredGridState(),
    content: LazyStaggeredGridScope.() -> Unit,
) {
    LazyVerticalStaggeredGrid(
        modifier = Modifier
            .fillMaxSize()
            .then(modifier),
        state = gridState,
        columns = StaggeredGridCells.Adaptive(AdaptiveMediumViewSize),
        contentPadding = PaddingValues(XSSpace),
        verticalItemSpacing = XSSpace,
        horizontalArrangement = Arrangement.spacedBy(XSSpace),
        content = content
    )
}
