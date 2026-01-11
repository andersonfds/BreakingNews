package io.github.andersonfds.breakingnews.ui.headlines

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import io.github.andersonfds.breakingnews.ui.navigation.Route
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun HeadlinesRoute(
    viewModel: HeadlinesViewModel = koinViewModel(),
    navController: NavController
) {
    val currentViewModel by rememberUpdatedState(viewModel)
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        currentViewModel.events.collect { event ->
            when (event) {
                is HeadlinesPageEvent.OpenHeadlineDetail -> {
                    navController.navigate(Route.article(event.headline))
                }
            }
        }
    }

    HeadlinesPage(
        state = state,
        onLoadMore = { viewModel.onLoadMore() },
        onHeadlineClick = { viewModel.onHeadlineClick(it) }
    )
}