package io.github.andersonfds.breakingnews.ui.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType.Companion.StringType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import io.github.andersonfds.breakingnews.domain.model.Headline
import io.github.andersonfds.breakingnews.ui.article.ArticleRoute
import io.github.andersonfds.breakingnews.ui.headlines.HeadlinesRoute

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Route.HEADLINES) {
        composable(route = Route.HEADLINES) {
            HeadlinesRoute(navController = navController)
        }

        composable(
            route = Route.ARTICLE,
            arguments = listOf(
                navArgument("url") {
                    type = StringType
                },
                navArgument("title") {
                    type = StringType
                },
                navArgument("coverUrl") {
                    type = StringType
                    defaultValue = ""
                }
            ),

            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Left,
                    animationSpec = androidx.compose.animation.core.tween(150)
                )
            },

            exitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = androidx.compose.animation.core.tween(150)
                )
            },
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url") ?: ""
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val coverUrl = backStackEntry.arguments?.getString("coverUrl") ?: ""
            val headline = Headline(url = url, title = title, coverUrl = coverUrl)
            ArticleRoute(headline = headline, navController = navController)
        }
    }
}