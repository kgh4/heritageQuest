package com.tunisia.heritagequest.data.model

enum class Difficulty(val points: Int) {
    EASY(5),
    MEDIUM(10),
    HARD(15);

    companion object {
        fun fromString(value: String): Difficulty = try {
            valueOf(value)
        } catch (e: Exception) {
            EASY
        }
    }
}
