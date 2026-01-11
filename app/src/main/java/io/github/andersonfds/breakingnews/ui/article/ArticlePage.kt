package io.github.andersonfds.breakingnews.ui.article

import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import io.github.andersonfds.breakingnews.ui.components.WebViewComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ArticlePage(
    state: ArticlePageState,
    webViewClient: WebViewClient,
    onBackPressed: () -> Unit = {},
    onOpenExternalPressed: () -> Unit = {},
    onSaveArticlePressed: () -> Unit = {},
    snackBarHostState: SnackbarHostState = remember { SnackbarHostState() },
    enableWebView: Boolean = true,
) {
    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = state.headline.title,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackPressed) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { onSaveArticlePressed() }) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkAdd,
                            contentDescription = "Save"
                        )
                    }
                    IconButton(onClick = { onOpenExternalPressed() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.OpenInNew,
                            contentDescription = "Open in Browser",
                        )
                    }
                }
            )
        },
        content = { paddingViews ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                WebViewComponent(
                    url = state.headline.url ?: "about:blank",
                    webViewClient = webViewClient,
                    enableJavaScript = true,
                    enabled = enableWebView,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingViews),
                )

                if (state.isLoading) {
                    Box(
                        modifier = Modifier.fillMaxSize().testTag("LoadingIndicator"),
                        contentAlignment = Alignment.Center,
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    )
}
