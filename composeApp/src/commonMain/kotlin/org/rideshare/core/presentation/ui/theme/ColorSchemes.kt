package org.rideshare.core.presentation.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    secondary = White,
    background = White,
    surface = White,
    error = NegativeRed,
    onPrimary = White,
    onSecondary = Black,
    onBackground = Black,
    onSurface = Black,
    onError = White
)

val DarkColorScheme = darkColorScheme(
    primary = PrimaryBlue,
    secondary = White,
    background = White,
    surface = White,
    error = NegativeRed,
    onPrimary = Black,
    onSecondary = White,
    onBackground = White,
    onSurface = White,
    onError = White
)