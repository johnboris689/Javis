package com.baby.assistant.device

import android.content.Context
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager

class FlashlightController(context: Context) {
    private val manager = context.getSystemService(CameraManager::class.java)
    private var cameraId: String? = null

    init {
        cameraId = manager.cameraIdList.firstOrNull { id ->
            manager.getCameraCharacteristics(id)
                .get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
        }
    }

    fun setEnabled(enabled: Boolean): Boolean {
        val id = cameraId ?: return false
        manager.setTorchMode(id, enabled)
        return true
    }
}
