package com.baby.assistant.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.dp
import kotlin.math.sin

@Composable
fun HologramOrb(active: Boolean) {
    val t = rememberInfiniteTransition(label = "orb")
    val phase by t.animateFloat(
        0f, 1f,
        infiniteRepeatable(tween(2200, easing = LinearEasing), RepeatMode.Reverse),
        label = "phase"
    )
    Canvas(Modifier.size(280.dp)) {
        val c = Offset(size.width / 2, size.height / 2)
        val pulse = if (active) 1f + .10f * phase else 1f
        drawCircle(
            Brush.radialGradient(
                listOf(Color(0xFF67E8F9).copy(.65f), Color(0xFF7C3AED).copy(.20f), Color.Transparent)
            ),
            radius = 95.dp.toPx() * pulse,
            center = c
        )
        for (i in 1..5) {
            val r = (50 + i * 22).dp.toPx() + sin(phase * Math.PI * 2 + i).toFloat() * 5
            drawCircle(Color(0xFF67E8F9).copy(alpha = .10f + i * .015f), r, c, style = androidx.compose.ui.graphics.drawscope.Stroke(1.5.dp.toPx()))
        }
        drawCircle(Color.White.copy(.7f), 10.dp.toPx(), c)
    }
}
