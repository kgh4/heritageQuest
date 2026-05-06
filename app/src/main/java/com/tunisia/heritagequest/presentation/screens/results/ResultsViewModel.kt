package com.tunisia.heritagequest.presentation.screens.results

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tunisia.heritagequest.data.local.SettingsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ResultsState(
    val score: Int = 0,
    val totalPoints: Int = 0,
    val percentage: Float = 0f,
    val message: String = "",
    val highScore: Int = 0
)

class ResultsViewModel(
    private val settingsManager: SettingsManager
) : ViewModel() {

    private val _state = MutableStateFlow(ResultsState())
    val state: StateFlow<ResultsState> = _state.asStateFlow()

    fun loadResults(score: Int, totalPoints: Int) {
        val percentage = (score.toFloat() / totalPoints.toFloat()) * 100
        val message = when {
            percentage >= 90 -> " Excellent! Heritage Expert!"
            percentage >= 70 -> " Great job! Well done!"
            percentage >= 50 -> " Good! Keep learning!"
            else -> " Keep exploring Tunisian heritage!"
        }

        _state.value = _state.value.copy(
            score = score,
            totalPoints = totalPoints,
            percentage = percentage,
            message = message
        )

        // Save high score
        saveHighScore(score)
    }

    private fun saveHighScore(score: Int) {
        viewModelScope.launch {
            if (score > _state.value.highScore) {
                _state.value = _state.value.copy(highScore = score)
            }
        }
    }
}