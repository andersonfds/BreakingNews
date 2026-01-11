package io.github.andersonfds.breakingnews.ui.headlines

import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.repository.HeadlinesRepository
import io.github.andersonfds.breakingnews.domain.usecase.GetHeadlinesUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HeadlinesViewModelTest {
    private lateinit var repository: HeadlinesRepository
    private lateinit var viewModel: HeadlinesViewModel
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        repository = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun loadMore_appendsNextPage() = runTest {
        coEvery { repository.fetchHeadlines(any()) } returnsMany listOf(
            List(3) { headline(it) },
            List(3) { headline(it + 3) },
            emptyList()
        )

        viewModel = HeadlinesViewModel(GetHeadlinesUseCase(repository))

        val job = launch {
            viewModel.uiState.collect()
        }

        advanceUntilIdle()
        viewModel.onLoadMore()
        advanceUntilIdle()
        viewModel.onLoadMore()
        advanceUntilIdle()
        viewModel.onLoadMore()
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertEquals(6, state.headlines.size)
        assertEquals("Test Headline 0", state.headlines.first().title)
        assertEquals(state.canLoadMore, false)

        coVerify(exactly = 3) {
            repository.fetchHeadlines(any())
        }

        job.cancel()
    }

    @Test
    fun loadMore_notTriggeredWhenNoMoreResults() = runTest {
        coEvery { repository.fetchHeadlines(any()) } returns emptyList()

        viewModel = HeadlinesViewModel(GetHeadlinesUseCase(repository))

        val job = launch {
            viewModel.uiState.collect()
        }

        repeat(5) {
            viewModel.onLoadMore()
            advanceUntilIdle()
        }

        val state = viewModel.uiState.value

        assertEquals(0, state.headlines.size)
        assertEquals(false, state.canLoadMore)

        coVerify(exactly = 1) {
            repository.fetchHeadlines(any())
        }

        job.cancel()
    }

    @Test
    fun loadMore_handlesErrorsGracefully() = runTest {
        coEvery { repository.fetchHeadlines(any()) } throws RuntimeException("Network error")

        viewModel = HeadlinesViewModel(GetHeadlinesUseCase(repository))

        val job = launch {
            viewModel.uiState.collect()
        }

        viewModel.onLoadMore()
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertEquals(0, state.headlines.size)
        assertEquals("Network error", state.errorMessage)

        coVerify(exactly = 1) {
            repository.fetchHeadlines(any())
        }

        job.cancel()
    }

    @Test
    fun whenHeadlineClicked_emitsOpenHeadlineDetailEvent() = runTest {
        coEvery { repository.fetchHeadlines(any()) } returns List(1) { headline(it) }

        viewModel = HeadlinesViewModel(GetHeadlinesUseCase(repository))

        val collectedEvents = mutableListOf<HeadlinesPageEvent>()
        val job = launch {
            viewModel.events.collect {
                collectedEvents.add(it)
            }
        }

        advanceUntilIdle()
        val testHeadline = headline(0)
        viewModel.onHeadlineClick(testHeadline)
        advanceUntilIdle()

        assertEquals(1, collectedEvents.size)
        val event = collectedEvents.first() as HeadlinesPageEvent.OpenHeadlineDetail
        assertEquals(testHeadline, event.headline)

        job.cancel()
    }

    private fun headline(index: Int) = Headline(
        title = "Test Headline $index",
        coverUrl = "https://test.url/$index.jpg",
        url = null
    )
}