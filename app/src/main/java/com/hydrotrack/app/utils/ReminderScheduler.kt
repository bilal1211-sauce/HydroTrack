package com.hydrotrack.app.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.work.*
import java.util.concurrent.TimeUnit

object ReminderScheduler {
    fun schedule(context: Context) {
        val req = PeriodicWorkRequestBuilder<WaterReminderWorker>(2, TimeUnit.HOURS).build()
        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork("water_reminder", ExistingPeriodicWorkPolicy.KEEP, req)
    }
}

class WaterReminderWorker(private val ctx: Context, params: WorkerParameters) : Worker(ctx, params) {
    override fun doWork(): Result {
        val manager = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel("hydro_ch", "Water Reminders", NotificationManager.IMPORTANCE_DEFAULT)
        manager.createNotificationChannel(channel)

        val messages = listOf(
            "Time to hydrate! 💧 Your body needs water.",
            "Hey! Don't forget to drink water 🌊",
            "Stay hydrated and keep your streak going! 🔥",
            "Quick reminder — drink a glass of water now 💙"
        )

        val notif = NotificationCompat.Builder(ctx, "hydro_ch")
            .setContentTitle("HydroTrack 💧")
            .setContentText(messages.random())
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setAutoCancel(true)
            .build()

        manager.notify(1001, notif)
        return Result.success()
    }
}

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) ReminderScheduler.schedule(context)
    }
}
