package io.github.andersonfds.breakingnews.data.repository

import io.github.andersonfds.breakingnews.data.repository.datasource.HttpHeadlinesDataSource
import io.github.andersonfds.breakingnews.data.repository.datasource.ProtobufHeadlinesDataSource
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.model.HeadlineQuery
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository

class HeadlinesRepositoryImpl(
    private val httpDataSource: HttpHeadlinesDataSource,
    private val protobufDataSource: ProtobufHeadlinesDataSource,
) : HeadlinesRepository {

    override suspend fun fetchHeadlines(query: HeadlineQuery): List<Headline> {
        return httpDataSource.fetchHeadlines(query)
    }

    override suspend fun saveHeadline(headline: Headline) {
        protobufDataSource.saveHeadline(headline)
    }
}