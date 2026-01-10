package io.github.andersonfds.breakingnews.data.dto

import io.github.andersonfds.breakingnews.domain.model.Headline
import kotlinx.serialization.Serializable

@Serializable
data class GetHeadlinesResponseDto(
    val status: String,
    val totalResults: Int,
    val articles: List<HeadlineDto>
)

@Serializable
data class HeadlineDto(
    val source: SourceDto?,
    val author: String?,
    val title: String,
    val description: String?,
    val url: String?,
    val urlToImage: String?,
    val publishedAt: String?,
    val content: String?
)

@Serializable
data class SourceDto(
    val id: String?,
    val name: String
)

fun HeadlineDto.toDomainModel() = Headline(
    title = this.title,
    coverUrl = this.urlToImage,
    url = this.url,
)