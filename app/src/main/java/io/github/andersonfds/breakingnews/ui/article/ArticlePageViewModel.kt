package io.github.andersonfds.breakingnews.ui.article

import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.andersonfds.breakingnews.domain.exceptions.DisplayableException
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.usecase.SaveHeadlineUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArticlePageViewModel(
    private val headline: Headline,
    private val saveHeadlineUseCase: SaveHeadlineUseCase,
) : ViewModel() {
    private val _events = MutableSharedFlow<ArticlePageEvent>(extraBufferCapacity = 1)
    private val _uiState = MutableStateFlow(
        ArticlePageState(
            headline = headline,
            isLoading = false,
            errorMessage = null
        )
    )

    internal val events: SharedFlow<ArticlePageEvent> = _events

    internal val uiState: StateFlow<ArticlePageState> = _uiState

    fun loadStarted() {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
    }

    fun loadFinished() {
        _uiState.value = _uiState.value.copy(isLoading = false)
    }

    fun loadError(message: String) {
        _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = message)
    }

    fun onOpenExternalPressed() {
        val currentUrl = _uiState.value.headline.url ?: "about:blank"
        val event = ArticlePageEvent.OpenExternalArticle(currentUrl.toUri())
        _events.tryEmit(event)
    }

    fun onNavigateBackPressed() {
        _events.tryEmit(ArticlePageEvent.NavigateBack())
    }

    fun onSaveArticlePressed() {
        val headline = _uiState.value.headline

        viewModelScope.launch {
            try {
                saveHeadlineUseCase(headline)
                _events.emit(
                    ArticlePageEvent.ShowMessage("Article saved successfully.")
                )
            } catch (e: DisplayableException) {
                _events.emit(
                    ArticlePageEvent.ShowMessage(e.message)
                )
            } catch (e: Exception) {
                _events.emit(
                    ArticlePageEvent.ShowMessage("An unexpected error occurred.")
                )
            }
        }

    }
}