package com.hydrotrack.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Blue10  = Color(0xFFE3F2FD)
val Blue20  = Color(0xFFBBDEFB)
val Blue40  = Color(0xFF42A5F5)
val Blue60  = Color(0xFF1976D2)
val Blue80  = Color(0xFF1565C0)
val Blue90  = Color(0xFF0D47A1)
val BgLight = Color(0xFFF0F8FF)
val White   = Color(0xFFFFFFFF)

private val LightColorScheme = lightColorScheme(
    primary             = Blue60,
    onPrimary           = White,
    primaryContainer    = Blue10,
    onPrimaryContainer  = Blue90,
    background          = BgLight,
    onBackground        = Blue90,
    surface             = White,
    onSurface           = Blue90,
    surfaceVariant      = Color(0xFFE8F4FD),
    onSurfaceVariant    = Color(0xFF546E7A),
    outline             = Blue20,
)

private val DarkColorScheme = darkColorScheme(
    primary             = Blue40,
    onPrimary           = Blue90,
    background          = Color(0xFF0D1B2A),
    surface             = Color(0xFF1A2A3A),
    onBackground        = Blue10,
    onSurface           = Blue10,
)

@Composable
fun HydroTrackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        content = content
    )
}
