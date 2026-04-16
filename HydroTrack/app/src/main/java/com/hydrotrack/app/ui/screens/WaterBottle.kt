package com.hydrotrack.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import kotlin.math.*

@Composable
fun WaterBottle(progress: Float, waveOffset: Float, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val bottle = Path().apply {
            moveTo(w * .35f, h * .12f)
            lineTo(w * .35f, h * .08f)
            quadraticBezierTo(w * .35f, h * .02f, w * .42f, h * .02f)
            lineTo(w * .58f, h * .02f)
            quadraticBezierTo(w * .65f, h * .02f, w * .65f, h * .08f)
            lineTo(w * .65f, h * .12f)
            quadraticBezierTo(w * .82f, h * .20f, w * .84f, h * .32f)
            lineTo(w * .86f, h * .92f)
            quadraticBezierTo(w * .86f, h * .98f, w * .78f, h * .98f)
            lineTo(w * .22f, h * .98f)
            quadraticBezierTo(w * .14f, h * .98f, w * .14f, h * .92f)
            lineTo(w * .16f, h * .32f)
            quadraticBezierTo(w * .18f, h * .20f, w * .35f, h * .12f)
            close()
        }

        drawPath(bottle, color = Color(0xFFE3F2FD))

        clipPath(bottle) {
            val top = h * (1f - progress * .86f)
            val amp = h * .025f
            val rad = waveOffset * (PI / 180f).toFloat()

            drawRect(Color(0xFF42A5F5), topLeft = androidx.compose.ui.geometry.Offset(0f, top + amp),
                size = androidx.compose.ui.geometry.Size(w, h - top))

            val wave = Path().apply {
                moveTo(0f, top)
                var x = 0f
                while (x <= w) {
                    lineTo(x, top + sin(rad + x * .05f) * amp)
                    x += 4f
                }
                lineTo(w, h); lineTo(0f, h); close()
            }
            drawPath(wave, color = Color(0xFF64B5F6))

            listOf(
                Triple(w * .35f, h * .75f, h * .012f),
                Triple(w * .60f, h * .82f, h * .009f),
                Triple(w * .48f, h * .88f, h * .007f)
            ).forEach { (bx, by, br) ->
                if (by > top + amp)
                    drawCircle(Color(0x55FFFFFF), br, androidx.compose.ui.geometry.Offset(bx, by))
            }

            drawOval(Color(0x22FFFFFF),
                topLeft = androidx.compose.ui.geometry.Offset(w * .22f, h * .35f),
                size = androidx.compose.ui.geometry.Size(w * .12f, h * .18f))
        }

        drawPath(bottle, color = Color(0xFF90CAF9), style = Stroke(width = 2.5f))

        drawContext.canvas.nativeCanvas.apply {
            val p = android.graphics.Paint().apply {
                color = android.graphics.Color.WHITE
                textSize = h * .10f
                textAlign = android.graphics.Paint.Align.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            drawText("${(progress * 100).toInt()}%", w * .5f, h * .78f, p)
        }
    }
}
