package com.quickbite.app.viewmodel

import androidx.lifecycle.ViewModel
import com.quickbite.app.data.model.CartItem
import com.quickbite.app.data.model.MenuItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CartViewModel : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    // ── Derived totals ────────────────────────────────────────────────────────
    val itemCount: Int   get() = _cartItems.value.sumOf { it.quantity }
    val subtotal : Double get() = _cartItems.value.sumOf { it.subtotal }
    val deliveryFee: Double = 1.99
    val total    : Double get() = if (subtotal > 0) subtotal + deliveryFee else 0.0

    // ── Actions ───────────────────────────────────────────────────────────────
    fun addItem(item: MenuItem) {
        _cartItems.update { current ->
            val existing = current.find { it.menuItem.id == item.id }
            if (existing != null) {
                current.map {
                    if (it.menuItem.id == item.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                current + CartItem(menuItem = item, quantity = 1)
            }
        }
    }

    fun removeItem(item: MenuItem) {
        _cartItems.update { current ->
            val existing = current.find { it.menuItem.id == item.id }
            when {
                existing == null       -> current
                existing.quantity == 1 -> current.filter { it.menuItem.id != item.id }
                else -> current.map {
                    if (it.menuItem.id == item.id) it.copy(quantity = it.quantity - 1) else it
                }
            }
        }
    }

    fun getQuantity(itemId: Int): Int =
        _cartItems.value.find { it.menuItem.id == itemId }?.quantity ?: 0

    fun clearCart() {
        _cartItems.update { emptyList() }
    }
}
