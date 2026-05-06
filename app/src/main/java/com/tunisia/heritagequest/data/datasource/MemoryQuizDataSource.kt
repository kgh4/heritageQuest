package com.tunisia.heritagequest.data.datasource

import com.tunisia.heritagequest.R
import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.data.model.Question

object MemoryQuizDataSource {
    val romanQuestions = listOf(
        // ==================== EASY (5 points each) ====================
        Question(
            id = 1,
            monumentName = "El Jem Amphitheater",
            questionText = "Which monument is the largest Roman amphitheater in North Africa?",
            correctAnswer = "El Jem Amphitheater",
            options = listOf("El Jem Amphitheater", "Carthage", "Dougga", "Sbeitla"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.thysdrus,
            points = 5
        ),
        Question(
            id = 2,
            monumentName = "Carthage Ruins",
            questionText = "Which city was the capital of the Roman province of Africa?",
            correctAnswer = "Carthage",
            options = listOf("Carthage", "Dougga", "El Jem", "Sousse"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.carthage_port,
            points = 5
        ),
        Question(
            id = 3,
            monumentName = "Antonine Baths",
            questionText = "The Antonine Baths are located in which ancient city?",
            correctAnswer = "Carthage",
            options = listOf("Dougga", "Carthage", "El Jem", "Sbeitla"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.antonine_baths,
            points = 5
        ),
        Question(
            id = 4,
            monumentName = "Dougga Capitol",
            questionText = "Which Roman site in Tunisia is known for its well-preserved Capitol?",
            correctAnswer = "Dougga",
            options = listOf("Carthage", "El Jem", "Dougga", "Sbeitla"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.dougga,
            points = 5
        ),
        Question(
            id = 13,
            monumentName = "Sbeitla",
            questionText = "Which Roman site in Tunisia is known for its three temples dedicated to Jupiter, Juno, and Minerva?",
            correctAnswer = "Sbeitla",
            options = listOf("Dougga", "Sbeitla", "Carthage", "El Jem"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.sbeitla,
            points = 5
        ),
        Question(
            id = 14,
            monumentName = "Carthage Amphitheater",
            questionText = "The Roman amphitheater of Carthage could hold approximately how many spectators?",
            correctAnswer = "30,000",
            options = listOf("10,000", "20,000", "30,000", "40,000"),
            difficulty = Difficulty.EASY,
            imageResId = R.drawable.carthage_port,
            points = 5
        ),

        // ==================== MEDIUM (10 points each) ====================
        Question(
            id = 5,
            monumentName = "El Jem Interior",
            questionText = "What was the capacity of the El Jem Amphitheater?",
            correctAnswer = "35,000 spectators",
            options = listOf("15,000 spectators", "25,000 spectators", "35,000 spectators", "50,000 spectators"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.el_jem_interior,
            points = 10
        ),
        Question(
            id = 6,
            monumentName = "Punic Ports",
            questionText = "The Punic ports of Carthage were primarily used for what purpose?",
            correctAnswer = "Military navy",
            options = listOf("Trade commerce", "Military navy", "Fishing industry", "Passenger transport"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.carthage_port,
            points = 10
        ),
        Question(
            id = 7,
            monumentName = "Septimius Severus",
            questionText = "Which Roman emperor was born in Leptis Magna but greatly influenced Tunisian heritage?",
            correctAnswer = "Septimius Severus",
            options = listOf("Augustus", "Trajan", "Septimius Severus", "Hadrian"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.septimius_severus,
            points = 10
        ),
        Question(
            id = 8,
            monumentName = "Zaghouan Aqueduct",
            questionText = "The Zaghouan Aqueduct supplied water to which ancient city?",
            correctAnswer = "Carthage",
            options = listOf("Dougga", "El Jem", "Carthage", "Sbeitla"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.zaghouan_acqueduct,
            points = 10
        ),
        Question(
            id = 15,
            monumentName = "Dougga Theater",
            questionText = "The theater of Dougga is one of the best preserved in Africa. How many seats does it have?",
            correctAnswer = "3,500",
            options = listOf("1,500", "2,500", "3,500", "4,500"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.dougga,
            points = 10
        ),
        Question(
            id = 16,
            monumentName = "Zaghouan Aqueduct",
            questionText = "How long is the Zaghouan Aqueduct?",
            correctAnswer = "132 km",
            options = listOf("82 km", "102 km", "132 km", "162 km"),
            difficulty = Difficulty.MEDIUM,
            imageResId = R.drawable.zaghouan_acqueduct,
            points = 10
        ),

        // ==================== HARD (15 points each) ====================
        Question(
            id = 9,
            monumentName = "El Jem Detail",
            questionText = "What unique architectural feature distinguishes El Jem from the Roman Colosseum?",
            correctAnswer = "Better preserved underground chambers",
            options = listOf("Larger arena", "Better preserved underground chambers", "Higher walls", "More entrances"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.el_jem_interior,
            points = 15
        ),
        Question(
            id = 10,
            monumentName = "Capitol of Dougga",
            questionText = "The Capitol of Dougga is dedicated to which three Roman gods?",
            correctAnswer = "Jupiter, Juno, Minerva",
            options = listOf("Mars, Venus, Apollo", "Jupiter, Juno, Minerva", "Neptune, Pluto, Ceres", "Bacchus, Mercury, Diana"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.dougga,
            points = 15
        ),
        Question(
            id = 11,
            monumentName = "Thysdrus",
            questionText = "What was the original name of El Jem Amphitheater during Roman times?",
            correctAnswer = "Thysdrus",
            options = listOf("Thysdrus", "Hadrumetum", "Carthago", "Thugga"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.thysdrus,
            points = 15
        ),
        Question(
            id = 12,
            monumentName = "Bardo Museum",
            questionText = "The Roman mosaic 'The Triumph of Neptune' can be found in which Tunisian museum?",
            correctAnswer = "Bardo Museum",
            options = listOf("Bardo Museum", "Carthage Museum", "Sousse Museum", "El Jem Museum"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.bardo_museum,
            points = 15
        ),
        Question(
            id = 17,
            monumentName = "El Jem Walls",
            questionText = "What is the height of the walls of El Jem Amphitheater?",
            correctAnswer = "36 meters",
            options = listOf("26 m", "36 m", "46 m", "56 m"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.thysdrus,
            points = 15
        ),
        Question(
            id = 18,
            monumentName = "Bardo Mosaics",
            questionText = "The Bardo Museum houses the largest collection of Roman mosaics in the world. How many mosaics does it have?",
            correctAnswer = "Over 1,000",
            options = listOf("500", "800", "Over 1,000", "1,500"),
            difficulty = Difficulty.HARD,
            imageResId = R.drawable.bardo_museum,
            points = 15
        )
    )

    // Helper Functions
    fun getRomanQuestions(difficulty: Difficulty): List<Question> {
        return romanQuestions.filter { it.difficulty == difficulty }
    }

    fun getRomanCount(): Int = romanQuestions.size

    fun getAllRomanQuestions(): List<Question> = romanQuestions
}
