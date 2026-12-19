package com.lukeneedham.languagetransfer.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/**
 * What the theme holds, in groups: the [colors] and the [typefaces]. Read with `AppTheme.current`, so a colour is
 * `AppTheme.current.colors.background`. No text styles: each composable sets its own size.
 */
@Immutable
data class AppThemeValues(
    val colors: Colors,
    val typefaces: Typefaces,
) {
    /** Every colour the app uses. A colour is named for what it is used for, never for a Material slot. */
    @Immutable
    data class Colors(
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

    /** Every typeface the app uses, named for what it is used for. */
    @Immutable
    data class Typefaces(
        /** All text in the app. */
        val body: FontFamily,
    )
}
