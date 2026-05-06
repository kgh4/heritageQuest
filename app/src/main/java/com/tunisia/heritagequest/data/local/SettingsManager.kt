package com.tunisia.heritagequest.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.tunisia.heritagequest.data.model.Difficulty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings_prefs")

class SettingsManager(private val context: Context) {
    private val DIFFICULTY_KEY = stringPreferencesKey("difficulty_pref")
    private val TIMER_ENABLED_KEY = booleanPreferencesKey("timer_enabled_pref")

    val difficulty: Flow<Difficulty> = context.dataStore.data.map { prefs ->
        val diffName = prefs[DIFFICULTY_KEY] ?: Difficulty.EASY.name
        Difficulty.fromString(diffName)
    }

    val timerEnabled: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[TIMER_ENABLED_KEY] ?: true
    }

    suspend fun saveDifficulty(difficulty: Difficulty) {
        context.dataStore.edit { it[DIFFICULTY_KEY] = difficulty.name }
    }

    suspend fun saveTimerEnabled(enabled: Boolean) {
        context.dataStore.edit { it[TIMER_ENABLED_KEY] = enabled }
    }
}
