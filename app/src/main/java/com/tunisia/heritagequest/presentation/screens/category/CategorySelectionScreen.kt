package com.tunisia.heritagequest.presentation.screens.category

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tunisia.heritagequest.data.model.Categories
import com.tunisia.heritagequest.data.model.Category
import com.tunisia.heritagequest.presentation.navigation.Destinations

@Composable
fun CategorySelectionScreen(navController: NavController) {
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
                            navController.navigate(Destinations.Game(category.id).passCategory(category.id))
                        }
                    }
                )
            }
        }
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