package io.github.andersonfds.breakingnews.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.github.andersonfds.breakingnews.ui.headlines.HeadlinesPage

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Route.HEADLINES) {
        composable(Route.HEADLINES) {
            HeadlinesPage()
        }
    }
}