package com.baby.assistant.voice

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.baby.assistant.R

class BabyForegroundVoiceService : Service() {
    override fun onCreate() {
        super.onCreate()
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(
            NotificationChannel("baby_voice", "Baby Voice", NotificationManager.IMPORTANCE_LOW)
        )
        startForeground(
            1001,
            NotificationCompat.Builder(this, "baby_voice")
                .setContentTitle("Baby")
                .setContentText("Voice session active")
                .setSmallIcon(android.R.drawable.ic_btn_speak_now)
                .setOngoing(true)
                .build()
        )
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int) =
        START_NOT_STICKY
    override fun onBind(intent: Intent?): IBinder? = null
}
