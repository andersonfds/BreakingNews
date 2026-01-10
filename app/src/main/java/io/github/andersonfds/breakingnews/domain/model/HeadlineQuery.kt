package io.github.andersonfds.breakingnews.domain.model

data class HeadlineQuery(
    val page: Int = 1,
    val pageSize: Int = 21,
    val country: String = "us",
)