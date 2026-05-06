package com.tunisia.heritagequest.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.repository.QuizRepository
import com.tunisia.heritagequest.presentation.screens.category.CategorySelectionScreen
import com.tunisia.heritagequest.presentation.screens.mainmenu.MainMenuScreen
import com.tunisia.heritagequest.presentation.screens.quiz.GameScreen
import com.tunisia.heritagequest.presentation.screens.results.ResultsScreen
import com.tunisia.heritagequest.presentation.screens.settings.DifficultySettingsScreen
import com.tunisia.heritagequest.presentation.screens.settings.SettingsViewModel
import com.tunisia.heritagequest.presentation.screens.splash.SplashScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    settingsManager: SettingsManager,
    repository: QuizRepository
) {
    val settingsViewModel = remember { SettingsViewModel(settingsManager) }

    NavHost(
        navController = navController,
        startDestination = Destinations.Splash.route
    ) {
        composable(Destinations.Splash.route) {
            SplashScreen(navController)
        }
        composable(Destinations.MainMenu.route) {
            MainMenuScreen(navController)
        }
        composable(Destinations.Category.route) {
            CategorySelectionScreen(navController, settingsManager)
        }
        composable(Destinations.Settings.route) {
            DifficultySettingsScreen(navController, settingsViewModel)
        }
        composable(
            route = Destinations.Game.route,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: "roman"
            GameScreen(navController, repository, settingsManager, categoryId)
        }
        composable(
            route = Destinations.Results.route,
            arguments = listOf(
                navArgument("score") { type = NavType.IntType },
                navArgument("total") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val score = backStackEntry.arguments?.getInt("score") ?: 0
            val total = backStackEntry.arguments?.getInt("total") ?: 0
            ResultsScreen(navController, score, total)
        }
    }
}
