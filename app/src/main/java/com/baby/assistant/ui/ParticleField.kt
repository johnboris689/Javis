package com.baby.assistant.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import kotlin.random.Random

@Composable
fun ParticleField() {
    val points = remember {
        List(80) { Offset(Random.nextFloat(), Random.nextFloat()) }
    }
    Canvas(Modifier.fillMaxSize()) {
        points.forEachIndexed { i, p ->
            drawCircle(
                Color.White.copy(alpha = if (i % 4 == 0) .20f else .07f),
                radius = if (i % 5 == 0) 2.2f else 1.2f,
                center = Offset(p.x * size.width, p.y * size.height)
            )
        }
    }
}
