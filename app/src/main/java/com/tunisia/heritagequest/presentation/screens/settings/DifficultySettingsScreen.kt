package com.tunisia.heritagequest.presentation.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tunisia.heritagequest.data.model.Difficulty

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DifficultySettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel
) {
    val selectedDifficulty by viewModel.difficulty.collectAsState()
    val timerEnabled by viewModel.timerEnabled.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Game Settings", style = MaterialTheme.typography.headlineMedium)

        Text("Difficulty Level", style = MaterialTheme.typography.titleLarge)

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = selectedDifficulty == Difficulty.EASY,
                onClick = { viewModel.setDifficulty(Difficulty.EASY) },
                label = { Text("Easy (5 pts)") }
            )
            FilterChip(
                selected = selectedDifficulty == Difficulty.MEDIUM,
                onClick = { viewModel.setDifficulty(Difficulty.MEDIUM) },
                label = { Text("Medium (10 pts)") }
            )
            FilterChip(
                selected = selectedDifficulty == Difficulty.HARD,
                onClick = { viewModel.setDifficulty(Difficulty.HARD) },
                label = { Text("Hard (15 pts)") }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Timer (15 seconds)")
            Switch(
                checked = timerEnabled,
                onCheckedChange = { viewModel.setTimerEnabled(it) }
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Menu")
        }
    }
}
