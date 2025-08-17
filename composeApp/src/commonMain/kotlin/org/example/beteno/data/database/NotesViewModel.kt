package org.example.beteno.data.database

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.beteno.domain.EmojiType
import org.example.beteno.domain.NoteModel

class NotesViewModel(private val database: Database) : ViewModel() {

    private val _notes = MutableStateFlow<List<NoteModel>>(emptyList())
    val notes: StateFlow<List<NoteModel>> = _notes.asStateFlow()

    private val _todayNotes = MutableStateFlow<List<NoteModel>>(emptyList())
    val todayNotes: StateFlow<List<NoteModel>> = _todayNotes.asStateFlow()

    private val _weekNotes = MutableStateFlow<List<NoteModel>>(emptyList())
    val weekNotes: StateFlow<List<NoteModel>> = _weekNotes.asStateFlow()

    private val _selectedNoteId = MutableStateFlow<Long?>(null)

    init {
        loadNotes()
        loadTodayNotes()
        loadWeekNotes()
    }

    private fun loadNotes() {
        viewModelScope.launch {
            database.getAllNotes().collect { notesList ->
                _notes.value = notesList
            }
        }
    }

    private fun loadTodayNotes() {
        viewModelScope.launch {
            database.getTodayNotes().collect { notesList ->
                _todayNotes.value = notesList
            }
        }
    }

    private fun loadWeekNotes() {
        viewModelScope.launch {
            database.getWeekNotes().collect { notesList ->
                _weekNotes.value = notesList
            }
        }
    }

    fun createNote(text: String, emoji: EmojiType) {
        viewModelScope.launch {
            database.insertNote(text, emoji)
        }
    }

    fun updateNote(id: Long, text: String, emoji: EmojiType) {
        viewModelScope.launch {
            database.updateNote(id, text, emoji)
        }
    }

    fun deleteNote(id: Long) {
        viewModelScope.launch {
            database.deleteNote(id)
        }
    }

    fun getNoteById(id: Long): NoteModel? {
        return database.getNoteById(id)
    }

    fun setSelectedNoteId(id: Long) {
        _selectedNoteId.value = id
    }

    fun getSelectedNoteId(): Long? = _selectedNoteId.value

    fun getWeekEmojiStats(): Map<EmojiType, Int> {
        return _weekNotes.value.groupingBy { it.emoji }.eachCount()
    }
}