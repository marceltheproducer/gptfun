package com.gptfun.vocablock

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

class VocabWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        val word = WordRepository.advanceAndGetWord(applicationContext)
        VocabNotificationManager(applicationContext).showWord(word)
        return Result.success()
    }

    companion object {
        const val WORK_NAME = "vocablock_periodic"

        fun schedule(context: Context) {
            val request = PeriodicWorkRequestBuilder<VocabWorker>(4, TimeUnit.HOURS)
                .setBackoffCriteria(BackoffPolicy.LINEAR, 15, TimeUnit.MINUTES)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                // KEEP = if a schedule already exists, don't reset it
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }

        fun scheduleAndRunNow(context: Context) {
            // Show the first word immediately (one-time), then kick off the recurring schedule
            val immediate = OneTimeWorkRequestBuilder<VocabWorker>().build()
            WorkManager.getInstance(context).enqueue(immediate)
            schedule(context)
        }
    }
}
