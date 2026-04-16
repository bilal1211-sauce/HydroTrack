package com.hydrotrack.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var email    by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F8FF))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(52.dp))

        Surface(
            modifier = Modifier.size(80.dp),
            shape = RoundedCornerShape(24.dp),
            color = Color(0xFF1976D2)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Default.WaterDrop, contentDescription = null,
                    tint = Color.White, modifier = Modifier.size(40.dp))
            }
        }

        Spacer(Modifier.height(16.dp))
        Text("HydroTrack", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1))
        Text("Stay hydrated. Stay healthy.", fontSize = 14.sp, color = Color(0xFF42A5F5))
        Spacer(Modifier.height(36.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFD6EEFF))
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Welcome back", fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF1565C0))
                Text("Sign in to your account", fontSize = 12.sp, color = Color(0xFF90A4AE))
                Spacer(Modifier.height(20.dp))

                Text("Email", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color(0xFF546E7A))
                Spacer(Modifier.height(5.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("alex@gmail.com", color = Color(0xFFB0BEC5)) },
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = Color(0xFF1976D2),
                        unfocusedBorderColor = Color(0xFFB3D4F5),
                        unfocusedContainerColor = Color(0xFFF5FAFF)
                    ),
                    singleLine = true
                )

                Spacer(Modifier.height(14.dp))
                Text("Password", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color(0xFF546E7A))
                Spacer(Modifier.height(5.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Min. 8 characters", color = Color(0xFFB0BEC5)) },
                    visualTransformation = PasswordVisualTransformation(),
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor   = Color(0xFF1976D2),
                        unfocusedBorderColor = Color(0xFFB3D4F5),
                        unfocusedContainerColor = Color(0xFFF5FAFF)
                    ),
                    singleLine = true
                )

                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = onLoginSuccess,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
                ) {
                    Text("Sign in", fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                }

                Spacer(Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFE3F2FD))
                    Text("  or  ", fontSize = 12.sp, color = Color(0xFF90A4AE))
                    HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFE3F2FD))
                }
                Spacer(Modifier.height(14.dp))

                OutlinedButton(
                    onClick = onLoginSuccess,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, Color(0xFFD6EEFF)),
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White)
                ) {
                    Text("G", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4285F4))
                    Spacer(Modifier.width(10.dp))
                    Text("Continue with Google", fontSize = 14.sp,
                        fontWeight = FontWeight.Medium, color = Color(0xFF3C4043))
                }
            }
        }
    }
}
