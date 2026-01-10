package io.github.andersonfds.breakingnews.di

import io.github.andersonfds.breakingnews.data.local.provideAppConfig
import io.github.andersonfds.breakingnews.domain.model.AppConfig
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single<AppConfig> { provideAppConfig(androidContext()) }
}
