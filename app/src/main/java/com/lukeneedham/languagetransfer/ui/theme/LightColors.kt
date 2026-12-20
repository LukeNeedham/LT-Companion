package com.lukeneedham.languagetransfer.ui.theme

import androidx.compose.ui.graphics.Color

/** The app is light only. */
internal val LightColors = AppThemeValues.Colors(
    background = Color(0xFFE9E9E9),
    card = Color.White.copy(alpha = 0.7f),
    text = AppThemeValues.Colors.Text(
        primary = Color.Black,
        onGradient = Color.White,
    ),
    idleIndicator = Color.LightGray,
    progressTrack = Color.White,
)
