package io.github.andersonfds.breakingnews.domain.model

data class HeadlineQuery(
    val page: Int,
    val pageSize: Int,
    val country: String,
)