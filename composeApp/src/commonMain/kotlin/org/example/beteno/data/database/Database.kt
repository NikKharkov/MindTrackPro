package org.example.beteno.data.database

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn
import org.example.beteno.domain.EmojiType
import org.example.beteno.domain.NoteModel

class Database(private val databaseDriverFactory: DatabaseDriverFactory) {

    private val database = BetenoDatabase(databaseDriverFactory.createDriver())
    private val queries = database.noteEntryQueries

    fun insertNote(text: String, emoji: EmojiType): Long {
        val timestamp = Clock.System.now().toEpochMilliseconds()
        return queries.transactionWithResult {
            queries.insertNote(text, emoji.id.toLong(), timestamp)
            queries.getLastInsertId().executeAsOne()
        }
    }

    fun getAllNotes(): Flow<List<NoteModel>> {
        return queries.getAllNotes()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { entries ->
                entries.mapNotNull { entry ->
                    entry.toNoteModel()
                }
            }
    }

    fun getTodayNotes(): Flow<List<NoteModel>> {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        val startOfDay = today.atStartOfDayIn(TimeZone.currentSystemDefault())
        val endOfDay = today.plus(1, DateTimeUnit.DAY).atStartOfDayIn(TimeZone.currentSystemDefault())

        return queries.getNotesInDateRange(
            startOfDay.toEpochMilliseconds(),
            endOfDay.toEpochMilliseconds()
        )
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { entries ->
                entries.mapNotNull { entry ->
                    entry.toNoteModel()
                }
            }
    }

    fun getWeekNotes(): Flow<List<NoteModel>> {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        val weekAgo = today.minus(7, DateTimeUnit.DAY)
        val startOfWeek = weekAgo.atStartOfDayIn(TimeZone.currentSystemDefault())
        val endOfDay = today.plus(1, DateTimeUnit.DAY).atStartOfDayIn(TimeZone.currentSystemDefault())

        return queries.getNotesInDateRange(
            startOfWeek.toEpochMilliseconds(),
            endOfDay.toEpochMilliseconds()
        )
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { entries ->
                entries.mapNotNull { entry ->
                    entry.toNoteModel()
                }
            }
    }

    fun getNoteById(id: Long): NoteModel? {
        return queries.getNoteById(id)
            .executeAsOneOrNull()
            ?.toNoteModel()
    }

    fun updateNote(id: Long, text: String, emoji: EmojiType) {
        val timestamp = Clock.System.now().toEpochMilliseconds()
        queries.updateNote(text, emoji.id.toLong(), timestamp, id)
    }

    fun deleteNote(id: Long) {
        queries.deleteNoteById(id)
    }

    private fun getNotesInDateRange(startDate: Instant, endDate: Instant): Flow<List<NoteModel>> {
        return queries.getNotesInDateRange(
            startDate.toEpochMilliseconds(),
            endDate.toEpochMilliseconds()
        )
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { entries ->
                entries.mapNotNull { entry ->
                    entry.toNoteModel()
                }
            }
    }

    private fun NoteEntry.toNoteModel(): NoteModel? {
        val emoji = EmojiType.fromId(this.emojiId.toInt()) ?: return null
        return NoteModel(
            id = this.id,
            text = this.text,
            emoji = emoji,
            createdAt = Instant.fromEpochMilliseconds(this.createdAt)
        )
    }
}