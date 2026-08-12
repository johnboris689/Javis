package com.baby.assistant.voice

import android.service.voice.VoiceInteractionService

class BabyVoiceInteractionService : VoiceInteractionService() {
    override fun onReady() {
        super.onReady()
        // The OS keeps the selected voice assistant available for assistant interactions.
        // A production wake-word provider can be attached here.
    }
}
