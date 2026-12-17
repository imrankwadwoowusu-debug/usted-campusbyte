package com.usted.campusbyte.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.DeliveryDining
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun TrackerScreen(
    themeState: AppThemeState,
    cart: List<CartEntry>,
    onClearCart: () -> Unit,
    onBack: () -> Unit
) {
    var orderPlaced by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0.15f) }
    val animatedProgress by animateFloatAsState(targetValue = progress, label = "riderProgress")
    val textColor = if (themeState.isDark) Color.White else Color(0xFF111318)
    val subText = textColor.copy(alpha = 0.65f)
    val total = cart.sumOf { it.item.priceGhs * it.quantity }

    LaunchedEffect(orderPlaced) {
        if (orderPlaced) {
            val steps = listOf(0.30f, 0.52f, 0.78f, 1.0f)
            for (s in steps) {
                delay(2200)
                progress = s
            }
        }
    }

    val statusText = when {
        !orderPlaced -> "Ready to dispatch from campus hub"
        progress < 0.4f -> "Rider picked up your order"
        progress < 0.75f -> "Heading past Main Gate toward your hostel"
        progress < 1.0f -> "Arriving outside your block"
        else -> "Delivered! Enjoy your meal"
    }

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
            Text("Live Delivery Tracker", color = textColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(20.dp))

        // Stylized live campus route map
        GlassSurface(
            themeState = themeState,
            cornerRadius = 28.dp,
            tintAlpha = 0.16f,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        ) {
            Box(Modifier.fillMaxSize().padding(20.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val start = Offset(40f, size.height - 50f)
                    val end = Offset(size.width - 40f, 50f)
                    drawLine(
                        color = textColor.copy(alpha = 0.2f),
                        start = start,
                        end = end,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    val riderPos = Offset(
                        x = start.x + (end.x - start.x) * animatedProgress,
                        y = start.y + (end.y - start.y) * animatedProgress
                    )
                    drawLine(
                        color = themeState.accentColor,
                        start = start,
                        end = riderPos,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    drawCircle(color = Color.White, radius = 14f, center = start)
                    drawCircle(color = Color(0xFF30D158), radius = 14f, center = end)
                    drawCircle(color = themeState.accentColor, radius = 20f, center = riderPos)
                    drawCircle(color = Color.White, radius = 20f, center = riderPos, style = Stroke(width = 5f))
                }

                Row(
                    modifier = Modifier.align(Alignment.TopStart),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(themeState.accentColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.DeliveryDining, null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Rider: Kojo • Motorbike", color = textColor, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Text(statusText, color = subText, fontSize = 12.sp)
                    }
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        // Order summary
        GlassSurface(
            themeState = themeState,
            cornerRadius = 24.dp,
            tintAlpha = 0.14f,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Your Order", color = textColor, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                if (cart.isEmpty()) {
                    Text("No items in your bag yet. Swipe a shop card to add food or drinks.", color = subText, fontSize = 13.sp)
                } else {
                    cart.forEach { entry ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${entry.quantity}x ${entry.item.name}", color = textColor, fontSize = 14.sp)
                            Text("GH₵ ${String.format("%.2f", entry.item.priceGhs * entry.quantity)}", color = subText, fontSize = 14.sp)
                        }
                    }
                    HorizontalDivider(color = textColor.copy(alpha = 0.1f))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total", color = textColor, fontWeight = FontWeight.Bold)
                        Text("GH₵ ${String.format("%.2f", total)}", color = themeState.accentColor, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = {
                if (!orderPlaced && cart.isNotEmpty()) {
                    orderPlaced = true
                } else {
                    orderPlaced = false
                    progress = 0.15f
                    onClearCart()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = themeState.accentColor)
        ) {
            Text(
                if (!orderPlaced) "Place Order & Track Rider" else "Complete & Clear Bag",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }
    }
}
