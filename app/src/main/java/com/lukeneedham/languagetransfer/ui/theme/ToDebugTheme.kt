package com.lukeneedham.languagetransfer.ui.theme

import com.lukeneedham.common.ui.DebugTheme

/** What the shared library's debug pages are drawn with, so that they match the app. */
fun AppThemeValues.toDebugTheme() = DebugTheme(
    background = colors.background,
    onBackground = colors.text.primary,
    surface = colors.card,
    onSurface = colors.text.primary,
    fontFamily = typefaces.body,
)
