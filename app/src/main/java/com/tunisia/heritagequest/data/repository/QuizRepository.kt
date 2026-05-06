package com.tunisia.heritagequest.data.repository

import com.tunisia.heritagequest.data.model.Question
import kotlinx.coroutines.flow.Flow

interface QuizRepository {
    fun getQuestions(categoryId: String): Flow<List<Question>>
}
