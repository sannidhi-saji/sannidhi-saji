package com.nammapride.jatre.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val JatreColorScheme = lightColorScheme(
    primary = Primary,
    secondary = Accent,
    background = Cream,
    surface = CardWhite,
    onPrimary = CardWhite,
    onBackground = TextDark,
    onSurface = TextDark,
    error = AlertRed,
    outline = Border,
)

@Composable
fun JatreTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = JatreColorScheme,
        typography = JatreTypography,
        content = content,
    )
}
