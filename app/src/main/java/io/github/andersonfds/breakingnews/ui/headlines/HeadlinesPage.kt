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
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.ui.components.HeadlineCard
import io.github.andersonfds.breakingnews.ui.components.StatusBarIconsDark
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun HeadlinesRoute(
    viewModel: HeadlinesViewModel = koinViewModel()
) {
    HeadlinesPage(state = HeadlinesPageState(
        headlines = List(20) {
            Headline(
                title = "Sample Headline $it",
                url = null,
                coverUrl = "https://picsum.photos/300/200?random=$it"
            )
        }
    ))
}

@Composable
fun HeadlinesPage(state: HeadlinesPageState) {
    Box(modifier = Modifier.testTag("HeadlinesPage")) {
        val columns = when (LocalConfiguration.current.orientation) {
            Configuration.ORIENTATION_LANDSCAPE -> 3
            else -> 2
        }

        val padding = WindowInsets.safeDrawing.asPaddingValues()

        LazyVerticalStaggeredGrid(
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
            item {
                StatusBarIconsDark(darkIcons = true)
            }

            items(state.headlines) {
                HeadlineCard(
                    imageUrl = it.coverUrl,
                    title = it.title,
                    onHeadlineClick = {},
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun HeadlinesPagePreview() {
    HeadlinesPage(HeadlinesPageState(
        headlines = List(10) {
            Headline(
                title = "Sample Headline $it",
                url = null,
                coverUrl = null
            )
        }
    ))
}