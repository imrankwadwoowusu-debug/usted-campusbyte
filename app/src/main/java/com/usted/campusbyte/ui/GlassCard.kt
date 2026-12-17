package com.usted.campusbyte.ui

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun GlassSurface(
    themeState: AppThemeState,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    tintAlpha: Float = 0.22f,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val baseColor = if (themeState.isDark) Color.White else Color.Black
    val glassBg = Brush.linearGradient(
        listOf(
            baseColor.copy(alpha = if (themeState.liquidGlassEnabled) tintAlpha else tintAlpha * 0.6f),
            baseColor.copy(alpha = if (themeState.liquidGlassEnabled) tintAlpha * 0.45f else tintAlpha * 0.3f)
        )
    )
    val borderColor = if (themeState.isDark) {
        Color.White.copy(alpha = if (themeState.liquidGlassEnabled) 0.28f else 0.12f)
    } else {
        Color.Black.copy(alpha = if (themeState.liquidGlassEnabled) 0.18f else 0.08f)
    }

    Box(modifier = modifier.clip(shape)) {
        // Real-time translucent backdrop layer with hardware blur on Android 12+
        Box(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer {
                    if (themeState.liquidGlassEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                        val radius = themeState.glassBlurStrength.coerceAtLeast(1f)
                        renderEffect = RenderEffect
                            .createBlurEffect(radius, radius, Shader.TileMode.CLAMP)
                            .asComposeRenderEffect()
                    }
                }
                .background(glassBg)
                .border(BorderStroke(1.dp, borderColor), shape)
        )
        content()
    }
}
