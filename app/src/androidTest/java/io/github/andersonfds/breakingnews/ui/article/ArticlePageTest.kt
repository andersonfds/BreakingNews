package io.github.andersonfds.breakingnews.ui.article

import android.webkit.WebViewClient
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.andersonfds.breakingnews.domain.model.Headline
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ArticlePageTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val fakeWebViewClient = object : WebViewClient() {}

    private val headline = Headline(
        title = "Test Article Title",
        url = "https://example.com",
        coverUrl = null
    )

    @Test
    fun articlePage_showsTitleInTopAppBar() {
        composeTestRule.setContent {
            ArticlePage(
                state = ArticlePageState(
                    headline = headline,
                    isLoading = false
                ),
                webViewClient = fakeWebViewClient,
                enableWebView = false,
            )
        }

        composeTestRule
            .onNodeWithText("Test Article Title")
            .assertExists()
    }

    @Test
    fun articlePage_showsLoadingIndicator_whenLoading() {
        composeTestRule.setContent {
            ArticlePage(
                state = ArticlePageState(
                    headline = headline,
                    isLoading = true
                ),
                webViewClient = fakeWebViewClient,
                enableWebView = false,
            )
        }

        composeTestRule
            .onNodeWithTag("LoadingIndicator")
            .assertExists()
    }

    @Test
    fun articlePage_showsTopBarActions() {
        composeTestRule.setContent {
            ArticlePage(
                state = ArticlePageState(
                    headline = headline,
                    isLoading = false
                ),
                webViewClient = fakeWebViewClient,
                enableWebView = false,
            )
        }

        composeTestRule
            .onNodeWithContentDescription("Back")
            .assertExists()

        composeTestRule
            .onNodeWithContentDescription("Save")
            .assertExists()

        composeTestRule
            .onNodeWithContentDescription("Open in Browser")
            .assertExists()
    }
}