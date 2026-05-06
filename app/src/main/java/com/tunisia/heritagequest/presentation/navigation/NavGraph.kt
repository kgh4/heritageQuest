package com.tunisia.heritagequest.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tunisia.heritagequest.presentation.screens.mainmenu.MainMenuScreen
import com.tunisia.heritagequest.presentation.screens.quiz.*
import com.tunisia.heritagequest.presentation.screens.results.ResultsScreen
import com.tunisia.heritagequest.presentation.screens.settings.DifficultySettingsScreen
import com.tunisia.heritagequest.presentation.screens.settings.SettingsViewModel
import com.tunisia.heritagequest.presentation.screens.splash.SplashScreen
import com.tunisia.heritagequest.presentation.screens.category.CategoryScreen

@Composable
fun NavGraph(navController: NavHostController) {
    val quizViewModel: QuizViewModel = viewModel()
    val settingsViewModel: SettingsViewModel = viewModel()
    
    val difficulty by settingsViewModel.difficulty.collectAsState()
    val timerEnabled by settingsViewModel.timerEnabled.collectAsState()

    NavHost(navController = navController, startDestination = Destinations.Splash.route) {
        composable(Destinations.Splash.route) { 
            SplashScreen(navController) 
        }
        
        composable(Destinations.MainMenu.route) { 
            MainMenuScreen(navController) 
        }
        
        composable(Destinations.Settings.route) { 
            DifficultySettingsScreen(navController, settingsViewModel) 
        }
        
        composable(Destinations.Category.route) {
            CategoryScreen(
                navController = navController,
                quizViewModel = quizViewModel,
                difficulty = difficulty,
                timerEnabled = timerEnabled
            )
        }
        
        composable(
            route = Destinations.Game.route,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { 
            GameScreen(navController, quizViewModel) 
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
