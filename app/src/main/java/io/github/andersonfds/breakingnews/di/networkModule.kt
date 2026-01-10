package io.github.andersonfds.breakingnews.di

import io.github.andersonfds.breakingnews.data.remote.provideHttpClient
import io.ktor.client.HttpClient
import org.koin.dsl.module

val networkModule = module {
    single<HttpClient> { provideHttpClient(get()) }
}