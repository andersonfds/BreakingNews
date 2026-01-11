package io.github.andersonfds.breakingnews.ui.headlines

import io.github.andersonfds.breakingnews.domain.model.Headline

internal data class HeadlinesPageState(
    val headlines: List<Headline> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val page: Int = 1,
    val canLoadMore: Boolean = true,
)