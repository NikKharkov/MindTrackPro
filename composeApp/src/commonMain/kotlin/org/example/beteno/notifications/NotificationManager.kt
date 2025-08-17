package org.example.beteno.notifications

import com.mmk.kmpnotifier.notification.NotifierManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atTime
import kotlinx.datetime.plus
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import org.example.beteno.settings.AppSettings

class NotificationManager {

    private val appSettings = AppSettings.instance
    private val scope = CoroutineScope(Dispatchers.Default)
    private val localNotifier = NotifierManager.getLocalNotifier()

    private val morningJobs = mutableListOf<Job>()
    private val eveningJobs = mutableListOf<Job>()

    init {
        scope.launch {
            rescheduleAllNotifications()
        }
    }

     fun scheduleMorningReminder() {
        scheduleRepeatingMorningNotification()
    }

    fun scheduleEveningReminder() {
        scheduleRepeatingEveningNotification()
    }

    private fun scheduleRepeatingMorningNotification() {
        cancelMorningReminder()

        val morningTime = parseTime(appSettings.morningReminderTime)
        val now = Clock.System.now()
        val today = now.toLocalDateTime(TimeZone.currentSystemDefault()).date

        for (day in 0..6) {
            val targetDate = today.plus(day, DateTimeUnit.DAY)
            val scheduledDateTime = targetDate.atTime(morningTime)
            val scheduledInstant = scheduledDateTime.toInstant(TimeZone.currentSystemDefault())

            if (scheduledInstant <= now) {
                continue
            }

            val notificationId = 1000 + day
            val delayMillis = (scheduledInstant - now).inWholeMilliseconds

            val job = scope.launch {
                delay(delayMillis)

                localNotifier.notify(
                    id = notificationId,
                    title = "Good morning! 🌅",
                    body = "Choose your focus for today?",
                    payloadData = mapOf(
                        "type" to "morning_reminder",
                        "day" to day.toString()
                    )
                )

                println("Morning reminder sent (ID: $notificationId)")
            }

            morningJobs.add(job)
            println("Morning reminder scheduled for: $scheduledDateTime (ID: $notificationId)")
        }

        scheduleNotificationRenewal(true)
    }

    private fun scheduleRepeatingEveningNotification() {
        cancelEveningReminder()

        val eveningTime = parseTime(appSettings.eveningReminderTime)
        val now = Clock.System.now()
        val today = now.toLocalDateTime(TimeZone.currentSystemDefault()).date

        for (day in 0..6) {
            val targetDate = today.plus(day, DateTimeUnit.DAY)
            val scheduledDateTime = targetDate.atTime(eveningTime)
            val scheduledInstant = scheduledDateTime.toInstant(TimeZone.currentSystemDefault())

            if (scheduledInstant <= now) {
                continue
            }

            val notificationId = 2000 + day
            val delayMillis = (scheduledInstant - now).inWholeMilliseconds

            val job = scope.launch {
                delay(delayMillis)

                localNotifier.notify(
                    id = notificationId,
                    title = "How was your day? 🌙",
                    body = "How did it go today?",
                    payloadData = mapOf(
                        "type" to "evening_reminder",
                        "day" to day.toString()
                    )
                )

                println("Evening reminder sent (ID: $notificationId)")
            }

            eveningJobs.add(job)
            println("Evening reminder scheduled for: $scheduledDateTime (ID: $notificationId)")
        }

        scheduleNotificationRenewal(false)
    }

    private fun scheduleNotificationRenewal(isMorning: Boolean) {
        scope.launch {
            delay(7 * 24 * 60 * 60 * 1000L)

            if (isMorning && appSettings.morningReminderEnabled) {
                scheduleRepeatingMorningNotification()
            } else if (!isMorning && appSettings.eveningReminderEnabled) {
                scheduleRepeatingEveningNotification()
            }
        }
    }

    fun cancelMorningReminder() {
        morningJobs.forEach { it.cancel() }
        morningJobs.clear()

        for (day in 0..6) {
            localNotifier.remove(1000 + day)
        }
        println("All morning reminders cancelled")
    }

    fun cancelEveningReminder() {
        eveningJobs.forEach { it.cancel() }
        eveningJobs.clear()

        for (day in 0..6) {
            localNotifier.remove(2000 + day)
        }
        println("All evening reminders cancelled")
    }

    private fun rescheduleAllNotifications() {
        if (appSettings.morningReminderEnabled) {
            scheduleRepeatingMorningNotification()
        }
        if (appSettings.eveningReminderEnabled) {
            scheduleRepeatingEveningNotification()
        }
    }

    private fun parseTime(timeString: String): LocalTime {
        val parts = timeString.split(":")
        return LocalTime(
            hour = parts[0].toInt(),
            minute = parts.getOrNull(1)?.toInt() ?: 0
        )
    }
}