package com.quickbite.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quickbite.app.data.model.OrderStatus
import com.quickbite.app.ui.theme.Divider
import com.quickbite.app.ui.theme.Green500
import com.quickbite.app.ui.theme.Orange500
import com.quickbite.app.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderTrackingScreen(onBackToHome: () -> Unit) {
    val steps = OrderStatus.entries
    var currentStep by remember { mutableIntStateOf(0) }

    // Auto-advance through steps for demo purposes
    LaunchedEffect(Unit) {
        while (currentStep < steps.lastIndex) {
            delay(2500)
            currentStep++
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Order Tracking 📦", fontWeight = FontWeight.Bold) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))

            // ── Order ID Card ─────────────────────────────────────────────
            Card(
                shape     = RoundedCornerShape(16.dp),
                colors    = CardDefaults.cardColors(containerColor = Orange500),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier            = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Order #QB-00428", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("Estimated delivery: 25-35 min", color = Color.White.copy(alpha = 0.85f), fontSize = 13.sp)
                }
            }

            Spacer(Modifier.height(32.dp))

            // ── Status stepper ────────────────────────────────────────────
            Text("Order Status", fontWeight = FontWeight.Bold, fontSize = 17.sp, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))

            steps.forEachIndexed { index, status ->
                StatusStep(
                    status    = status,
                    isActive  = index == currentStep,
                    isDone    = index < currentStep,
                    isLast    = index == steps.lastIndex
                )
            }

            Spacer(Modifier.weight(1f))

            // ── Delivery Agent Card ───────────────────────────────────────
            if (currentStep >= 3) {
                DeliveryAgentCard()
                Spacer(Modifier.height(16.dp))
            }

            // ── Back to Home Button (shown when delivered) ────────────────
            if (currentStep == steps.lastIndex) {
                Button(
                    onClick  = onBackToHome,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape    = RoundedCornerShape(14.dp),
                    colors   = ButtonDefaults.buttonColors(containerColor = Orange500)
                ) {
                    Text("Back to Home", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Spacer(Modifier.height(24.dp))
            } else {
                OutlinedButton(
                    onClick  = onBackToHome,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape    = RoundedCornerShape(14.dp)
                ) {
                    Text("Continue Shopping", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

// ── Status Step ───────────────────────────────────────────────────────────────
@Composable
private fun StatusStep(
    status  : OrderStatus,
    isActive: Boolean,
    isDone  : Boolean,
    isLast  : Boolean
) {
    val pulseAnim = rememberInfiniteTransition(label = "pulse")
    val scale by pulseAnim.animateFloat(
        initialValue   = 1f,
        targetValue    = if (isActive) 1.15f else 1f,
        animationSpec  = infiniteRepeatable(tween(700), RepeatMode.Reverse),
        label          = "scale"
    )

    Row(
        modifier          = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        // Left: dot + connector line
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(
                        when {
                            isDone   -> Green500
                            isActive -> Orange500
                            else     -> Divider
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text     = if (isDone) "✓" else status.emoji,
                    fontSize = if (isDone) 16.sp else 18.sp,
                    color    = if (isDone || isActive) Color.White else TextSecondary
                )
            }
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(40.dp)
                        .background(if (isDone) Green500 else Divider)
                )
            }
        }

        Spacer(Modifier.width(14.dp))

        // Right: text
        Column(modifier = Modifier.padding(top = 6.dp)) {
            Text(
                text       = status.label,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                fontSize   = 15.sp,
                color      = when {
                    isDone   -> Green500
                    isActive -> Orange500
                    else     -> TextSecondary
                }
            )
            if (isActive) {
                Spacer(Modifier.height(2.dp))
                Text("In progress…", color = TextSecondary, fontSize = 12.sp)
            }
        }
    }
}

// ── Delivery Agent Card ───────────────────────────────────────────────────────
@Composable
private fun DeliveryAgentCard() {
    Card(
        shape  = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier          = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp).clip(CircleShape).background(Orange500.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Text("🛵", fontSize = 24.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("James Rider", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text("Your delivery partner", color = TextSecondary, fontSize = 13.sp)
            }
            OutlinedButton(onClick = {}, shape = RoundedCornerShape(10.dp)) {
                Text("📞 Call")
            }
        }
    }
}
