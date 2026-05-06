package com.tunisia.heritagequest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.repository.QuizRepositoryImpl
import com.tunisia.heritagequest.presentation.navigation.NavGraph
import com.tunisia.heritagequest.presentation.theme.TunisiaHeritageQuestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val settingsManager = SettingsManager(applicationContext)
        val repository = QuizRepositoryImpl()
        
        setContent {
            TunisiaHeritageQuestTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        settingsManager = settingsManager,
                        repository = repository
                    )
                }
            }
        }
    }
}
