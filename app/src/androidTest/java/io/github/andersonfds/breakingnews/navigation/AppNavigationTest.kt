package io.github.andersonfds.breakingnews.navigation

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.navigation.testing.TestNavHostController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import io.github.andersonfds.breakingnews.ui.navigation.AppNavigation
import io.github.andersonfds.breakingnews.ui.navigation.Route
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class AppNavigationTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<ComponentActivity>()

    lateinit var navController: TestNavHostController

    @Test
    fun appNavigation_displaysHeadlinesPage() {
        composeRule.setContent {
            navController = TestNavHostController(composeRule.activity).apply {
                navigatorProvider.addNavigator(
                    androidx.navigation.compose.ComposeNavigator()
                )
            }
            AppNavigation(navController = navController)
        }

        assertThat(navController.currentDestination?.route)
            .isEqualTo(Route.HEADLINES)

        composeRule.onNodeWithTag("HeadlinesPage").assertExists()
    }
}