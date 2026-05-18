package com.raktavahini.app.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.raktavahini.app.R

object NotificationHelper {

    private const val CHANNEL_ID = "rakta_vahini_channel"
    private const val CHANNEL_NAME = "Rakta-Vahini Notifications"
    private const val CHANNEL_DESC = "Blood donation notifications"

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = CHANNEL_DESC
            }
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    fun sendThankYouNotification(context: Context) {
        createNotificationChannel(context)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_blood_drop)
            .setContentTitle("🩸 Thank You, Hero!")
            .setContentText("Your donation has been logged. You've potentially saved up to 3 lives today!")
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("Your donation has been logged successfully. You've potentially saved up to 3 lives today! You can donate again after 90 days. Thank you for being a lifesaver! ❤️"))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(1001, notification)
        } catch (e: SecurityException) {
            // Permission not granted
        }
    }

    fun sendEligibilityNotification(context: Context) {
        createNotificationChannel(context)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_blood_drop)
            .setContentTitle("✅ You're Eligible to Donate!")
            .setContentText("90 days have passed since your last donation. You can donate blood again!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(1002, notification)
        } catch (e: SecurityException) {
            // Permission not granted
        }
    }
}
