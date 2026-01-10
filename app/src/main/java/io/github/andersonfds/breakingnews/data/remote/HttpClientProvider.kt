package io.github.andersonfds.breakingnews.data.remote

import io.github.andersonfds.breakingnews.domain.model.AppConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun provideHttpClient(appConfig: AppConfig): HttpClient =
    HttpClient(OkHttp) {
        defaultRequest {
            url(appConfig.newsBaseUrl)
            header("X-Api-Key", appConfig.newsApiKey)
        }

        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }
