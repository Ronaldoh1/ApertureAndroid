package com.sunflow.reignited.aperture.core.notifications

object NotificationManager {
    fun scheduleDailyReminder(hour: Int, minute: Int) { /* TODO: WorkManager implementation */ }
    fun cancelAll() { }
    fun sendLocal(title: String, body: String) { /* TODO: NotificationCompat */ }
}
