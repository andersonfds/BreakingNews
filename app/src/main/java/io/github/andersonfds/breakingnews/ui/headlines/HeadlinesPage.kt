package io.github.andersonfds.breakingnews.ui.headlines

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.ui.components.HeadlineCard
import io.github.andersonfds.breakingnews.ui.effects.LoadMoreEffect
import io.github.andersonfds.breakingnews.ui.effects.StatusBarIconsDarkEffect


@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HeadlinesPage(
    state: HeadlinesPageState,
    onLoadMore: () -> Unit = {},
    onHeadlineClick: (Headline) -> Unit = {},
) {
    val columns = when (LocalConfiguration.current.orientation) {
        Configuration.ORIENTATION_LANDSCAPE -> 3
        else -> 2
    }
    val gridState = rememberLazyStaggeredGridState()
    val layoutDir = LocalLayoutDirection.current
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                scrollBehavior = scrollBehavior,
                title = { Text("BreakingNews") },
            )
        },

        content = { paddingValues ->
            Box(
                modifier = Modifier
                    .testTag("HeadlinesPage")
            ) {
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
                        start = 4.dp + paddingValues.calculateLeftPadding(layoutDir),
                        end = 4.dp + paddingValues.calculateLeftPadding(layoutDir),
                        top = paddingValues.calculateTopPadding(),
                        bottom = paddingValues.calculateBottomPadding(),
                    ),
                ) {
                    items(state.headlines) {
                        HeadlineCard(
                            imageUrl = it.coverUrl,
                            title = it.title,
                            onHeadlineClick = {
                                onHeadlineClick(it)
                            },
                        )
                    }

                    item(span = StaggeredGridItemSpan.FullLine) {
                        when {
                            state.errorMessage != null -> {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .testTag("ErrorMessageBox")
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                    ) {
                                        Text("An error occurred: ${state.errorMessage}")
                                        TextButton(
                                            onClick = onLoadMore,
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Refresh,
                                                contentDescription = "Retry",
                                            )
                                            Text("Retry")
                                        }
                                    }
                                }
                            }

                            state.canLoadMore -> {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .testTag("LoadingIndicator")
                                ) {
                                    CircularProgressIndicator()
                                }
                            }
                        }
                    }
                }
            }
        }
    )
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