package com.tunisia.heritagequest.presentation.screens.quiz

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.repository.QuizRepository
import com.tunisia.heritagequest.presentation.navigation.Destinations
import com.tunisia.heritagequest.presentation.theme.CorrectGreen
import com.tunisia.heritagequest.presentation.theme.MedBlue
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
            // FIX 4: Score and Progress in Cards with MedBlue background
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MedBlue),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Text(
                        text = "Score: ${uiState.score}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = MedBlue),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Text(
                        text = "Q: ${uiState.currentQuestionIndex + 1}/${uiState.questions.size}",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Timer: Turns RED when <= 5 seconds
            if (uiState.isTimerEnabled) {
                val timerColor = if (uiState.timeRemaining <= 5) Color.Red else MedBlue
                Text(
                    text = "Time: ${uiState.timeRemaining}s",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = timerColor
                )
                LinearProgressIndicator(
                    progress = uiState.timeRemaining / 15f,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = timerColor,
                    trackColor = timerColor.copy(alpha = 0.2f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // FIX 4: Question Card with elevation and rounded corners
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column {
                    Image(
                        painter = painterResource(id = question.imageResId),
                        contentDescription = question.monumentName,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        contentScale = ContentScale.Crop
                    )
                    Text(
                        text = question.questionText,
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp).fillMaxWidth()
                    )
                }
            }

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
                    
                    // FIX 4: Option colors
                    val backgroundColor = when {
                        uiState.isAnswered && isCorrect -> CorrectGreen
                        uiState.isAnswered && isSelected && !isCorrect -> WrongRed
                        else -> MedBlue // Unanswered color
                    }

                    Card(
                        onClick = { viewModel.onAnswerSelected(option) },
                        enabled = !uiState.isAnswered,
                        colors = CardDefaults.cardColors(
                            containerColor = backgroundColor,
                            contentColor = Color.White,
                            disabledContainerColor = backgroundColor,
                            disabledContentColor = Color.White
                        ),
                        modifier = Modifier.height(90.dp),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = option,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Next Button
            if (uiState.isAnswered) {
                Button(
                    onClick = { viewModel.nextQuestion() },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MedBlue),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (uiState.currentQuestionIndex == uiState.questions.size - 1) 
                            "Finish Quiz" else "Next Question",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
