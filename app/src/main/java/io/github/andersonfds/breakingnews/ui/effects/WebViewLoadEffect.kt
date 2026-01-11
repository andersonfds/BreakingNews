package io.github.andersonfds.breakingnews.ui.effects

import android.graphics.Bitmap
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState

@Composable
fun webViewLoadEffect(
    onStarted: () -> Unit,
    onFinished: () -> Unit,
    onError: (String) -> Unit
): WebViewClient {
    val started by rememberUpdatedState(onStarted)
    val finished by rememberUpdatedState(onFinished)
    val errorHandler by rememberUpdatedState(onError)

    return remember {
        object : WebViewClient() {
            private var hasError = false

            override fun onPageStarted(
                view: WebView?,
                url: String?,
                favicon: Bitmap?
            ) {
                hasError = false
                started()
            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                if (request.isForMainFrame) {
                    hasError = true
                    errorHandler(error.description.toString())
                }
            }

            override fun onPageFinished(
                view: WebView?,
                url: String?
            ) {
                if (!hasError) {
                    finished()
                }
            }
        }
    }
}