package com.nitshift.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Settings

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val prefs = context.getSharedPreferences("BrightnessPrefs", Context.MODE_PRIVATE)
            val serviceEnabled = prefs.getBoolean("service_enabled", false)
            val autoStartEnabled = prefs.getBoolean("auto_start_enabled", false)

            if (serviceEnabled && autoStartEnabled && Settings.System.canWrite(context)) {
                val serviceIntent = Intent(context, BrightnessService::class.java)
                context.startForegroundService(serviceIntent)
            }
        }
    }
}
