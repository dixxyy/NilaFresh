package com.example.nilafresh.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Teal,
    onPrimary = SurfaceLight,

    primaryContainer = TealLight,
    onPrimaryContainer = TealDark,

    secondary = TealDark,
    onSecondary = SurfaceLight,

    secondaryContainer = TealLight,
    onSecondaryContainer = TealDark,

    background = BackgroundLight,
    onBackground = TextDark,

    surface = SurfaceLight,
    onSurface = TextDark,

    surfaceVariant = TealLight,
    onSurfaceVariant = TextMuted,

    error = ErrorRed,
    onError = SurfaceLight
)

private val DarkColorScheme = darkColorScheme(
    primary = Teal,
    onPrimary = SurfaceLight,

    primaryContainer = TealDark,
    onPrimaryContainer = TextLight,

    secondary = Teal,
    onSecondary = SurfaceLight,

    secondaryContainer = TealDark,
    onSecondaryContainer = TextLight,

    background = BackgroundDark,
    onBackground = TextLight,

    surface = SurfaceDark,
    onSurface = TextLight,

    surfaceVariant = TealDark,
    onSurfaceVariant = TextMutedDark,

    error = ErrorRed,
    onError = SurfaceLight
)

@Composable
fun NilaFreshTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}