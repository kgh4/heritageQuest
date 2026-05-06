package com.tunisia.heritagequest.data.datasource

import com.tunisia.heritagequest.R
import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.data.model.Question

object MemoryQuizDataSource {

    fun getRomanQuestions(difficulty: Difficulty): List<Question> {
        return when(difficulty) {
            Difficulty.EASY -> listOf(
                Question(1, R.drawable.thysdrus, "El Jem Amphitheater",
                    "Which monument is the largest Roman amphitheater in North Africa?",
                    "El Jem Amphitheater",
                    listOf("El Jem Amphitheater", "Carthage Amphitheater", "Dougga Theater", "Sbeitla Theater"),
                    Difficulty.EASY, 5),

                Question(2, R.drawable.carthage_port, "Carthage",
                    "Which city was the capital of the Roman province of Africa?",
                    "Carthage",
                    listOf("Carthage", "Dougga", "El Jem", "Sousse"),
                    Difficulty.EASY, 5),

                Question(3, R.drawable.antonine_baths, "Antonine Baths",
                    "The Antonine Baths are located in which ancient city?",
                    "Carthage",
                    listOf("Dougga", "Carthage", "El Jem", "Sbeitla"),
                    Difficulty.EASY, 5),

                Question(4, R.drawable.dougga, "Dougga",
                    "Which Roman site in Tunisia is a UNESCO World Heritage site known for its well-preserved Capitol?",
                    "Dougga",
                    listOf("Carthage", "El Jem", "Dougga", "Sbeitla"),
                    Difficulty.EASY, 5)
            )

            Difficulty.MEDIUM -> listOf(
                Question(5, R.drawable.el_jem_interior, "El Jem Amphitheater",
                    "What was the capacity of the El Jem Amphitheater?",
                    "35,000 spectators",
                    listOf("15,000 spectators", "25,000 spectators", "35,000 spectators", "50,000 spectators"),
                    Difficulty.MEDIUM, 10),

                Question(6, R.drawable.carthage_port, "Carthage Punic Ports",
                    "The Punic ports of Carthage were primarily used for what purpose?",
                    "Military navy",
                    listOf("Trade commerce", "Military navy", "Fishing industry", "Passenger transport"),
                    Difficulty.MEDIUM, 10),

                Question(7, R.drawable.septimius_severus, "Septimius Severus",
                    "Which Roman emperor was born in Leptis Magna but greatly influenced Tunisian heritage?",
                    "Septimius Severus",
                    listOf("Augustus", "Trajan", "Septimius Severus", "Hadrian"),
                    Difficulty.MEDIUM, 10),

                Question(8, R.drawable.zaghouan_acqueduct, "Zaghouan Aqueduct",
                    "The Zaghouan Aqueduct supplied water to which ancient city?",
                    "Carthage",
                    listOf("Dougga", "El Jem", "Carthage", "Sbeitla"),
                    Difficulty.MEDIUM, 10)
            )

            Difficulty.HARD -> listOf(
                Question(9, R.drawable.thysdrus, "El Jem Amphitheater",
                    "What unique architectural feature distinguishes El Jem from the Roman Colosseum?",
                    "Better preserved underground chambers",
                    listOf("Larger arena", "Better preserved underground chambers", "Higher walls", "More entrances"),
                    Difficulty.HARD, 15),

                Question(10, R.drawable.dougga, "Dougga",
                    "The Capitol of Dougga is dedicated to which three Roman gods?",
                    "Jupiter, Juno, Minerva",
                    listOf("Mars, Venus, Apollo", "Jupiter, Juno, Minerva", "Neptune, Pluto, Ceres", "Bacchus, Mercury, Diana"),
                    Difficulty.HARD, 15),

                Question(11, R.drawable.thysdrus, "Thysdrus (El Jem)",
                    "What was the original name of El Jem Amphitheater during Roman times?",
                    "Thysdrus",
                    listOf("Thysdrus", "Hadrumetum", "Carthago", "Thugga"),
                    Difficulty.HARD, 15),

                Question(12, R.drawable.bardo_museum, "Bardo Museum",
                    "The Roman mosaic 'The Triumph of Neptune' can be found in which Tunisian museum?",
                    "Bardo Museum",
                    listOf("Bardo Museum", "Carthage Museum", "Sousse Museum", "El Jem Museum"),
                    Difficulty.HARD, 15)
            )
        }
    }

    fun getRomanCount() = 12
}
