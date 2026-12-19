package com.lukeneedham.languagetransfer.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Every colour the app uses, read as `AppTheme.current.colors`. A colour is named for what it is used for, never for a Material slot.
 */
@Immutable
data class AppColors(
    /** Behind every page. */
    val background: Color,
    /** Translucent cards, bars and buttons sitting on the [background] or on a lesson gradient. */
    val card: Color,
    /** The text on the [background] and on a [card]. */
    val textPrimary: Color,
    /** Text and icons on a lesson's coloured gradient. */
    val textOnGradient: Color,
    /** Outline of a lesson checkbox that is not completed, and the bookmark icon. */
    val idleIndicator: Color,
    /** The unfilled track of the lesson progress bar. */
    val progressTrack: Color,
)

internal val LightAppColors = AppColors(
    background = Color(0xFFE9E9E9),
    card = Color.White.copy(alpha = 0.7f),
    textPrimary = Color.Black,
    textOnGradient = Color.White,
    idleIndicator = Color.LightGray,
    progressTrack = Color.White,
)
