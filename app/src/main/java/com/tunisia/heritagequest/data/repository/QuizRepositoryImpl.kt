package com.tunisia.heritagequest.data.repository

import com.tunisia.heritagequest.data.datasource.MemoryQuizDataSource
import com.tunisia.heritagequest.data.model.Question
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class QuizRepositoryImpl : QuizRepository {
    override fun getQuestions(categoryId: String): Flow<List<Question>> = flow {
        if (categoryId == "roman") {
            emit(MemoryQuizDataSource.romanQuestions)
        } else {
            emit(emptyList())
        }
    }
}
