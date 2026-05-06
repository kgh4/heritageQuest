package com.tunisia.heritagequest.data.datasource

import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.data.model.Question

object MemoryQuizDataSource {
    val romanQuestions = listOf(
        // Easy
        Question(1, "El Jem Amphitheatre", "In which city is this famous Roman amphitheatre located?", "El Jem", listOf("El Jem", "Sousse", "Carthage", "Kairouan"), Difficulty.EASY),
        Question(2, "Antonine Baths", "These Roman baths are located in which ancient city?", "Carthage", listOf("Dougga", "Carthage", "Utica", "Sbeitla"), Difficulty.EASY),
        Question(3, "Dougga Capitol", "Which Roman deity was the Capitol primarily dedicated to?", "Jupiter", listOf("Jupiter", "Mars", "Venus", "Neptune"), Difficulty.EASY),
        Question(4, "Sbeitla", "How many main temples are in the Capitol of Sbeitla?", "Three", listOf("One", "Two", "Three", "Four"), Difficulty.EASY),
        // Medium
        Question(5, "El Jem Amphitheatre", "What was the approximate seating capacity of this amphitheatre?", "35,000", listOf("10,000", "20,000", "35,000", "50,000"), Difficulty.MEDIUM),
        Question(6, "Dougga Theatre", "In which century was the Dougga Theatre built?", "2nd Century AD", listOf("1st Century BC", "1st Century AD", "2nd Century AD", "3rd Century AD"), Difficulty.MEDIUM),
        Question(7, "Uthina (Oudna)", "The Great Baths of Oudna were built during whose reign?", "Hadrian", listOf("Augustus", "Hadrian", "Trajan", "Nero"), Difficulty.MEDIUM),
        Question(8, "Bulla Regia", "What is unique about the Roman villas in Bulla Regia?", "Underground floors", listOf("Gold walls", "Underground floors", "No roofs", "Built on water"), Difficulty.MEDIUM),
        // Hard
        Question(9, "Thugga", "What was the ancient Punic-Libyan name for Dougga?", "TBGG", listOf("Carthage", "TBGG", "Hadrumetum", "Hippo Regius"), Difficulty.HARD),
        Question(10, "Makthar", "What building was originally a gymnasium for the 'Juvenes'?", "Schola Juventutis", listOf("Capitol", "Schola Juventutis", "Trajan Arch", "Baths"), Difficulty.HARD),
        Question(11, "Haïdra", "Which Roman Legion was headquartered here in the 1st century AD?", "Legio III Augusta", listOf("Legio X", "Legio III Augusta", "Legio V", "Legio IX"), Difficulty.HARD),
        Question(12, "Zaghouan Aqueduct", "Which Emperor commissioned the 132km aqueduct to Carthage?", "Hadrian", listOf("Septimius", "Caracalla", "Hadrian", "Marcus"), Difficulty.HARD)
    )
}
