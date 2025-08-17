package org.example.beteno.ui.screens.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.beteno.domain.FocusCategory
import org.example.beteno.data.database.NotesViewModel
import org.example.beteno.ui.screens.main.components.Header
import org.example.beteno.ui.shared.NoteCard
import org.koin.compose.koinInject

@Composable
fun MainMenuScreen(
    selectedFocus: FocusCategory? = null,
    onAddNoteClick: () -> Unit,
    onEditNoteClick: (Long) -> Unit,
    notesViewModel: NotesViewModel = koinInject()
) {
    val todayNotes by notesViewModel.todayNotes.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Header(
                selectedFocus = selectedFocus,
                onAddNoteClick = onAddNoteClick
            )

            Spacer(modifier = Modifier.height(32.dp))
        }

        items(todayNotes) { note ->
            NoteCard(
                note = note,
                showDate = false,
                onEditClick = {
                    onEditNoteClick(note.id)
                },
                onDeleteClick = {
                    notesViewModel.deleteNote(note.id)
                }
            )
        }

        if (todayNotes.isEmpty()) {
            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(top = 32.dp)
                ) {
                    Text(
                        text = "No notes for today yet",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Add your first note to track your attention",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.5f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}