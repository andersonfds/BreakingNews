package io.github.andersonfds.breakingnews.ui.article

import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.domain.usecase.SaveHeadlineUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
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
import kotlin.test.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ArticlePageViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private lateinit var viewModel: ArticlePageViewModel
    private lateinit var saveHeadlineUseCase: SaveHeadlineUseCase


    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        saveHeadlineUseCase = mockk()
        viewModel = ArticlePageViewModel(
            headline = Headline(
                url = "https://example.com",
                title = "Example Headline",
                coverUrl = "https://example.com/cover.jpg"
            ),
            saveHeadlineUseCase = saveHeadlineUseCase
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun whenBackPressed_thenNavigateBackEventIsEmitted() = runTest {
        // Given
        val events = mutableListOf<ArticlePageEvent>()
        val job = launch {
            viewModel.events.collect {
                events.add(it)
            }
        }

        // When
        advanceUntilIdle()
        viewModel.onNavigateBackPressed()
        advanceUntilIdle()

        // Then
        assert(events.isNotEmpty())
        assert(events[0] is ArticlePageEvent.NavigateBack)
        job.cancel()
    }

    @Test
    fun whenSaveHeadline_thenSaveHeadlineUseCaseIsCalled() = runTest {
        // Given
        val headlineToSave = Headline(
            url = "https://example.com",
            title = "Example Headline",
            coverUrl = "https://example.com/cover.jpg"
        )
        coEvery { saveHeadlineUseCase(headlineToSave) } returns Unit

        // When
        viewModel.onSaveArticlePressed()
        advanceUntilIdle()

        // Then
        coVerify { saveHeadlineUseCase(headlineToSave) }
    }

    @Test
    fun whenClickExternalLink_thenOpenExternalLinkEventIsEmitted() = runTest {
        // Given
        val events = mutableListOf<ArticlePageEvent>()
        val job = launch {
            viewModel.events.collect {
                events.add(it)
            }
        }
        val expectedUrl = "https://example.com"

        // When
        advanceUntilIdle()
        viewModel.onOpenExternalPressed()
        advanceUntilIdle()

        // Then
        assert(events.isNotEmpty())
        val event = events[0]
        assert(event is ArticlePageEvent.OpenExternalArticle)
        if (event is ArticlePageEvent.OpenExternalArticle) {
            assert(event.url == expectedUrl)
        }
        job.cancel()
    }
}