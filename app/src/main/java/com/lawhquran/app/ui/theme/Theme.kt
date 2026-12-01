package com.lawhquran.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.lawhquran.app.data.ThemeMode

private val LightColors = lightColorScheme(
    primary = Color(0xFF1F5C4A),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB8E8D4),
    onPrimaryContainer = Color(0xFF002118),
    secondary = Color(0xFF8A6A2F),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF3E1BC),
    onSecondaryContainer = Color(0xFF2B1F00),
    background = Color(0xFFFBF8F1),
    onBackground = Color(0xFF1B1C1A),
    surface = Color(0xFFFBF8F1),
    onSurface = Color(0xFF1B1C1A),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8FD3B8),
    onPrimary = Color(0xFF003828),
    primaryContainer = Color(0xFF0B5139),
    onPrimaryContainer = Color(0xFFB8E8D4),
    secondary = Color(0xFFE2C28A),
    onSecondary = Color(0xFF412D00),
    secondaryContainer = Color(0xFF5C4300),
    onSecondaryContainer = Color(0xFFF3E1BC),
    background = Color(0xFF14191A),
    onBackground = Color(0xFFE2E3DF),
    surface = Color(0xFF14191A),
    onSurface = Color(0xFFE2E3DF),
)

@Composable
fun LawhTheme(themeMode: ThemeMode, content: @Composable () -> Unit) {
    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        content = content,
    )
}
