package com.quickbite.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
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
import com.quickbite.app.data.model.Restaurant
import com.quickbite.app.ui.theme.Divider
import com.quickbite.app.ui.theme.Orange500
import com.quickbite.app.ui.theme.TextSecondary
import com.quickbite.app.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onRestaurantClick: (Int, String) -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("QuickBite 🍔", fontWeight = FontWeight.ExtraBold, fontSize = 22.sp)
                        Text("Deliver to: My Location 📍", fontSize = 12.sp, color = TextSecondary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // ── Search bar ──────────────────────────────────────────────────
            item {
                OutlinedTextField(
                    value         = uiState.searchQuery,
                    onValueChange = viewModel::onSearchQueryChange,
                    placeholder   = { Text("Search restaurants or cuisines…") },
                    leadingIcon   = { Icon(Icons.Default.Search, contentDescription = null) },
                    shape         = RoundedCornerShape(16.dp),
                    singleLine    = true,
                    modifier      = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
            }

            // ── Filter chips ────────────────────────────────────────────────
            item {
                LazyRow(
                    contentPadding    = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(viewModel.filterOptions) { filter ->
                        FilterChip(
                            selected = uiState.selectedFilter == filter,
                            onClick  = { viewModel.onFilterSelected(filter) },
                            label    = { Text(filter) },
                            colors   = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Orange500,
                                selectedLabelColor     = Color.White
                            )
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
            }

            // ── Promo banner ────────────────────────────────────────────────
            item {
                PromoBanner()
                Spacer(Modifier.height(16.dp))
            }

            // ── Section header ──────────────────────────────────────────────
            item {
                Text(
                    text     = if (uiState.searchQuery.isBlank()) "🔥 Popular Near You" else "Search Results",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            // ── Restaurant cards ─────────────────────────────────────────────
            if (uiState.restaurants.isEmpty()) {
                item {
                    Box(Modifier.fillMaxWidth().padding(48.dp), contentAlignment = Alignment.Center) {
                        Text("No restaurants found 😔", color = TextSecondary)
                    }
                }
            } else {
                items(uiState.restaurants) { restaurant ->
                    RestaurantCard(
                        restaurant = restaurant,
                        onClick    = { onRestaurantClick(restaurant.id, restaurant.name) }
                    )
                }
            }
        }
    }
}

// ── Promo Banner ──────────────────────────────────────────────────────────────
@Composable
private fun PromoBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Orange500)
            .padding(20.dp)
    ) {
        Column {
            Text("🎉 Free Delivery Today!", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(Modifier.height(4.dp))
            Text("On your first 3 orders. Use code QUICKBITE", color = Color.White.copy(alpha = 0.9f), fontSize = 13.sp)
        }
    }
}

// ── Restaurant Card ───────────────────────────────────────────────────────────
@Composable
private fun RestaurantCard(
    restaurant: Restaurant,
    onClick   : () -> Unit
) {
    Card(
        modifier  = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() },
        shape     = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Emoji thumbnail
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Orange500.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Text(restaurant.imageEmoji, fontSize = 36.sp)
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(restaurant.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f))
                    if (!restaurant.isOpen) {
                        Text("Closed", color = Color.Red, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(Modifier.height(2.dp))
                Text(restaurant.cuisine, color = TextSecondary, fontSize = 13.sp)

                Spacer(Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFC107), modifier = Modifier.size(14.dp))
                    Text(" ${restaurant.rating}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text("  •  ${restaurant.deliveryTime}", color = TextSecondary, fontSize = 13.sp)
                    Text("  •  ${restaurant.deliveryFee}", color = TextSecondary, fontSize = 13.sp)
                }

                if (restaurant.tags.isNotEmpty()) {
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        restaurant.tags.forEach { tag ->
                            TagChip(tag)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TagChip(label: String) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(Orange500.copy(alpha = 0.12f))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Text(label, fontSize = 11.sp, color = Orange500, fontWeight = FontWeight.SemiBold)
    }
}
