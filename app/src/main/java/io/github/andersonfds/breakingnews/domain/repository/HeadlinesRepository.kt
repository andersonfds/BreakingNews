package io.github.andersonfds.breakingnews.domain.repository

import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.model.HeadlineQuery

interface HeadlinesRepository {
    suspend fun fetchHeadlines(query: HeadlineQuery): List<Headline>

    suspend fun saveHeadline(headline: Headline)
}