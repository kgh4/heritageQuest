package com.tunisia.heritagequest.presentation.screens.quiz

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tunisia.heritagequest.presentation.navigation.Destinations

@Composable
fun GameScreen(navController: NavController, viewModel: QuizViewModel) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.isGameOver) {
        if (state.isGameOver) {
            navController.navigate(Destinations.Results.createRoute(state.score, state.questions.size)) {
                popUpTo(Destinations.MainMenu.route)
            }
        }
    }

    if (state.questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val currentQuestion = state.questions[state.currentQuestionIndex]

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Score: ${state.score}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Q: ${state.currentQuestionIndex + 1}/${state.questions.size}", fontSize = 18.sp)
        }

        if (state.isTimerEnabled) {
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { state.timeLeft / 15f },
                modifier = Modifier.fillMaxWidth(),
                color = if (state.timeLeft < 5) Color.Red else MaterialTheme.colorScheme.primary
            )
            Text("Time: ${state.timeLeft}s", color = if (state.timeLeft < 5) Color.Red else Color.Unspecified)
        }

        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = currentQuestion.questionText,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(currentQuestion.options) { option ->
                val isSelected = state.selectedAnswer == option
                val isCorrect = option == currentQuestion.correctAnswer
                val isWrong = isSelected && !isCorrect
                val showCorrect = state.selectedAnswer != null && isCorrect

                Button(
                    onClick = { if (state.selectedAnswer == null) viewModel.submitAnswer(option) },
                    modifier = Modifier.height(100.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = when {
                            showCorrect -> Color(0xFF4CAF50)
                            isWrong -> Color(0xFFF44336)
                            else -> MaterialTheme.colorScheme.secondaryContainer
                        },
                        contentColor = when {
                            showCorrect || isWrong -> Color.White
                            else -> MaterialTheme.colorScheme.onSecondaryContainer
                        }
                    ),
                    enabled = state.selectedAnswer == null,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(option, fontSize = 14.sp)
                }
            }
        }
    }
}
