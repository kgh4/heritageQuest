package com.tunisia.heritagequest.presentation.screens.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.data.model.Question
import com.tunisia.heritagequest.data.repository.QuizRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class QuizState(
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val currentQuestion: Question? = null,
    val score: Int = 0,
    val isAnswered: Boolean = false,
    val selectedAnswer: String? = null,
    val timeRemaining: Int = 15,
    val isQuizComplete: Boolean = false,
    val isTimerEnabled: Boolean = true
)

class QuizViewModel(
    private val repository: QuizRepository,
    private val settingsManager: SettingsManager,
    private val categoryId: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizState())
    val uiState: StateFlow<QuizState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var quizJob: Job? = null

    init {
        startQuiz()
    }

    fun startQuiz(difficulty: Difficulty? = null, timerEnabled: Boolean? = null) {
        quizJob?.cancel()
        quizJob = viewModelScope.launch {
            val actualTimerEnabled = timerEnabled ?: settingsManager.timerEnabled.first()
            val selectedDifficulty = difficulty ?: settingsManager.difficulty.first()
            
            repository.getQuestions(categoryId).collect { allQuestions ->
                // Filter questions based on selected difficulty and shuffle them
                val questions = allQuestions
                    .filter { it.difficulty == selectedDifficulty }
                    .shuffled()
                    .take(4)

                _uiState.value = QuizState(
                    questions = questions,
                    currentQuestion = questions.firstOrNull(),
                    isTimerEnabled = actualTimerEnabled
                )
                if (actualTimerEnabled) startTimer()
            }
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        _uiState.value = _uiState.value.copy(timeRemaining = 15)
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeRemaining > 0) {
                delay(1000L)
                _uiState.value = _uiState.value.copy(
                    timeRemaining = _uiState.value.timeRemaining - 1
                )
            }
            if (!_uiState.value.isAnswered) {
                onAnswerSelected("") // Auto-submit wrong answer
            }
        }
    }

    fun onAnswerSelected(answer: String) {
        if (_uiState.value.isAnswered) return
        
        timerJob?.cancel()
        val isCorrect = answer == _uiState.value.currentQuestion?.correctAnswer
        val points = if (isCorrect) _uiState.value.currentQuestion?.points ?: 0 else 0
        
        _uiState.value = _uiState.value.copy(
            isAnswered = true,
            selectedAnswer = answer,
            score = _uiState.value.score + points
        )
    }

    fun nextQuestion() {
        val nextIndex = _uiState.value.currentQuestionIndex + 1
        if (nextIndex < _uiState.value.questions.size) {
            _uiState.value = _uiState.value.copy(
                currentQuestionIndex = nextIndex,
                currentQuestion = _uiState.value.questions[nextIndex],
                isAnswered = false,
                selectedAnswer = null,
                timeRemaining = 15
            )
            if (_uiState.value.isTimerEnabled) startTimer()
        } else {
            _uiState.value = _uiState.value.copy(isQuizComplete = true)
        }
    }

    fun getTotalPoints(): Int {
        return _uiState.value.questions.sumOf { it.points }
    }

    override fun onCleared() {
        super.onCleared()
        quizJob?.cancel()
        timerJob?.cancel()
    }
}
