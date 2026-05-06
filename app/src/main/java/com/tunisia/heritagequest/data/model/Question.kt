package com.tunisia.heritagequest.data.model

data class Question(
    val id: Int,
    val imageResId: Int,
    val monumentName: String,
    val questionText: String,
    val correctAnswer: String,
    val options: List<String>,
    val difficulty: Difficulty,
    val points: Int = when(difficulty) {
        Difficulty.EASY -> 5
        Difficulty.MEDIUM -> 10
        Difficulty.HARD -> 15
    }
)