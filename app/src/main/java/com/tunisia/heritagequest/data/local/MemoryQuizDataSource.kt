package com.tunisia.heritagequest.data.local

import com.tunisia.heritagequest.R
import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.data.model.Question

object MemoryQuizDataSource {
    val romanQuestions = listOf(
        // Easy Questions
        Question(
            id = 1,
            monumentName = "El Jem Amphitheatre",
            questionText = "In which Tunisian city is this famous Roman amphitheatre located?",
            correctAnswer = "El Jem",
            options = listOf("El Jem", "Sousse", "Carthage", "Kairouan"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.thysdrus
        ),
        Question(
            id = 2,
            monumentName = "Antonine Baths",
            questionText = "These Roman baths are located in which ancient city?",
            correctAnswer = "Carthage",
            options = listOf("Dougga", "Carthage", "Utica", "Sbeitla"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.antonine_baths
        ),
        Question(
            id = 3,
            monumentName = "Dougga Capitol",
            questionText = "Which Roman deity was the Capitol of Dougga primarily dedicated to?",
            correctAnswer = "Jupiter",
            options = listOf("Jupiter", "Mars", "Venus", "Neptune"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.dougga
        ),
        Question(
            id = 4,
            monumentName = "Sbeitla (Suffetula)",
            questionText = "How many main temples are in the Capitol of Sbeitla?",
            correctAnswer = "Three",
            options = listOf("One", "Two", "Three", "Four"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.septimius_severus
        ),
        // Medium Questions
        Question(
            id = 5,
            monumentName = "El Jem Amphitheatre",
            questionText = "What was the approximate seating capacity of the El Jem Amphitheatre?",
            correctAnswer = "35,000",
            options = listOf("10,000", "20,000", "35,000", "50,000"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.el_jem_interior
        ),
        Question(
            id = 6,
            monumentName = "Dougga Theatre",
            questionText = "In which century was the Dougga Theatre built?",
            correctAnswer = "2nd Century AD",
            options = listOf("1st Century BC", "1st Century AD", "2nd Century AD", "3rd Century AD"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.dougga
        ),
        Question(
            id = 7,
            monumentName = "Uthina (Oudna)",
            questionText = "The Great Baths of Oudna were built during the reign of which Emperor?",
            correctAnswer = "Hadrian",
            options = listOf("Augustus", "Hadrian", "Trajan", "Nero"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.antonine_baths
        ),
        Question(
            id = 8,
            monumentName = "Bulla Regia",
            questionText = "What is unique about the Roman villas in Bulla Regia?",
            correctAnswer = "Underground floors",
            options = listOf("They are built of gold", "Underground floors", "No roofs", "Built on water"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.bardo_museum
        ),
        // Hard Questions
        Question(
            id = 9,
            monumentName = "Thugga",
            questionText = "What was the ancient Punic-Libyan name for the city of Dougga?",
            correctAnswer = "TBGG",
            options = listOf("Carthage", "TBGG", "Hadrumetum", "Hippo Regius"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.dougga
        ),
        Question(
            id = 10,
            monumentName = "Makthar (Mactaris)",
            questionText = "Which famous Roman building in Makthar was originally a gymnasium for the 'Juvenes'?",
            correctAnswer = "Schola Juventutis",
            options = listOf("Capitol", "Schola Juventutis", "Trajan's Arch", "Baths of the Geraphic"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.septimius_severus
        ),
        Question(
            id = 11,
            monumentName = "Haïdra (Ammaedara)",
            questionText = "Haïdra was the headquarters of which Roman Legion in the 1st century AD?",
            correctAnswer = "Legio III Augusta",
            options = listOf("Legio X Fretensis", "Legio III Augusta", "Legio V Alaudae", "Legio IX Hispana"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.septimius_severus
        ),
        Question(
            id = 12,
            monumentName = "Zaghouan Aqueduct",
            questionText = "Which Roman Emperor commissioned the 132km long aqueduct from Zaghouan to Carthage?",
            correctAnswer = "Hadrian",
            options = listOf("Septimius Severus", "Caracalla", "Hadrian", "Marcus Aurelius"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.zaghouan_acqueduct
        )
    )
}
