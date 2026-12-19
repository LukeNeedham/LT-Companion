package com.lukeneedham.languagetransfer.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

val LocalAppTheme = staticCompositionLocalOf<AppThemeValues> { error("No AppTheme provided") }

/** The app's own theme, set up by hand with a composition local, and no Material theme. The app is light only. */
@Composable
fun AppTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalAppTheme provides LightAppThemeValues, content = content)
}

object AppTheme {
    val current: AppThemeValues
        @Composable get() = LocalAppTheme.current
}
