package com.quickbite.app.data.model

// ── Restaurant ────────────────────────────────────────────────────────────────
data class Restaurant(
    val id          : Int,
    val name        : String,
    val cuisine     : String,
    val rating      : Double,
    val deliveryTime: String,   // e.g. "20-30 min"
    val deliveryFee : String,   // e.g. "Free" or "$1.99"
    val imageEmoji  : String,   // placeholder emoji instead of image URL
    val isOpen      : Boolean = true,
    val tags        : List<String> = emptyList()
)

// ── Menu ──────────────────────────────────────────────────────────────────────
data class MenuCategory(
    val name  : String,
    val items : List<MenuItem>
)

data class MenuItem(
    val id          : Int,
    val name        : String,
    val description : String,
    val price       : Double,
    val emoji       : String,
    val isPopular   : Boolean = false,
    val isVeg       : Boolean = false
)

// ── Cart ──────────────────────────────────────────────────────────────────────
data class CartItem(
    val menuItem : MenuItem,
    val quantity : Int
) {
    val subtotal: Double get() = menuItem.price * quantity
}

// ── Order status (for tracking) ───────────────────────────────────────────────
enum class OrderStatus(val label: String, val emoji: String) {
    PLACED      ("Order Placed",        "📋"),
    CONFIRMED   ("Restaurant Confirmed","✅"),
    PREPARING   ("Preparing Your Food", "👨‍🍳"),
    OUT_FOR_DELIVERY("Out for Delivery","🛵"),
    DELIVERED   ("Delivered!",          "🎉")
}
