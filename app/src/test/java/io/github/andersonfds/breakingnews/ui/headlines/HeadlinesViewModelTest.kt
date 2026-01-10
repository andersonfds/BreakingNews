package io.github.andersonfds.breakingnews.ui.headlines

import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository
import io.github.andersonfds.breakingnews.domain.usecase.GetHeadlinesUseCase
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class FakeHeadlinesRepository(val results :Int = 0) : HeadlinesRepository {
    var callCount = 0

    override suspend fun fetchHeadlines(query: io.github.andersonfds.breakingnews.domain.model.HeadlineQuery): List<Headline> {
        callCount++
        return List(results) {
            Headline(
                title = "Test Headline Title ${it % query.pageSize * query.page}",
                coverUrl = "https://test.url/image${it % query.pageSize * query.page}.jpg",
                url = null,
            )
        }
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class HeadlinesViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun loadMore_appendsNextPage() = runTest {
        val repository = FakeHeadlinesRepository(3)
        val viewModel = HeadlinesViewModel(GetHeadlinesUseCase(repository))

        val job = launch {
            viewModel.uiState.collect {}
        }

        advanceUntilIdle()
        viewModel.onLoadMore()
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertEquals(state.headlines.size, 6)
        assertEquals(state.headlines.first().title, "Test Headline Title 0")

        job.cancel()
    }

    @Test
    fun loadMore_notTriggeredWhenNoMoreResults() = runTest {
        val repository = FakeHeadlinesRepository(0)
        val viewModel = HeadlinesViewModel(GetHeadlinesUseCase(repository))

        val job = launch {
            viewModel.uiState.collect {}
        }

        repeat(5) {
            advanceUntilIdle()
            viewModel.onLoadMore()
        }
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertEquals(state.headlines.size, 0)
        assertEquals(state.canLoadMore, false)
        assertEquals(repository.callCount, 1)

        job.cancel()
    }

    @Test
    fun loadMore_handlesErrorsGracefully() = runTest {
        class ErrorHeadlinesRepository : HeadlinesRepository {
            override suspend fun fetchHeadlines(query: io.github.andersonfds.breakingnews.domain.model.HeadlineQuery): List<Headline> {
                throw Exception("Network error")
            }
        }

        val repository = ErrorHeadlinesRepository()
        val viewModel = HeadlinesViewModel(GetHeadlinesUseCase(repository))

        val job = launch {
            viewModel.uiState.collect {}
        }

        advanceUntilIdle()
        viewModel.onLoadMore()
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertEquals(state.headlines.size, 0)
        assertEquals(state.errorMessage, "Network error")

        job.cancel()
    }
}
