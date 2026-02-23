package com.gptfun.vocablock

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.RelativeSizeSpan
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class VocabNotificationManager(private val context: Context) {

    companion object {
        const val CHANNEL_ID = "vocablock_word"
        const val NOTIFICATION_ID = 7432
    }

    fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Word of the Moment",
            // DEFAULT importance = shows on lockscreen, no heads-up pop, silent
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "A new vocabulary word every 4 hours"
            setSound(null, null)          // silent — no buzz or chime
            enableVibration(false)
            // VISIBILITY_PUBLIC = full content visible on lockscreen without unlocking
            lockscreenVisibility = NotificationCompat.VISIBILITY_PUBLIC
            setShowBadge(false)
        }

        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    fun showWord(word: VocabWord) {
        val openAppIntent = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Style the word title: larger + teal color
        val titleText = "✦  ${word.word}"
        val titleSpan = SpannableString(titleText)
        titleSpan.setSpan(
            ForegroundColorSpan(Color.parseColor("#00D4C8")),
            0, titleText.length, 0
        )
        titleSpan.setSpan(RelativeSizeSpan(1.15f), 0, titleText.length, 0)

        val subtitleText = "${word.pronunciation}  ·  ${word.partOfSpeech}"
        val bodyText = buildString {
            append(subtitleText)
            append("\n\n")
            append(word.definition)
            if (word.example != null) {
                append("\n\n")
                append("\"${word.example}\"")
            }
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_star)
            .setContentTitle(titleSpan)
            .setContentText(subtitleText)
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .setBigContentTitle(titleSpan)
                    .bigText(bodyText)
            )
            // PUBLIC = full text shown on lockscreen, no "unlock to see" truncation
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            // Ongoing = stays in notification shade; replaced every 4 hours
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setSound(null)
            .setContentIntent(openAppIntent)
            .setAutoCancel(false)
            .build()

        NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
    }
}
