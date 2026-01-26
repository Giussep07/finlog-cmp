package dev.giussepr.finlog.core.presentation.uitls

import androidx.compose.ui.graphics.Color

fun String.hexToColor(): Color {
    val cleanHex = this.removePrefix("#")

    val colorLong = when (cleanHex.length) {
        6 -> ("FF$cleanHex").toLong(16) // sin alpha → alpha = FF
        8 -> cleanHex.toLong(16)
        // Else transparent color
        else -> 0x00000000L
    }

    return Color(colorLong)
}
