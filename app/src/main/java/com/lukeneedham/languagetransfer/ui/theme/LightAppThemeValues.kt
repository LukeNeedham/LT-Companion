package com.lukeneedham.languagetransfer.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/** The app is light only. */
internal val LightAppThemeValues = AppThemeValues(
    colors = AppThemeValues.Colors(
        background = Color(0xFFE9E9E9),
        card = Color.White.copy(alpha = 0.7f),
        textPrimary = Color.Black,
        textOnGradient = Color.White,
        idleIndicator = Color.LightGray,
        progressTrack = Color.White,
    ),
    typefaces = AppThemeValues.Typefaces(body = FontFamily.Default),
)
