package com.tunisia.heritagequest.data.model

import androidx.annotation.DrawableRes

data class Question(
    val id: Int,
    val monumentName: String,
    val questionText: String,
    val correctAnswer: String,
    val options: List<String>,
    val difficulty: Difficulty,
    val points: Int = difficulty.points,
    @DrawableRes val imageResId: Int
)
