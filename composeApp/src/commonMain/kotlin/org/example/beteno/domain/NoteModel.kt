package org.example.beteno.domain

import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

data class NoteModel(
    val id: Long,
    val text: String,
    val emoji: EmojiType,
    val createdAt: Instant
) {
    fun getLocalDateTime(): LocalDateTime {
        return createdAt.toLocalDateTime(TimeZone.currentSystemDefault())
    }

    fun getFormattedDate(): String {
        val dateTime = getLocalDateTime()
        return "${dateTime.dayOfMonth}.${dateTime.monthNumber}.${dateTime.year}"
    }

    fun getFormattedTime(): String {
        val dateTime = getLocalDateTime()
        return "${dateTime.hour.toString().padStart(2, '0')}:${dateTime.minute.toString().padStart(2, '0')}"
    }

    fun getFormattedDateTime(): String {
        return "${getFormattedDate()} ${getFormattedTime()}"
    }
}
