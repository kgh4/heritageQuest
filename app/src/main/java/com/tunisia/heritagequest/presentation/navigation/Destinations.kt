package com.tunisia.heritagequest.presentation.navigation

sealed class Destinations(val route: String) {
    object Splash : Destinations("splash")
    object MainMenu : Destinations("main_menu")
    object Category : Destinations("category")
    object Settings : Destinations("settings")
    object Game : Destinations("game/{categoryId}") {
        fun createRoute(categoryId: String) = "game/$categoryId"
    }
    object Results : Destinations("results/{score}/{total}") {
        fun createRoute(score: Int, total: Int) = "results/$score/$total"
    }
}
