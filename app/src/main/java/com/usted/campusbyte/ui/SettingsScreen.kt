package com.usted.campusbyte.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(
    themeState: AppThemeState,
    onBack: () -> Unit
) {
    val textColor = if (themeState.isDark) Color.White else Color(0xFF111318)
    val subText = textColor.copy(alpha = 0.65f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            GlassSurface(
                themeState = themeState,
                cornerRadius = 50.dp,
                modifier = Modifier
                    .size(40.dp)
                    .clickable { onBack() }
            ) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back", tint = textColor)
                }
            }
            Spacer(Modifier.width(12.dp))
            Text("Settings", color = textColor, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(20.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                Text("APPEARANCE", color = subText, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))

                GlassSurface(
                    themeState = themeState,
                    cornerRadius = 24.dp,
                    tintAlpha = 0.14f,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        // Dark / Light Mode toggle
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(themeState.accentColor.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Rounded.DarkMode, null, tint = themeState.accentColor)
                                }
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text("Dark Mode", color = textColor, fontWeight = FontWeight.SemiBold)
                                    Text(if (themeState.isDark) "Sleek dark surfaces" else "Bright daylight mode", color = subText, fontSize = 12.sp)
                                }
                            }
                            Switch(
                                checked = themeState.isDark,
                                onCheckedChange = { themeState.isDark = it }
                            )
                        }

                        HorizontalDivider(color = textColor.copy(alpha = 0.08f))

                        // Real-time Liquid Glass toggle
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(themeState.accentColor.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, null, tint = themeState.accentColor)
                                }
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text("Liquid Glass UI", color = textColor, fontWeight = FontWeight.SemiBold)
                                    Text("Real-time frosted blur & highlights", color = subText, fontSize = 12.sp)
                                }
                            }
                            Switch(
                                checked = themeState.liquidGlassEnabled,
                                onCheckedChange = { themeState.liquidGlassEnabled = it }
                            )
                        }

                        if (themeState.liquidGlassEnabled) {
                            Column {
                                Text(
                                    "Glass Blur Depth: ${themeState.glassBlurStrength.toInt()} px",
                                    color = subText,
                                    fontSize = 12.sp
                                )
                                Slider(
                                    value = themeState.glassBlurStrength,
                                    onValueChange = { themeState.glassBlurStrength = it },
                                    valueRange = 4f..40f,
                                    colors = SliderDefaults.colors(
                                        thumbColor = themeState.accentColor,
                                        activeTrackColor = themeState.accentColor
                                    )
                                )
                            }
                        }

                        HorizontalDivider(color = textColor.copy(alpha = 0.08f))

                        // Custom Accent Color picker
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(themeState.accentColor.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.Palette, null, tint = themeState.accentColor)
                            }
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("Theme Accent Color", color = textColor, fontWeight = FontWeight.SemiBold)
                                Text("Pick your custom highlight color", color = subText, fontSize = 12.sp)
                            }
                        }

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(AccentPresets) { color ->
                                val selected = color == themeState.accentColor
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                        .then(
                                            if (selected) Modifier.border(3.dp, textColor, CircleShape)
                                            else Modifier
                                        )
                                        .clickable { themeState.accentColor = color }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
