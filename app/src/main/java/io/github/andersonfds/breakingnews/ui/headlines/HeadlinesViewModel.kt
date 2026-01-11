package io.github.andersonfds.breakingnews.ui.headlines

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.usecase.GetHeadlinesUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.runningFold
import kotlinx.coroutines.flow.stateIn


class HeadlinesViewModel(
    private val getHeadlinesUseCase: GetHeadlinesUseCase
) : ViewModel() {
    private val _loadMore = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    private val _events = MutableSharedFlow<HeadlinesPageEvent>(extraBufferCapacity = 1)
    internal val events = _events
    internal val uiState = _loadMore.onStart { emit(Unit) }.runningFold(HeadlinesPageState()) { state, _ ->
            if (state.isLoading || !state.canLoadMore) return@runningFold state

            val page = state.page

            try {
                val headlines = getHeadlinesUseCase(page)

                state.copy(
                    headlines = state.headlines + headlines,
                    page = page + 1,
                    canLoadMore = headlines.isNotEmpty(),
                    isLoading = false,
                    errorMessage = null
                )
            } catch (e: Exception) {
                state.copy(
                    isLoading = false, errorMessage = e.message
                )
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HeadlinesPageState(isLoading = true)
        )

    fun onLoadMore() {
        _loadMore.tryEmit(Unit)
    }

    fun onHeadlineClick(it: Headline) {
        _events.tryEmit(HeadlinesPageEvent.OpenHeadlineDetail(it))
    }
}