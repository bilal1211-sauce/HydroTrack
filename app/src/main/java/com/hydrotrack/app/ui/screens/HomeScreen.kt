package com.hydrotrack.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hydrotrack.app.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateStats: () -> Unit,
    onNavigateProfile: () -> Unit,
    vm: HomeViewModel = viewModel()
) {
    val state by vm.uiState.collectAsState()

    val animProgress by animateFloatAsState(
        targetValue = state.progress,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 120f),
        label = "progress"
    )

    val waveOffset by rememberInfiniteTransition(label = "wave").animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(2500, easing = LinearEasing)),
        label = "wave"
    )

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                "Good morning, ${state.userName}",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp
                            )
                            Text(state.dateString, fontSize = 11.sp, color = Color(0xFF90A4AE))
                        }
                    },
                    actions = {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color(0xFFFFF8E1),
                            border = BorderStroke(1.dp, Color(0xFFFFE082))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("🔥", fontSize = 13.sp)
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    "${state.streak} day streak",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFFF57F17)
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
                HorizontalDivider(color = Color(0xFFD6EEFF))
                HealthTipsBanner()
                HorizontalDivider(color = Color(0xFFD6EEFF))
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 0.dp) {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.WaterDrop, contentDescription = null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateStats,
                    icon = { Icon(Icons.Default.BarChart, contentDescription = null) },
                    label = { Text("Stats") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Notifications, contentDescription = null) },
                    label = { Text("Alerts") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateProfile,
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Profile") }
                )
            }
        },
        containerColor = Color(0xFFF0F8FF)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Water progress card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFD6EEFF))
            ) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    WaterBottle(
                        progress = animProgress,
                        waveOffset = waveOffset,
                        modifier = Modifier.size(width = 70.dp, height = 130.dp)
                    )
                    Spacer(Modifier.width(20.dp))
                    Column {
                        Text(
                            "${(animProgress * 100).toInt()}%",
                            fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1565C0)
                        )
                        Text("of daily goal", fontSize = 12.sp, color = Color(0xFF90A4AE))
                        Spacer(Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { animProgress },
                            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(8.dp)),
                            color = Color(0xFF1976D2),
                            trackColor = Color(0xFFE3F2FD),
                            strokeCap = StrokeCap.Round
                        )
                        Spacer(Modifier.height(6.dp))
                        Text("${state.drankMl} / ${state.goalMl} ml", fontSize = 13.sp, color = Color(0xFF546E7A))
                    }
                }
            }

            // Stats row
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatTile("${state.glasses}", "glasses", Color(0xFF1976D2), Modifier.weight(1f))
                StatTile("${state.remainingMl}", "ml left", Color(0xFF43A047), Modifier.weight(1f))
                StatTile("${state.nextReminderMin}m", "next alert", Color(0xFFFB8C00), Modifier.weight(1f))
            }

            // Quick log
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFD6EEFF))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("QUICK LOG", fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF90A4AE), letterSpacing = 0.5.sp)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        QuickLogButton("150 ml", "small cup", Modifier.weight(1f)) { vm.addWater(150) }
                        QuickLogButton("250 ml", "glass",    Modifier.weight(1f)) { vm.addWater(250) }
                        QuickLogButton("500 ml", "bottle",   Modifier.weight(1f)) { vm.addWater(500) }
                    }
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = { vm.addWater(250) },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
                    ) {
                        Icon(Icons.Default.WaterDrop, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("I drank water — +250 ml", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                    }
                }
            }

            // Reminder strip
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFFFF8E1),
                border = BorderStroke(1.dp, Color(0xFFFFE082))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Notifications, contentDescription = null,
                        tint = Color(0xFFF57F17), modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Next reminder in ", fontSize = 12.sp, color = Color(0xFFF57F17))
                    Text("${state.nextReminderMin} min", fontSize = 12.sp,
                        fontWeight = FontWeight.Bold, color = Color(0xFFF57F17))
                }
            }
        }
    }
}

@Composable
fun StatTile(value: String, label: String, valueColor: Color, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFD6EEFF))
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = valueColor)
            Text(label, fontSize = 10.sp, color = Color(0xFF90A4AE))
        }
    }
}

@Composable
fun QuickLogButton(ml: String, type: String, modifier: Modifier, onClick: () -> Unit) {
    Surface(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFE3F2FD),
        border = BorderStroke(1.dp, Color(0xFF90CAF9))
    ) {
        Column(modifier = Modifier.padding(vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(ml, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
            Text(type, fontSize = 10.sp, color = Color(0xFF90A4AE))
        }
    }
}
