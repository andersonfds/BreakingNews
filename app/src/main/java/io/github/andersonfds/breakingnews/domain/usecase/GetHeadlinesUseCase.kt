package io.github.andersonfds.breakingnews.domain.usecase

import io.github.andersonfds.breakingnews.domain.model.HeadlineQuery
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository

class GetHeadlinesUseCase(private val repository: HeadlinesRepository) {
    suspend operator fun invoke(page: Int = 1) = repository.fetchHeadlines(
        HeadlineQuery(
            page = page,
            pageSize = 21,
            country = "us",
        ),
    )
}