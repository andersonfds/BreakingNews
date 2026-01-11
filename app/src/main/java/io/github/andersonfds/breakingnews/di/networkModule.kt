package io.github.andersonfds.breakingnews.di

import io.github.andersonfds.breakingnews.data.remote.provideHttpClient
import io.github.andersonfds.breakingnews.data.repository.HeadlinesRepositoryImpl
import io.github.andersonfds.breakingnews.data.repository.datasource.HttpHeadlinesDataSource
import io.github.andersonfds.breakingnews.data.repository.datasource.ProtobufHeadlinesDataSource
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository
import io.ktor.client.HttpClient
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val networkModule = module {
    single<HttpClient> { provideHttpClient(get()) }
    singleOf(::HttpHeadlinesDataSource)
    singleOf(::ProtobufHeadlinesDataSource)
    singleOf(::HeadlinesRepositoryImpl) bind HeadlinesRepository::class
}