package io.github.andersonfds.breakingnews.ui.article

import android.net.Uri

internal sealed interface ArticlePageEvent {
    data class OpenExternalArticle(val url: Uri) : ArticlePageEvent

    data class ShowMessage(val message: String) : ArticlePageEvent

    class NavigateBack : ArticlePageEvent
}