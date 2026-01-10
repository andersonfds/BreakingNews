package io.github.andersonfds.breakingnews.data.repository

import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.model.HeadlineQuery
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository

class HeadlinesRepositoryImpl : HeadlinesRepository {
    override suspend fun fetchHeadlines(query: HeadlineQuery): List<Headline> {
        TODO("Not yet implemented")
    }
}