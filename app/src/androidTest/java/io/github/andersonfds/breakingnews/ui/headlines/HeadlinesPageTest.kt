package io.github.andersonfds.breakingnews.ui.headlines

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.andersonfds.breakingnews.domain.model.Headline
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HeadlinesPageTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun headlinesPage_showsLoadingIndicator_whenLoading() {
        composeTestRule.setContent {
            HeadlinesPage(
                state = HeadlinesPageState(
                    headlines = emptyList(),
                    canLoadMore = true,
                    isLoading = true
                )
            )
        }

        composeTestRule
            .onNodeWithTag("LoadingIndicator")
            .assertExists()
    }

    @Test
    fun headlinesPage_showsErrorMessage_whenErrorOccurs() {
        composeTestRule.setContent {
            HeadlinesPage(
                state = HeadlinesPageState(
                    headlines = emptyList(),
                    canLoadMore = false,
                    errorMessage = "Network error"
                ),
            )
        }

        composeTestRule
            .onNodeWithTag("ErrorMessageBox")
            .assertExists()

        composeTestRule
            .onNodeWithText("An error occurred: Network error")
            .assertExists()
    }

    @Test
    fun headlinesPage_showsHeadlines_whenItemsAvailable() {
        val headlines = List(5) {
            Headline(
                title = "Headline $it",
                url = null,
                coverUrl = null
            )
        }

        composeTestRule.setContent {
            HeadlinesPage(
                state = HeadlinesPageState(
                    headlines = headlines,
                    canLoadMore = false
                )
            )
        }

        headlines.forEach {
            composeTestRule
                .onNodeWithText(it.title)
                .assertExists()
        }
    }
}