package com.usted.campusbyte.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

val AccentPresets = listOf(
    Color(0xFF0A84FF), // Electric Blue
    Color(0xFFBF5AF2), // Liquid Violet
    Color(0xFFFF375F), // Berry Rose
    Color(0xFF30D158), // Campus Mint
    Color(0xFFFF9F0A), // Warm Amber
    Color(0xFF64D2FF)  // Ice Cyan
)

class AppThemeState {
    var isDark by mutableStateOf(true)
    var liquidGlassEnabled by mutableStateOf(true)
    var glassBlurStrength by mutableFloatStateOf(20f)
    var accentColor by mutableStateOf(AccentPresets.first())
}
