package com.tunisia.heritagequest.presentation.screens.mainmenu

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tunisia.heritagequest.presentation.navigation.Destinations

@Composable
fun MainMenuScreen(navController: NavController) {
    val context = LocalContext.current
    
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "🏛️", fontSize = 80.sp)
        Text(
            text = "Tunisia Heritage",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Quest",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { navController.navigate(Destinations.Category.route) },
            modifier = Modifier.fillMaxWidth(0.7f).height(56.dp)
        ) {
            Text("Play Game")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedButton(
            onClick = { navController.navigate(Destinations.Settings.route) },
            modifier = Modifier.fillMaxWidth(0.7f).height(56.dp)
        ) {
            Text("Settings")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        TextButton(
            onClick = { (context as? Activity)?.finish() },
            modifier = Modifier.fillMaxWidth(0.7f).height(56.dp)
        ) {
            Text("Exit")
        }
    }
}
