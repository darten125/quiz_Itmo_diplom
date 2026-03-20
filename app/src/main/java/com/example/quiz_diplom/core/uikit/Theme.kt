package com.example.quiz_diplom.core.uikit

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Blue,
    onPrimary = White,
    onSecondary = Black,
    surface = Red,
    onSurface = Black,
    onBackground = Grey,
    surfaceContainerHigh = White,
)

private val LightColorScheme = lightColorScheme(
    primary = Blue,
    onPrimary = White,
    onSecondary = Black,
    surface = Red,
    onSurface = Black,
    onBackground = Grey,
    surfaceContainerHigh = White,
)

@Composable
fun QuizdiplomTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}