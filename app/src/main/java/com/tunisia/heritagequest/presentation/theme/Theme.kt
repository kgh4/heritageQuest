package com.tunisia.heritagequest.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = MediterraneanBlue,
    secondary = EarthWarm,
    tertiary = SandColor
)

private val LightColorScheme = lightColorScheme(
    primary = MediterraneanBlue,
    secondary = EarthWarm,
    tertiary = SandColor
)

@Composable
fun TunisiaHeritageQuestTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
