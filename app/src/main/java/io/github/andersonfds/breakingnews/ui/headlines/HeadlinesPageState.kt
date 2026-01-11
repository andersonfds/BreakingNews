package io.github.andersonfds.breakingnews.ui.headlines

import io.github.andersonfds.breakingnews.domain.model.Headline

internal data class HeadlinesPageState(
    val headlines: List<Headline> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val page: Int = 1,
    val canLoadMore: Boolean = true,
)

internal fun HeadlinesPageState.loadingState(): HeadlinesPageState {
    return this.copy(
        isLoading = true,
        errorMessage = null
    )
}

internal fun HeadlinesPageState.errorState(message: String): HeadlinesPageState {
    return this.copy(
        isLoading = false,
        errorMessage = message
    )
}

internal fun HeadlinesPageState.successState(
    newHeadlines: List<Headline>
): HeadlinesPageState {
    return this.copy(
        headlines = this.headlines + newHeadlines,
        isLoading = false,
        errorMessage = null,
        page = this.page + 1,
        canLoadMore = newHeadlines.isNotEmpty()
    )
}