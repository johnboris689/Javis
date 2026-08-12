package com.baby.assistant.device

import android.content.Context
import android.content.Intent
import android.net.Uri

class CallController(private val context: Context) {
    fun dial(number: String) {
        context.startActivity(
            Intent(Intent.ACTION_DIAL, Uri.parse("tel:${Uri.encode(number)}"))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }
}
