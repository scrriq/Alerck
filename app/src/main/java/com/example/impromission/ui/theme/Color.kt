package com.example.impromission.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Palette: black with green tints and emerald accents
val GreenAccent = Color(0xFF34D399)
val OnGreen = Color(0xFF04140D)
val TealAccent = Color(0xFF3FC7A6)
val GreenDeep = Color(0xFF1F8A5F)
val ContainerDark = Color(0xFF103326)
val CardBg = Color(0xFF0C1410)
val CardStroke = Color(0xFF1C3328)
val TextPrimary = Color(0xFFEDF5F0)
val TextSecondary = Color(0xFF8CA69B)
val BgBase = Color(0xFF030605)

// Diagonal black-to-green gradient used as screen background
val ImproGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFF0A1D14),
        Color(0xFF050C08),
        Color(0xFF020403)
    )
)
