package com.gptfun.vocablock

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

/**
 * Runs every 4 hours (battery-friendly, survives reboots via WorkManager).
 * Advances the word index, composes the new lockscreen wallpaper, and sets it.
 */
class VocabWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        if (!WallpaperComposer.isBaseImageSaved(applicationContext)) {
            // Base image not set up yet — skip until the user completes setup in the app
            return Result.success()
        }
        val word   = WordRepository.advanceAndGetWord(applicationContext)
        val bitmap = WallpaperComposer.compose(applicationContext, word)
        WallpaperComposer.setLockscreen(applicationContext, bitmap)
        return Result.success()
    }

    companion object {
        private const val WORK_NAME = "vocablock_wallpaper"

        fun applyNow(context: Context, word: VocabWord) {
            val bitmap = WallpaperComposer.compose(context, word)
            WallpaperComposer.setLockscreen(context, bitmap)
        }

        fun schedule(context: Context) {
            val request = PeriodicWorkRequestBuilder<VocabWorker>(4, TimeUnit.HOURS)
                .setBackoffCriteria(BackoffPolicy.LINEAR, 15, TimeUnit.MINUTES)
                .build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                // KEEP existing schedule so we don't reset the 4-hour timer on every app open
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }
    }
}
