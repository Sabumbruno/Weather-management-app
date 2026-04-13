package com.quickbite.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.quickbite.app.data.model.MenuCategory
import com.quickbite.app.data.model.MenuItem
import com.quickbite.app.data.repository.FakeDataRepository
import com.quickbite.app.ui.theme.Green500
import com.quickbite.app.ui.theme.Orange500
import com.quickbite.app.ui.theme.TextSecondary
import com.quickbite.app.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    restaurantId  : Int,
    restaurantName: String,
    onBackClick   : () -> Unit,
    onCartClick   : () -> Unit,
    cartViewModel : CartViewModel = viewModel()
) {
    val cartItems by cartViewModel.cartItems.collectAsStateWithLifecycle()
    val categories = remember(restaurantId) { FakeDataRepository.getMenuForRestaurant(restaurantId) }
    val itemCount  = cartViewModel.itemCount

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(restaurantName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Menu", color = TextSecondary, fontSize = 12.sp)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (itemCount > 0) {
                        BadgedBox(
                            badge = { Badge { Text("$itemCount") } },
                            modifier = Modifier.padding(end = 8.dp)
                        ) {
                            IconButton(onClick = onCartClick) {
                                Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = Orange500)
                            }
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (itemCount > 0) {
                CartBottomBar(
                    itemCount = itemCount,
                    total     = cartViewModel.total,
                    onClick   = onCartClick
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier       = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            categories.forEach { category ->
                item {
                    CategoryHeader(category.name)
                }
                items(category.items) { menuItem ->
                    MenuItemCard(
                        item     = menuItem,
                        quantity = cartViewModel.getQuantity(menuItem.id),
                        onAdd    = { cartViewModel.addItem(menuItem) },
                        onRemove = { cartViewModel.removeItem(menuItem) }
                    )
                }
            }
        }
    }
}

// ── Category Header ───────────────────────────────────────────────────────────
@Composable
private fun CategoryHeader(name: String) {
    Text(
        text       = name,
        fontWeight = FontWeight.ExtraBold,
        fontSize   = 18.sp,
        modifier   = Modifier.padding(start = 16.dp, top = 20.dp, bottom = 8.dp)
    )
}

// ── Menu Item Card ────────────────────────────────────────────────────────────
@Composable
private fun MenuItemCard(
    item    : MenuItem,
    quantity: Int,
    onAdd   : () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier  = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 5.dp),
        shape     = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier          = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Emoji food icon
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Orange500.copy(alpha = 0.10f)),
                contentAlignment = Alignment.Center
            ) {
                Text(item.emoji, fontSize = 30.sp)
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(item.name, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, modifier = Modifier.weight(1f))
                    if (item.isPopular) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0xFFFFF0E0))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("🔥 Popular", fontSize = 10.sp, color = Orange500, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (item.isVeg) {
                        Spacer(Modifier.width(4.dp))
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(Color(0xFFE8F5E9))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("🌿 Veg", fontSize = 10.sp, color = Green500, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(Modifier.height(2.dp))
                Text(item.description, color = TextSecondary, fontSize = 12.sp, maxLines = 2)
                Spacer(Modifier.height(6.dp))

                Row(
                    verticalAlignment  = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("$${String.format("%.2f", item.price)}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Orange500)

                    if (quantity == 0) {
                        FilledIconButton(
                            onClick = onAdd,
                            modifier = Modifier.size(32.dp),
                            colors = IconButtonDefaults.filledIconButtonColors(containerColor = Orange500)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    } else {
                        QuantitySelector(quantity = quantity, onAdd = onAdd, onRemove = onRemove)
                    }
                }
            }
        }
    }
}

// ── Quantity Selector ─────────────────────────────────────────────────────────
@Composable
private fun QuantitySelector(quantity: Int, onAdd: () -> Unit, onRemove: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        FilledIconButton(
            onClick  = onRemove,
            modifier = Modifier.size(28.dp),
            colors   = IconButtonDefaults.filledIconButtonColors(containerColor = Orange500)
        ) {
            Text("−", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        Text(
            text     = "$quantity",
            modifier = Modifier.padding(horizontal = 10.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
        FilledIconButton(
            onClick  = onAdd,
            modifier = Modifier.size(28.dp),
            colors   = IconButtonDefaults.filledIconButtonColors(containerColor = Orange500)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(14.dp))
        }
    }
}

// ── Cart Bottom Bar ───────────────────────────────────────────────────────────
@Composable
private fun CartBottomBar(itemCount: Int, total: Double, onClick: () -> Unit) {
    Surface(shadowElevation = 8.dp) {
        Button(
            onClick  = onClick,
            modifier = Modifier.fillMaxWidth().padding(16.dp).height(52.dp),
            shape    = RoundedCornerShape(14.dp),
            colors   = ButtonDefaults.buttonColors(containerColor = Orange500)
        ) {
            Text("🛒 View Cart ($itemCount items)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.weight(1f))
            Text("$${String.format("%.2f", total)}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}
