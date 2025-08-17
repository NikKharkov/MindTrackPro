package org.example.beteno.ui.screens.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.example.beteno.data.database.NotesViewModel
import org.example.beteno.ui.shared.NoteCard
import org.koin.compose.koinInject

@Composable
fun HistoryScreen(onEditClick: (Long) -> Unit) {
    val viewModel: NotesViewModel = koinInject()
    val allNotes by viewModel.notes.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "History",
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (allNotes.isEmpty()) {
            item {
                Text(
                    text = "No notes yet 😌\nStart writing your first note!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp)
                )
            }
        } else {
            items(allNotes) { note ->
                NoteCard(
                    note = note,
                    onEditClick = onEditClick,
                    onDeleteClick = { id ->
                        viewModel.deleteNote(id)
                    },
                    showDate = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}