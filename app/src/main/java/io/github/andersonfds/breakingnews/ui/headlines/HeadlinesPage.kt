package io.github.andersonfds.breakingnews.ui.headlines

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.ui.components.HeadlineCard
import io.github.andersonfds.breakingnews.ui.effects.LoadMoreEffect
import io.github.andersonfds.breakingnews.ui.effects.StatusBarIconsDarkEffect
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HeadlinesRoute(
    viewModel: HeadlinesViewModel = koinViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    HeadlinesPage(
        state = state,
        onLoadMore = { viewModel.onLoadMore() },
    )
}

@Composable
private fun HeadlinesPage(
    state: HeadlinesPageState,
    onLoadMore: () -> Unit = {},
) {
    val columns = when (LocalConfiguration.current.orientation) {
        Configuration.ORIENTATION_LANDSCAPE -> 3
        else -> 2
    }

    val padding = WindowInsets.safeDrawing.asPaddingValues()
    val gridState = rememberLazyStaggeredGridState()

    Box(modifier = Modifier.testTag("HeadlinesPage")) {
        StatusBarIconsDarkEffect(
            darkIcons = true,
        )

        LoadMoreEffect(
            layoutInfo = gridState.layoutInfo,
            onLoadMore = onLoadMore,
        )

        LazyVerticalStaggeredGrid(
            state = gridState,
            columns = StaggeredGridCells.Fixed(columns),
            verticalItemSpacing = 4.dp,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            contentPadding = PaddingValues(
                start = 4.dp,
                end = 4.dp,
                top = padding.calculateTopPadding(),
                bottom = padding.calculateBottomPadding(),
            ),
        ) {
            items(state.headlines) {
                HeadlineCard(
                    imageUrl = it.coverUrl,
                    title = it.title,
                    onHeadlineClick = {},
                )
            }

            item(span = StaggeredGridItemSpan.FullLine) {
                if (state.isLoading) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.testTag("LoadingIndicator")
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun HeadlinesPagePreview() {
    HeadlinesPage(
        HeadlinesPageState(
            headlines = List(10) {
                Headline(
                    title = "Sample Headline $it",
                    url = null,
                    coverUrl = null
                )
            }
        )
    )
}