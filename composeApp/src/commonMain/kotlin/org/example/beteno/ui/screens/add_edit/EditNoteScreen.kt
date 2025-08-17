package org.example.beteno.ui.screens.add_edit

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import beteno.composeapp.generated.resources.Res
import beteno.composeapp.generated.resources.btn_save
import org.example.beteno.data.database.NotesViewModel
import org.example.beteno.domain.EmojiType
import org.example.beteno.ui.screens.add_edit.components.EmojiCard
import org.example.beteno.ui.shared.AnimatedImageButton
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject

@Composable
fun EditNoteScreen(
    noteId: Long,
    onSaveClick: (id: Long, text: String, emoji: EmojiType) -> Unit,
    onBackClick: () -> Unit = {},
    notesViewModel: NotesViewModel = koinInject()
) {
    var noteText by remember { mutableStateOf("") }
    var selectedEmoji by remember { mutableStateOf<EmojiType?>(null) }

    val allNotes by notesViewModel.notes.collectAsState()
    val todayNotes by notesViewModel.todayNotes.collectAsState()

    LaunchedEffect(noteId) {
        try {
            val note = allNotes.find { it.id == noteId }
                ?: todayNotes.find { it.id == noteId }
                ?: notesViewModel.getNoteById(noteId)

            note?.let {
                noteText = it.text
                selectedEmoji = it.emoji
            } ?: run {
                println("Note with id $noteId not found")
                onBackClick()
            }
        } catch (e: Exception) {
            println("Error loading note: ${e.message}")
            onBackClick()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Edit your note",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .border(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(16.dp)
                ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White.copy(alpha = 0.7f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.7f),
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedIndicatorColor = Color.Black,
                unfocusedIndicatorColor = Color.Black
            ),
            shape = RoundedCornerShape(16.dp),
            placeholder = {
                Text(
                    text = "Write your thoughts here...",
                    color = Color.Black.copy(alpha = 0.6f)
                )
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "How did it feel?",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(bottom = 32.dp)
        ) {
            items(EmojiType.getAllEmojis()) { emoji ->
                EmojiCard(
                    emoji = emoji,
                    isSelected = selectedEmoji == emoji,
                    onClick = { selectedEmoji = emoji }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        AnimatedImageButton(
            painter = painterResource(Res.drawable.btn_save),
            onClick = {
                if (noteText.isNotBlank() && selectedEmoji != null) {
                    onSaveClick(noteId, noteText.trim(), selectedEmoji!!)
                }
            },
            enabled = noteText.isNotBlank() && selectedEmoji != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
        )
    }
}
