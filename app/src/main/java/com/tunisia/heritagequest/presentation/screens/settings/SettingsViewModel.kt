package com.tunisia.heritagequest.presentation.screens.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.model.Difficulty
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val settingsManager = SettingsManager(application)

    val difficulty: StateFlow<Difficulty> = settingsManager.difficulty.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), Difficulty.EASY
    )

    val timerEnabled: StateFlow<Boolean> = settingsManager.timerEnabled.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), true
    )

    fun setDifficulty(difficulty: Difficulty) {
        viewModelScope.launch { settingsManager.saveDifficulty(difficulty) }
    }

    fun setTimerEnabled(enabled: Boolean) {
        viewModelScope.launch { settingsManager.saveTimerEnabled(enabled) }
    }
}
