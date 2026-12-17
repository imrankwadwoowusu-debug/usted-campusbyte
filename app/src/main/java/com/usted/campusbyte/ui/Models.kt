package com.usted.campusbyte.ui

import androidx.compose.ui.graphics.Color

enum class ShopCategory(val label: String) {
    ALL("All"),
    FOOD("Food"),
    DRINKS("Drinks"),
    WATER("Water"),
    JUNK("Junk Food")
}

data class MenuItem(
    val id: String,
    val name: String,
    val priceGhs: Double
)

data class CampusShop(
    val id: String,
    val name: String,
    val tag: String,
    val category: ShopCategory,
    val eta: String,
    val gradientStart: Color,
    val gradientEnd: Color,
    val items: List<MenuItem>
)

data class CartEntry(
    val shopName: String,
    val item: MenuItem,
    val quantity: Int
)

val SampleShops = listOf(
    CampusShop(
        id = "waakye-hub",
        name = "Mama Esi Kitchen",
        tag = "HOT FOOD • 12 MIN",
        category = ShopCategory.FOOD,
        eta = "12 mins",
        gradientStart = Color(0xFF3A1C71),
        gradientEnd = Color(0xFFD76D77),
        items = listOf(
            MenuItem("m1", "Special Waakye + Wele", 35.0),
            MenuItem("m2", "Jollof & Grilled Chicken", 45.0),
            MenuItem("m3", "Fried Rice Combo", 40.0)
        )
    ),
    CampusShop(
        id = "chill-drinks",
        name = "Campus Fizz Bar",
        tag = "COLD DRINKS • 8 MIN",
        category = ShopCategory.DRINKS,
        eta = "8 mins",
        gradientStart = Color(0xFF0F2027),
        gradientEnd = Color(0xFF2C5364),
        items = listOf(
            MenuItem("d1", "Iced Sobolo (Ginger)", 15.0),
            MenuItem("d2", "Fresh Pineapple Juice", 18.0),
            MenuItem("d3", "Malta Guinness Can", 12.0)
        )
    ),
    CampusShop(
        id = "aqua-spot",
        name = "PureDrop Water Depot",
        tag = "WATER • 6 MIN",
        category = ShopCategory.WATER,
        eta = "6 mins",
        gradientStart = Color(0xFF134E5E),
        gradientEnd = Color(0xFF71B280),
        items = listOf(
            MenuItem("w1", "500ml Mineral Water (Pack)", 25.0),
            MenuItem("w2", "1.5L Cold Bottle Water", 8.0),
            MenuItem("w3", "Sachet Water Bag", 12.0)
        )
    ),
    CampusShop(
        id = "snack-bite",
        name = "Byte Crunch Corner",
        tag = "JUNK FOOD • 10 MIN",
        category = ShopCategory.JUNK,
        eta = "10 mins",
        gradientStart = Color(0xFF232526),
        gradientEnd = Color(0xFF6B2D5C),
        items = listOf(
            MenuItem("j1", "Loaded Beef Shawarma", 32.0),
            MenuItem("j2", "Crispy Chicken Wings", 38.0),
            MenuItem("j3", "Cheese Burger & Fries", 48.0)
        )
    )
)
