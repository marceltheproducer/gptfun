package com.gptfun.vocablock

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

// Restores the notification and 4-hour schedule after the phone reboots.
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val notifManager = VocabNotificationManager(context)
            notifManager.createNotificationChannel()
            // Show current word immediately (don't advance — reboot isn't a new interval)
            val word = WordRepository.getCurrentWord(context)
            notifManager.showWord(word)
            // Re-register the 4-hour schedule
            VocabWorker.schedule(context)
        }
    }
}
