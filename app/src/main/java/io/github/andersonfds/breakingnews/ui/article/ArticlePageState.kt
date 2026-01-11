package io.github.andersonfds.breakingnews.ui.article

import io.github.andersonfds.breakingnews.domain.model.Headline

internal data class ArticlePageState(
    val headline: Headline,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
