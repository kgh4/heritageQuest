package com.tunisia.heritagequest.presentation.screens.results

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tunisia.heritagequest.presentation.navigation.Destinations

@Composable
fun ResultsScreen(
    navController: NavController,
    score: Int,
    total: Int
) {
    val percentage = if (total > 0) (score.toFloat() / total * 100).toInt() else 0
    
    val (message, icon) = when {
        percentage >= 90 -> "🏆 Excellent! Heritage Expert!" to "🌟"
        percentage >= 70 -> "🎉 Great job! Well done!" to "👏"
        percentage >= 50 -> "👍 Good! Keep learning!" to "📖"
        else -> "📚 Keep exploring Tunisian heritage!" to "🔍"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = icon, fontSize = 80.sp)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Quiz Complete!",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Your Score",
            style = MaterialTheme.typography.titleLarge
        )
        
        Text(
            text = "$score / $total",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        
        Text(
            text = "$percentage%",
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.secondary
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { 
                navController.navigate(Destinations.Game.createRoute("roman")) {
                    popUpTo(Destinations.MainMenu.route)
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Play Again")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedButton(
            onClick = { 
                navController.navigate(Destinations.MainMenu.route) {
                    popUpTo(Destinations.MainMenu.route) { inclusive = true }
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text("Back to Menu")
        }
    }
}
