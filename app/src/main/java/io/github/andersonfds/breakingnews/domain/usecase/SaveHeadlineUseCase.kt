package io.github.andersonfds.breakingnews.domain.usecase

import io.github.andersonfds.breakingnews.domain.exceptions.FeatureNotImplemented
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository

class SaveHeadlineUseCase(private val repository: HeadlinesRepository) {
    suspend operator fun invoke(headline: Headline) {
        try {
            repository.saveHeadline(headline)
        } catch (_: NotImplementedError) {
            throw FeatureNotImplemented()
        }
    }
}