package io.github.andersonfds.breakingnews.di

import io.github.andersonfds.breakingnews.data.repository.HeadlinesRepositoryImpl
import io.github.andersonfds.breakingnews.data.repository.datasource.HttpHeadlinesDataSource
import io.github.andersonfds.breakingnews.data.repository.datasource.ProtobufHeadlinesDataSource
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository
import io.github.andersonfds.breakingnews.domain.usecase.GetHeadlinesUseCase
import io.github.andersonfds.breakingnews.ui.headlines.HeadlinesViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val userModule = module {
    singleOf(::HttpHeadlinesDataSource)
    singleOf(::ProtobufHeadlinesDataSource)
    singleOf(::HeadlinesRepositoryImpl) bind HeadlinesRepository::class

    viewModelOf(::HeadlinesViewModel)

    factoryOf(::GetHeadlinesUseCase)
}