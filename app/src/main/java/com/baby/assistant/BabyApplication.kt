package com.baby.assistant

import android.app.Application
import com.baby.assistant.memory.BabyDatabase

class BabyApplication : Application() {
    val database by lazy { BabyDatabase.get(this) }
}
