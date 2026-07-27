package com.kienvo.fintechbankingapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = FintechBlue,
    onPrimary = FintechSurface,
    primaryContainer = FintechBlueContainer,
    onPrimaryContainer = FintechOnBackground,
    secondary = FintechTeal,
    background = FintechBackground,
    onBackground = FintechOnBackground,
    surface = FintechSurface,
    onSurface = FintechOnBackground,
    error = FintechError
)

private val DarkColorScheme = darkColorScheme(
    primary = FintechBlueDark,
    onPrimary = FintechBackgroundDark,
    primaryContainer = FintechBlueContainerDark,
    onPrimaryContainer = FintechOnBackgroundDark,
    secondary = FintechTealDark,
    background = FintechBackgroundDark,
    onBackground = FintechOnBackgroundDark,
    surface = FintechSurfaceDark,
    onSurface = FintechOnBackgroundDark,
    error = FintechErrorDark
)

@Composable
fun FintechBankingTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
){
    MaterialTheme(
        colorScheme = if (darkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        },
        typography = FintechTypography,
        content = content
    )
}