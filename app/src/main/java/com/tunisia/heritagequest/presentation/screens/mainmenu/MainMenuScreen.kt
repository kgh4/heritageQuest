package com.tunisia.heritagequest.presentation.screens.mainmenu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tunisia.heritagequest.presentation.navigation.Destinations

@Composable
fun MainMenuScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🏛️ Tunisia Heritage Quest",
            fontSize = 28.sp,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        Button(
            onClick = { navController.navigate(Destinations.Category.route) },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text(" Play Game", fontSize = 18.sp)
        }

        Button(
            onClick = { navController.navigate(Destinations.Settings.route) },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("⚙ Settings", fontSize = 18.sp)
        }

        Button(
            onClick = { android.os.Process.killProcess(android.os.Process.myPid()) },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        ) {
            Text("🚪 Exit", fontSize = 18.sp)
        }
    }
}
