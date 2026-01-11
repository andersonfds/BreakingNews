package io.github.andersonfds.breakingnews.ui.headlines

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.usecase.GetHeadlinesUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class HeadlinesViewModel(
    private val getHeadlinesUseCase: GetHeadlinesUseCase
) : ViewModel() {
    private val _events = MutableSharedFlow<HeadlinesPageEvent>(extraBufferCapacity = 1)
    private val _uiState = MutableStateFlow(HeadlinesPageState())
    internal val events = _events
    internal val uiState = _uiState.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        HeadlinesPageState()
    )

    fun onLoadMore() {
        val state = _uiState.value
        if (state.isLoading || !state.canLoadMore) return

        viewModelScope.launch {
            _uiState.value = state.loadingState()
            try {
                val headlines = getHeadlinesUseCase(state.page)
                _uiState.value = state.successState(headlines)
            } catch (e: Exception) {
                _uiState.value = state.errorState(e.message ?: "Unknown error")
            }
        }
    }

    fun onHeadlineClick(it: Headline) {
        _events.tryEmit(HeadlinesPageEvent.OpenHeadlineDetail(it))
    }
}