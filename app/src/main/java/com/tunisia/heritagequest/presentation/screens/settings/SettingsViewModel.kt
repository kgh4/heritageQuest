package com.tunisia.heritagequest.presentation.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.model.Difficulty
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val settingsManager: SettingsManager) : ViewModel() {

    val difficulty: StateFlow<Difficulty> = settingsManager.difficulty
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), Difficulty.EASY)

    val timerEnabled: StateFlow<Boolean> = settingsManager.timerEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    fun saveDifficulty(difficulty: Difficulty) {
        viewModelScope.launch {
            settingsManager.saveDifficulty(difficulty)
        }
    }

    fun saveTimerEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsManager.saveTimerEnabled(enabled)
        }
    }
}
