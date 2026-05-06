package com.tunisia.heritagequest.data.repository

import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.data.model.Question

interface QuizRepository {
    suspend fun getQuestions(categoryId: String, difficulty: Difficulty): List<Question>
    suspend fun getQuestionCount(categoryId: String): Int
}