package com.usted.campusbyte.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.absoluteValue

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    themeState: AppThemeState,
    cartCount: Int,
    onAddToCart: (String, MenuItem) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenTracker: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf(ShopCategory.ALL) }
    val filteredShops = remember(selectedCategory) {
        if (selectedCategory == ShopCategory.ALL) SampleShops
        else SampleShops.filter { it.category == selectedCategory }
    }
    val pagerState = rememberPagerState(pageCount = { filteredShops.size })
    val textColor = if (themeState.isDark) Color.White else Color(0xFF111318)
    val subTextColor = textColor.copy(alpha = 0.7f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(top = 12.dp, bottom = 16.dp)
    ) {
        // Minimal top app bar matching your reference
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(themeState.accentColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text("CB", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        "Usted CampusByte",
                        color = textColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text("Campus food & delivery", color = subTextColor, fontSize = 11.sp)
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GlassSurface(
                    themeState = themeState,
                    cornerRadius = 50.dp,
                    modifier = Modifier
                        .clickable { onOpenTracker() }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.ShoppingBag,
                            contentDescription = "Orders",
                            tint = textColor,
                            modifier = Modifier.size(18.dp)
                        )
                        if (cartCount > 0) {
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "$cartCount",
                                color = themeState.accentColor,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
                GlassSurface(
                    themeState = themeState,
                    cornerRadius = 50.dp,
                    modifier = Modifier
                        .size(40.dp)
                        .clickable { onOpenSettings() }
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(Icons.Rounded.Settings, "Settings", tint = textColor, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))

        // Category filter pills (Food, Drinks, Water, Junk Food)
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(ShopCategory.entries) { cat ->
                val isSelected = cat == selectedCategory
                val chipBg = if (isSelected) themeState.accentColor
                else if (themeState.isDark) Color.White.copy(alpha = 0.08f)
                else Color.Black.copy(alpha = 0.06f)

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(chipBg)
                        .clickable { selectedCategory = cat }
                        .padding(horizontal = 16.dp, vertical = 9.dp)
                ) {
                    Text(
                        cat.label,
                        color = if (isSelected) Color.White else textColor,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        fontSize = 13.sp
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // Tall swipeable card deck with perspective scale
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 28.dp),
            pageSpacing = 14.dp,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) { page ->
            val shop = filteredShops[page]
            val pageOffset = ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        val scale = 1f - (pageOffset * 0.08f).coerceIn(0f, 0.08f)
                        scaleX = scale
                        scaleY = scale
                        alpha = 1f - (pageOffset * 0.25f).coerceIn(0f, 0.3f)
                    }
                    .clip(RoundedCornerShape(32.dp))
                    .background(
                        Brush.verticalGradient(listOf(shop.gradientStart, shop.gradientEnd))
                    )
                    .padding(20.dp)
            ) {
                // Top pill tag & overflow icon
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color.Black.copy(alpha = 0.35f))
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(shop.tag, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Icon(Icons.Rounded.MoreVert, contentDescription = null, tint = Color.White)
                }

                // Centerpiece typography
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(bottom = 120.dp)
                ) {
                    Text(
                        shop.name,
                        color = Color.White,
                        fontSize = 32.sp,
                        lineHeight = 36.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Tap any item below to add to your CampusByte order",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 14.sp
                    )
                }

                // Bottom frosted menu pills inside the card
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    shop.items.forEach { item ->
                        GlassSurface(
                            themeState = themeState,
                            cornerRadius = 18.dp,
                            tintAlpha = 0.24f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onAddToCart(shop.name, item) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(item.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                                    Text("GH₵ ${String.format("%.2f", item.priceGhs)}", color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
                                }
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(CircleShape)
                                        .background(themeState.accentColor),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Rounded.Add, "Add", tint = Color.White, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
