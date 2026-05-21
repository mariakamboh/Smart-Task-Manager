package com.example.smarttaskmanager.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkScheme = darkColorScheme(
    primary = Color(0xFF55D6BE),
    onPrimary = Color(0xFF06231F),
    primaryContainer = Color(0xFF0B433A),
    onPrimaryContainer = Color(0xFFB7FFF1),
    secondary = Color(0xFFF6C56C),
    onSecondary = Color(0xFF362800),
    secondaryContainer = Color(0xFF524100),
    onSecondaryContainer = Color(0xFFFFE0A8),
    tertiary = Color(0xFF8BB8FF),
    onTertiary = Color(0xFF052044),
    background = Color(0xFF09111B),
    onBackground = Color(0xFFE7EEF7),
    surface = Color(0xFF101A27),
    onSurface = Color(0xFFE7EEF7),
    surfaceVariant = Color(0xFF1B2635),
    onSurfaceVariant = Color(0xFFC1CEDF),
    outline = Color(0xFF6A7687),
)

private val LightScheme = lightColorScheme(
    primary = Color(0xFF0F766E),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFBEEFE7),
    onPrimaryContainer = Color(0xFF00201C),
    secondary = Color(0xFFB45309),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDCC2),
    onSecondaryContainer = Color(0xFF321200),
    tertiary = Color(0xFF1D4ED8),
    onTertiary = Color.White,
    background = Color(0xFFF4F8FB),
    onBackground = Color(0xFF0F1722),
    surface = Color.White,
    onSurface = Color(0xFF0F1722),
    surfaceVariant = Color(0xFFE6ECF2),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFF94A3B8),
)

@Composable
fun SmartTaskManagerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkScheme else LightScheme,
        content = content,
    )
}