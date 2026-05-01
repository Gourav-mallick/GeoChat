package com.example.geochat.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable


private val DarkColorScheme = darkColorScheme(
    tertiary = Pink80,
    background = BackgroundDark,
    onBackground = ForegroundDark,
    primary = PrimaryDark,
    onPrimary = PrimaryForegroundDark,
    secondary = SecondaryDark,
    onSecondary = SecondaryForegroundDark,
    error = DestructiveDark,
    onError = DestructiveForegroundDark,
    surface = BackgroundDark,
    onSurface = ForegroundDark
)

private val LightColorScheme = lightColorScheme(
    tertiary = Pink40,

    background = BackgroundLight,
    onBackground = ForegroundLight,
    primary = PrimaryLight,
    onPrimary = PrimaryForegroundLight,
    secondary = SecondaryLight,
    onSecondary = SecondaryForegroundLight,
    error = DestructiveLight,
    onError = DestructiveForegroundLight,
    surface = BackgroundLight,
    onSurface = ForegroundLight
)

@Composable
fun GeoChatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}