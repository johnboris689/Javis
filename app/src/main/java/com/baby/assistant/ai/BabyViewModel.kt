package com.baby.assistant.ai

import androidx.lifecycle.ViewModel
import com.baby.assistant.personality.Personality
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class BabyUiState(
    val listening: Boolean = false,
    val thinking: Boolean = false,
    val label: String = "Ready",
    val lastResponse: String = "",
    val personality: Personality = Personality.FRIENDLY
)

class BabyViewModel : ViewModel() {
    private val _state = MutableStateFlow(BabyUiState())
    val state = _state.asStateFlow()

    fun toggleListening() {
        val next = !_state.value.listening
        _state.value = _state.value.copy(
            listening = next,
            label = if (next) "Listening…" else "Ready",
            lastResponse = if (next) "I'm listening." else _state.value.lastResponse
        )
    }

    fun setPersonality(personality: Personality) {
        _state.value = _state.value.copy(personality = personality)
    }
}
