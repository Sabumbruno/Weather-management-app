package com.quickbite.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.quickbite.app.data.model.CartItem
import com.quickbite.app.ui.theme.Divider
import com.quickbite.app.ui.theme.Orange500
import com.quickbite.app.ui.theme.TextSecondary
import com.quickbite.app.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onBackClick      : () -> Unit,
    onPlaceOrderClick: () -> Unit,
    cartViewModel    : CartViewModel = viewModel()
) {
    val cartItems by cartViewModel.cartItems.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Cart 🛒", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (cartItems.isNotEmpty()) {
                        TextButton(onClick = { cartViewModel.clearCart() }) {
                            Text("Clear All", color = Color.Red)
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (cartItems.isNotEmpty()) {
                CheckoutBottomBar(
                    subtotal    = cartViewModel.subtotal,
                    deliveryFee = cartViewModel.deliveryFee,
                    total       = cartViewModel.total,
                    onClick     = onPlaceOrderClick
                )
            }
        }
    ) { padding ->
        if (cartItems.isEmpty()) {
            EmptyCartView(modifier = Modifier.padding(padding))
        } else {
            LazyColumn(
                modifier       = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(bottom = 8.dp)
            ) {
                items(cartItems) { cartItem ->
                    CartItemRow(
                        cartItem = cartItem,
                        onAdd    = { cartViewModel.addItem(cartItem.menuItem) },
                        onRemove = { cartViewModel.removeItem(cartItem.menuItem) }
                    )
                }
                item { Spacer(Modifier.height(8.dp)) }
                item { DeliveryDetailsCard() }
            }
        }
    }
}

// ── Empty State ───────────────────────────────────────────────────────────────
@Composable
private fun EmptyCartView(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("🛒", fontSize = 64.sp)
            Spacer(Modifier.height(16.dp))
            Text("Your cart is empty", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(Modifier.height(8.dp))
            Text("Add items from a restaurant to get started", color = TextSecondary, fontSize = 14.sp)
        }
    }
}

// ── Cart Item Row ─────────────────────────────────────────────────────────────
@Composable
private fun CartItemRow(
    cartItem: CartItem,
    onAdd   : () -> Unit,
    onRemove: () -> Unit
) {
    val item = cartItem.menuItem
    ListItem(
        leadingContent  = { Text(item.emoji, fontSize = 32.sp) },
        headlineContent = { Text(item.name, fontWeight = FontWeight.SemiBold) },
        supportingContent = { Text("$${String.format("%.2f", item.price)} each", color = TextSecondary, fontSize = 13.sp) },
        trailingContent = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "$${String.format("%.2f", cartItem.subtotal)}",
                    fontWeight = FontWeight.Bold,
                    fontSize   = 14.sp,
                    color      = Orange500
                )
                Spacer(Modifier.width(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FilledIconButton(
                        onClick  = onRemove,
                        modifier = Modifier.size(28.dp),
                        colors   = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (cartItem.quantity == 1) Color(0xFFFFEBEB) else Orange500
                        )
                    ) {
                        if (cartItem.quantity == 1) {
                            Icon(Icons.Default.Delete, contentDescription = "Remove",
                                tint = Color.Red, modifier = Modifier.size(14.dp))
                        } else {
                            Text("−", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                    }
                    Text("${cartItem.quantity}", modifier = Modifier.padding(horizontal = 8.dp),
                        fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    FilledIconButton(
                        onClick  = onAdd,
                        modifier = Modifier.size(28.dp),
                        colors   = IconButtonDefaults.filledIconButtonColors(containerColor = Orange500)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White,
                            modifier = Modifier.size(14.dp))
                    }
                }
            }
        }
    )
    HorizontalDivider(color = Divider, thickness = 0.5.dp, modifier = Modifier.padding(horizontal = 16.dp))
}

// ── Delivery Details ──────────────────────────────────────────────────────────
@Composable
private fun DeliveryDetailsCard() {
    Card(
        modifier  = Modifier.fillMaxWidth().padding(16.dp),
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📍 Delivery Address", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.height(6.dp))
            Text("123 Main Street, My City", color = TextSecondary, fontSize = 14.sp)
            Spacer(Modifier.height(4.dp))
            Text("Estimated time: 25-35 min", color = TextSecondary, fontSize = 13.sp)
        }
    }
}

// ── Checkout Bottom Bar ───────────────────────────────────────────────────────
@Composable
private fun CheckoutBottomBar(
    subtotal   : Double,
    deliveryFee: Double,
    total      : Double,
    onClick    : () -> Unit
) {
    Surface(shadowElevation = 12.dp) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Subtotal", color = TextSecondary, fontSize = 14.sp)
                Text("$${String.format("%.2f", subtotal)}", fontSize = 14.sp)
            }
            Spacer(Modifier.height(4.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Delivery fee", color = TextSecondary, fontSize = 14.sp)
                Text("$${String.format("%.2f", deliveryFee)}", fontSize = 14.sp)
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Total", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("$${String.format("%.2f", total)}", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Orange500)
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick  = onClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape    = RoundedCornerShape(14.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Orange500)
            ) {
                Text("Place Order  →", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}
