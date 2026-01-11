package io.github.andersonfds.breakingnews.data.repository.datasource

import io.github.andersonfds.breakingnews.data.proto.ProtoHeadline
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.ktor.client.HttpClient
import kotlinx.coroutines.delay

class ProtobufHeadlinesDataSource(private val client: HttpClient?) {
    suspend fun saveHeadline(headline: Headline) {
        ProtoHeadline.newBuilder()
            .setTitle(headline.title)
            .setUrl(headline.url)
            .setCoverUrl(headline.coverUrl)

        delay(200)

//        client.post("https://jsonplaceholder.com/v2/proto/headlines") {
//            contentType(ContentType.Application.ProtoBuf)
//            setBody(protoHeadline)
//        }

        throw NotImplementedError()
    }
}