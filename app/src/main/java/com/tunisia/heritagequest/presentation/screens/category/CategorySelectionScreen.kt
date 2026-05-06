package com.tunisia.heritagequest.presentation.screens.category

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tunisia.heritagequest.data.local.SettingsManager
import com.tunisia.heritagequest.data.model.Categories
import com.tunisia.heritagequest.data.model.Category
import com.tunisia.heritagequest.data.model.Difficulty
import com.tunisia.heritagequest.presentation.navigation.Destinations
import kotlinx.coroutines.launch

@Composable
fun CategorySelectionScreen(navController: NavController, settingsManager: SettingsManager) {
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var showDifficultyDialog by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val currentDifficulty by settingsManager.difficulty.collectAsState(initial = Difficulty.EASY)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Choose Category",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(Categories.all) { category ->
                CategoryCard(
                    category = category,
                    onClick = {
                        if (category.isAvailable) {
                            selectedCategory = category
                            showDifficultyDialog = true
                        }
                    }
                )
            }
        }
    }

    if (showDifficultyDialog && selectedCategory != null) {
        AlertDialog(
            onDismissRequest = { showDifficultyDialog = false },
            title = { Text("Select Difficulty") },
            text = {
                Column {
                    Difficulty.values().forEach { diff ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            RadioButton(
                                selected = (currentDifficulty == diff),
                                onClick = {
                                    coroutineScope.launch {
                                        settingsManager.saveDifficulty(diff)
                                    }
                                }
                            )
                            Text(
                                text = diff.name.lowercase().replaceFirstChar { it.uppercase() },
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    showDifficultyDialog = false
                    navController.navigate(Destinations.Game.createRoute(selectedCategory!!.id))
                }) {
                    Text("Start Quiz")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDifficultyDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun CategoryCard(category: Category, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        enabled = category.isAvailable,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = category.name, style = MaterialTheme.typography.titleLarge)
            Text(text = "${category.questionCount} questions", style = MaterialTheme.typography.bodyMedium)
            if (!category.isAvailable) {
                Text(" Coming Soon", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
