package com.usted.campusbyte

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.usted.campusbyte.ui.*

private enum class AppScreen { HOME, SETTINGS, TRACKER }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeState = remember { AppThemeState() }
            var currentScreen by remember { mutableStateOf(AppScreen.HOME) }
            val cart = remember { mutableStateListOf<CartEntry>() }

            val colorScheme = if (themeState.isDark) {
                darkColorScheme(primary = themeState.accentColor)
            } else {
                lightColorScheme(primary = themeState.accentColor)
            }

            val bgBrush = if (themeState.isDark) {
                Brush.verticalGradient(listOf(Color(0xFF0A0B0F), Color(0xFF141824)))
            } else {
                Brush.verticalGradient(listOf(Color(0xFFF3F5FA), Color(0xFFE3E8F2)))
            }

            MaterialTheme(colorScheme = colorScheme) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(bgBrush)
                ) {
                    Crossfade(targetState = currentScreen, label = "screen") { screen ->
                        when (screen) {
                            AppScreen.HOME -> HomeScreen(
                                themeState = themeState,
                                cartCount = cart.sumOf { it.quantity },
                                onAddToCart = { shopName, item ->
                                    val idx = cart.indexOfFirst { it.item.id == item.id }
                                    if (idx >= 0) {
                                        val existing = cart[idx]
                                        cart[idx] = existing.copy(quantity = existing.quantity + 1)
                                    } else {
                                        cart.add(CartEntry(shopName, item, 1))
                                    }
                                },
                                onOpenSettings = { currentScreen = AppScreen.SETTINGS },
                                onOpenTracker = { currentScreen = AppScreen.TRACKER }
                            )
                            AppScreen.SETTINGS -> SettingsScreen(
                                themeState = themeState,
                                onBack = { currentScreen = AppScreen.HOME }
                            )
                            AppScreen.TRACKER -> TrackerScreen(
                                themeState = themeState,
                                cart = cart,
                                onClearCart = { cart.clear() },
                                onBack = { currentScreen = AppScreen.HOME }
                            )
                        }
                    }
                }
            }
        }
    }
}
