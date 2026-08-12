package com.baby.assistant.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.unit.dp
import com.baby.assistant.ai.BabyViewModel
import com.baby.assistant.personality.Personality

@Composable
fun BabyApp() {
    val vm = remember { BabyViewModel() }
    val state by vm.state.collectAsState()

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF67E8F9),
            secondary = Color(0xFFA78BFA),
            background = Color(0xFF050712),
            surface = Color(0xFF0B1020)
        )
    ) {
        Box(
            Modifier.fillMaxSize().background(
                Brush.radialGradient(
                    listOf(Color(0xFF172554), Color(0xFF050712), Color.Black)
                )
            )
        ) {
            ParticleField()
            Column(
                Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("BABY", style = MaterialTheme.typography.headlineSmall)
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
                Spacer(Modifier.height(30.dp))
                HologramOrb(active = state.listening || state.thinking)
                Spacer(Modifier.height(30.dp))
                Text(state.label, color = Color.White.copy(alpha = .85f))
                Spacer(Modifier.height(20.dp))
                GlassCard {
                    Text(
                        state.lastResponse.ifBlank { "Say “Hey Baby” to begin." },
                        color = Color.White,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                Spacer(Modifier.weight(1f))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Personality.values().forEach { p ->
                        FilterChip(
                            selected = state.personality == p,
                            onClick = { vm.setPersonality(p) },
                            label = { Text(p.displayName) }
                        )
                    }
                }
                Spacer(Modifier.height(18.dp))
                FloatingActionButton(
                    onClick = { vm.toggleListening() },
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Default.Mic, contentDescription = "Speak to Baby")
                }
            }
        }
    }
}
