package com.tunisia.heritagequest.data.model

enum class Difficulty {
    EASY, MEDIUM, HARD;

    companion object {
        fun fromString(value: String): Difficulty = when(value) {
            "EASY" -> EASY
            "MEDIUM" -> MEDIUM
            "HARD" -> HARD
            else -> EASY
        }
    }
}
