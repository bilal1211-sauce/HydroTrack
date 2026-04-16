package com.hydrotrack.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

val healthTips = listOf(
    "Drink water first thing in the morning to kickstart your metabolism",
    "Even 1–2% dehydration reduces brain performance noticeably",
    "Drinking before meals can cut calorie intake by up to 13%",
    "Proper hydration improves skin elasticity and reduces wrinkles",
    "Water flushes toxins through your kidneys — drink consistently",
    "Headaches are often the first sign of dehydration",
    "Athletes need 500–1000 ml extra water per hour of exercise",
    "Carry a water bottle everywhere — visibility means more drinking",
    "Cold water burns slightly more calories as your body warms it",
    "Add lemon or mint to water if plain water feels boring"
)

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun HealthTipsBanner() {
    var index by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(4000)
            index = (index + 1) % healthTips.size
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFE3F2FD))
            .padding(horizontal = 14.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF1976D2)),
            contentAlignment = Alignment.Center
        ) {
            Text("💡", fontSize = 13.sp)
        }
        Spacer(Modifier.width(10.dp))
        AnimatedContent(
            targetState = index,
            transitionSpec = {
                (slideInVertically(tween(350)) { it } + fadeIn(tween(350))) togetherWith
                (slideOutVertically(tween(350)) { -it } + fadeOut(tween(350)))
            },
            modifier = Modifier.weight(1f),
            label = "tip"
        ) { i ->
            Text(
                text = healthTips[i],
                fontSize = 12.sp,
                color = Color(0xFF1565C0),
                fontWeight = FontWeight.Medium,
                lineHeight = 16.sp
            )
        }
    }
}
