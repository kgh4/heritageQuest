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
import kotlinx.coroutines.launch

data class QuizState(
    val questions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val currentQuestion: Question? = null,
    val score: Int = 0,
    val isAnswered: Boolean = false,
    val selectedAnswer: String? = null,
    val timeLeft: Int = 15,
    val isGameOver: Boolean = false,
    val isTimerEnabled: Boolean = true
)

class QuizViewModel(
    private val repository: QuizRepository,
    private val settingsManager: SettingsManager,
    private val categoryId: String = "roman"
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizState())
    val uiState: StateFlow<QuizState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var currentDifficulty: Difficulty = Difficulty.EASY
    private var timerEnabled: Boolean = true

    init {
        viewModelScope.launch {
            settingsManager.timerEnabled.collect { enabled ->
                timerEnabled = enabled
                _uiState.value = _uiState.value.copy(isTimerEnabled = enabled)
            }
        }

        viewModelScope.launch {
            settingsManager.difficulty.collect { difficulty ->
                currentDifficulty = difficulty
                loadQuestions()
            }
        }
    }

    fun startQuiz(difficulty: Difficulty, timerEnabled: Boolean) {
        this.currentDifficulty = difficulty
        this.timerEnabled = timerEnabled
        _uiState.value = _uiState.value.copy(
            isTimerEnabled = timerEnabled,
            isGameOver = false,
            score = 0,
            currentQuestionIndex = 0,
            isAnswered = false,
            selectedAnswer = null
        )
        viewModelScope.launch {
            loadQuestions()
        }
    }

    private suspend fun loadQuestions() {
        val questions = repository.getQuestions(categoryId, currentDifficulty)
        if (questions.isNotEmpty()) {
            _uiState.value = _uiState.value.copy(
                questions = questions,
                currentQuestionIndex = 0,
                currentQuestion = questions[0],
                score = 0,
                isAnswered = false,
                selectedAnswer = null,
                timeLeft = if (timerEnabled) 15 else 0,
                isGameOver = false
            )
            if (timerEnabled) {
                startTimer()
            }
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        if (!timerEnabled) return

        timerJob = viewModelScope.launch {
            while (_uiState.value.timeLeft > 0 && !_uiState.value.isAnswered) {
                delay(1000L)
                _uiState.value = _uiState.value.copy(
                    timeLeft = _uiState.value.timeLeft - 1
                )
            }
            if (_uiState.value.timeLeft == 0 && !_uiState.value.isAnswered) {
                _uiState.value = _uiState.value.copy(
                    isAnswered = true,
                    selectedAnswer = ""
                )
            }
        }
    }

    fun submitAnswer(answer: String) {
        if (_uiState.value.isAnswered) return

        timerJob?.cancel()

        val isCorrect = answer == _uiState.value.currentQuestion?.correctAnswer
        val pointsEarned = if (isCorrect) _uiState.value.currentQuestion?.points ?: 0 else 0

        _uiState.value = _uiState.value.copy(
            isAnswered = true,
            selectedAnswer = answer,
            score = _uiState.value.score + pointsEarned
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
                timeLeft = if (timerEnabled) 15 else 0
            )
            if (timerEnabled) {
                startTimer()
            }
        } else {
            _uiState.value = _uiState.value.copy(isGameOver = true)
        }
    }

    fun getTotalPoints(): Int {
        return _uiState.value.questions.sumOf { it.points }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
