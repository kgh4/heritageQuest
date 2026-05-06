package com.tunisia.heritagequest.data.model

data class Question(
    val id: Int,
    val monumentName: String,
    val questionText: String,
    val correctAnswer: String,
    val options: List<String>,
    val difficulty: Difficulty,
    val points: Int = difficulty.points
)
