package io.github.andersonfds.breakingnews.ui.effects

import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLayoutInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalInspectionMode

@Composable
fun LoadMoreEffect(
    layoutInfo: LazyStaggeredGridLayoutInfo,
    buffer: Int = 3,
    onLoadMore: () -> Unit
) {
    if (LocalInspectionMode.current) {
        return
    }

    val shouldLoadMore by remember(layoutInfo) {
        derivedStateOf {
            val total = layoutInfo.totalItemsCount
            val lastVisible =
                layoutInfo.visibleItemsInfo.maxOfOrNull { it.index } ?: 0

            total > 0 && lastVisible >= total - buffer
        }
    }

    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore) {
            onLoadMore()
        }
    }
}