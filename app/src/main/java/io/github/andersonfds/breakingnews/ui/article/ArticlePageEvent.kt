package io.github.andersonfds.breakingnews.ui.article

internal sealed interface ArticlePageEvent {
    data class OpenExternalArticle(val url: String) : ArticlePageEvent

    data class ShowMessage(val message: String) : ArticlePageEvent

    class NavigateBack : ArticlePageEvent
}