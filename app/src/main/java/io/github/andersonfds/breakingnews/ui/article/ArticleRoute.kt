package io.github.andersonfds.breakingnews.ui.article

import android.content.Intent
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.ui.effects.webViewLoadEffect
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf


@Composable
fun ArticleRoute(
    headline: Headline,
    navController: NavController,
) {
    val viewModel: ArticlePageViewModel = koinViewModel(parameters = { parametersOf(headline) })
    val currentViewModel by rememberUpdatedState(viewModel)
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackBarHostState = remember { SnackbarHostState() }

    val webViewClient = webViewLoadEffect(
        onStarted = { currentViewModel.loadStarted() },
        onFinished = { currentViewModel.loadFinished() },
        onError = { errorMessage -> currentViewModel.loadError(errorMessage) }
    )

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is ArticlePageEvent.OpenExternalArticle -> {
                    val intent = Intent(Intent.ACTION_VIEW, event.url.toUri())
                    context.startActivity(intent)
                }

                is ArticlePageEvent.ShowMessage -> {
                    launch {
                        snackBarHostState.showSnackbar(event.message)
                    }
                }

                is ArticlePageEvent.NavigateBack -> {
                    navController.popBackStack()
                }
            }
        }
    }

    ArticlePage(
        state = state,
        webViewClient = webViewClient,
        onBackPressed = { viewModel.onNavigateBackPressed() },
        onOpenExternalPressed = { viewModel.onOpenExternalPressed() },
        onSaveArticlePressed = { viewModel.onSaveArticlePressed() },
        snackBarHostState = snackBarHostState
    )
}