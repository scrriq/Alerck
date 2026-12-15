package com.example.impromission.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ImproColorScheme = darkColorScheme(
    primary = GreenAccent,
    onPrimary = OnGreen,
    primaryContainer = ContainerDark,
    onPrimaryContainer = GreenAccent,
    secondary = TealAccent,
    onSecondary = OnGreen,
    secondaryContainer = ContainerDark,
    onSecondaryContainer = TealAccent,
    tertiary = GreenDeep,
    onTertiary = OnGreen,
    background = BgBase,
    onBackground = TextPrimary,
    surface = CardBg,
    onSurface = TextPrimary,
    surfaceVariant = CardBg,
    onSurfaceVariant = TextSecondary,
    outline = CardStroke,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ImproColorScheme,
        typography = Typography,
        content = content
    )
}
