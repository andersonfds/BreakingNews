package io.github.andersonfds.breakingnews.data.repository

import io.github.andersonfds.breakingnews.data.dto.GetHeadlinesResponseDto
import io.github.andersonfds.breakingnews.data.dto.toDomainModel
import io.github.andersonfds.breakingnews.domain.exceptions.NoInternetConnection
import io.github.andersonfds.breakingnews.domain.exceptions.UnableToParseResponse
import io.github.andersonfds.breakingnews.domain.exceptions.UnsuccessfulResponseFromServer
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.model.HeadlineQuery
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.isSuccess
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException

class HeadlinesRepositoryImpl(
    private val client: HttpClient,
) : HeadlinesRepository {

    override suspend fun fetchHeadlines(query: HeadlineQuery): List<Headline> {
        try {
            val request = client.get("/v2/top-headlines") {
                parameter("country", query.country)
                parameter("page", query.page)
                parameter("pageSize", query.pageSize)
            }

            if (!request.status.isSuccess()) {
                throw UnsuccessfulResponseFromServer()
            }

            val responseDto = request.body<GetHeadlinesResponseDto>()
            return responseDto.articles.map { it.toDomainModel() }
        } catch (_: SerializationException) {
            throw UnableToParseResponse()
        } catch (_: IOException) {
            throw NoInternetConnection()
        }
    }
}