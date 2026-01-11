package io.github.andersonfds.breakingnews.ui.headlines

import io.github.andersonfds.breakingnews.domain.model.Headline

internal sealed interface HeadlinesPageEvent {
    data class OpenHeadlineDetail(val headline: Headline) : HeadlinesPageEvent
}