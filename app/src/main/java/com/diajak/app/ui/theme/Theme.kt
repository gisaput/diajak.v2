package com.diajak.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf

val LocalDiajak = staticCompositionLocalOf { LightColors }

object Diajak {
    val colors: DiajakColors
        @Composable @ReadOnlyComposable get() = LocalDiajak.current
}

@Composable
fun DiajakTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val c = if (dark) DarkColors else LightColors
    val scheme = if (dark) {
        darkColorScheme(primary = Accent, onPrimary = OnAccent, background = c.bg, surface = c.bg,
            onBackground = c.fg, onSurface = c.fg)
    } else {
        lightColorScheme(primary = Accent, onPrimary = OnAccent, background = c.bg, surface = c.bg,
            onBackground = c.fg, onSurface = c.fg)
    }
    CompositionLocalProvider(LocalDiajak provides c) {
        MaterialTheme(colorScheme = scheme, content = content)
    }
}
