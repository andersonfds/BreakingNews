package io.github.andersonfds.breakingnews.data.local

import android.content.Context
import io.github.andersonfds.breakingnews.R
import io.github.andersonfds.breakingnews.domain.model.AppConfig

fun provideAppConfig(context: Context): AppConfig {
    return AppConfig(
        newsApiKey = context.getString(R.string.news_api_key),
        newsBaseUrl = context.getString(R.string.news_base_url),
    )
}