package io.github.andersonfds.breakingnews.di

import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.usecase.GetHeadlinesUseCase
import io.github.andersonfds.breakingnews.domain.usecase.SaveHeadlineUseCase
import io.github.andersonfds.breakingnews.ui.article.ArticlePageViewModel
import io.github.andersonfds.breakingnews.ui.headlines.HeadlinesViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val userModule = module {
    viewModelOf(::HeadlinesViewModel)
    viewModel { (headline: Headline) ->
        ArticlePageViewModel(
            headline = headline,
            saveHeadlineUseCase = get()
        )
    }

    factoryOf(::GetHeadlinesUseCase)
    factoryOf(::SaveHeadlineUseCase)
}