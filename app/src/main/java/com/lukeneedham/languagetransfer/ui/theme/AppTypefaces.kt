package com.lukeneedham.languagetransfer.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.font.FontFamily

/** Every typeface the app uses, read as `AppTheme.current.typefaces`. Named for what it is used for. */
@Immutable
data class AppTypefaces(
    /** All text in the app. */
    val body: FontFamily,
)

internal val DefaultAppTypefaces = AppTypefaces(body = FontFamily.Default)
