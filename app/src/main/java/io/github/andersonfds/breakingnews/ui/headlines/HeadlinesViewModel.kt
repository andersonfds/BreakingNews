package io.github.andersonfds.breakingnews.ui.headlines

import androidx.lifecycle.ViewModel
import io.github.andersonfds.breakingnews.domain.model.Headline
import kotlinx.coroutines.flow.MutableStateFlow

class HeadlinesViewModel : ViewModel() {
    val uiState = MutableStateFlow(HeadlinesPageState())

    fun onLoadMore() {
        if (uiState.value.isLoading) return

        uiState.value = uiState.value.copy(
            isLoading = true
        )
        val moreHeadlines = List(20) {
            Headline(
                title = "Sample Headline ${uiState.value.headlines.size + it}",
                url = null,
                coverUrl = "https://picsum.photos/300/200?random=${uiState.value.headlines.size + it}"
            )
        }
        uiState.value = uiState.value.copy(
            headlines = uiState.value.headlines + moreHeadlines,
            isLoading = false
        )
    }

}
