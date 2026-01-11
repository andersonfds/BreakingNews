package io.github.andersonfds.breakingnews.data.repository.datasource

import io.github.andersonfds.breakingnews.data.proto.ProtoHeadline
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class ProtobufHeadlinesDataSource(private val client: HttpClient) {
    suspend fun saveHeadline(headline: Headline) {
        // Simulate saving a headline using Protocol Buffers
        client.post("https://jsonplaceholder.com/v2/proto/headlines") {
            contentType(ContentType.Application.ProtoBuf)
            setBody(
                ProtoHeadline.newBuilder()
                    .setTitle(headline.title)
                    .setUrl(headline.url)
                    .setCoverUrl(headline.coverUrl)
            )
        }
    }
}