package com.tunisia.heritagequest.data.repository

import com.tunisia.heritagequest.data.datasource.MemoryQuizDataSource
import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.data.model.Question

class QuizRepositoryImpl(
    private val dataSource: MemoryQuizDataSource
) : QuizRepository {

    override suspend fun getQuestions(categoryId: String, difficulty: Difficulty): List<Question> {
        return if (categoryId == "roman") {
            dataSource.getRomanQuestions(difficulty)
        } else {
            emptyList()
        }
    }

    override suspend fun getQuestionCount(categoryId: String): Int {
        return if (categoryId == "roman") {
            dataSource.getRomanCount()
        } else {
            0
        }
    }
}