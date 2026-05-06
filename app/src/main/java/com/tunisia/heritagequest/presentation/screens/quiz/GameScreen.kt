package com.tunisia.heritagequest.presentation.screens.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.repository.QuizRepository
import com.tunisia.heritagequest.presentation.navigation.Destinations
import com.tunisia.heritagequest.presentation.theme.CorrectGreen
import com.tunisia.heritagequest.presentation.theme.WrongRed

@Composable
fun GameScreen(
    navController: NavController,
    repository: QuizRepository,
    settingsManager: SettingsManager,
    categoryId: String
) {
    val viewModel: QuizViewModel = remember { 
        QuizViewModel(repository, settingsManager, categoryId) 
    }
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isQuizComplete) {
        if (uiState.isQuizComplete) {
            navController.navigate(
                Destinations.Results.createRoute(uiState.score, viewModel.getTotalPoints())
            ) {
                popUpTo(Destinations.Game.route) { inclusive = true }
            }
        }
    }

    uiState.currentQuestion?.let { question ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header: Score and Progress
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Score: ${uiState.score}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Q: ${uiState.currentQuestionIndex + 1}/${uiState.questions.size}",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Timer
            if (uiState.isTimerEnabled) {
                val timerColor = if (uiState.timeRemaining <= 5) Color.Red else MaterialTheme.colorScheme.onSurface
                Text(
                    text = "Time: ${uiState.timeRemaining}s",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = timerColor
                )
                LinearProgressIndicator(
                    progress = uiState.timeRemaining / 15f,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    color = timerColor
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Monument Name Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = question.monumentName,
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Question Text
            Text(
                text = question.questionText,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Options Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(question.options) { option ->
                    val isCorrect = option == question.correctAnswer
                    val isSelected = option == uiState.selectedAnswer
                    
                    val backgroundColor = when {
                        uiState.isAnswered && isCorrect -> CorrectGreen
                        uiState.isAnswered && isSelected && !isCorrect -> WrongRed
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }

                    Card(
                        onClick = { viewModel.onAnswerSelected(option) },
                        enabled = !uiState.isAnswered,
                        colors = CardDefaults.cardColors(containerColor = backgroundColor),
                        modifier = Modifier.height(100.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = option,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Next Button
            if (uiState.isAnswered) {
                Button(
                    onClick = { viewModel.nextQuestion() },
                    modifier = Modifier.fillMaxWidth().height(56.dp)
                ) {
                    Text(
                        text = if (uiState.currentQuestionIndex == uiState.questions.size - 1) 
                            "Finish Quiz" else "Next Question"
                    )
                }
            }
        }
    }
}
