package org.example.beteno.ui.screens.report

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ir.ehsannarmani.compose_charts.PieChart
import ir.ehsannarmani.compose_charts.models.Pie
import org.example.beteno.data.database.NotesViewModel
import org.example.beteno.domain.EmojiType
import org.example.beteno.ui.screens.report.components.LegendItem
import org.example.beteno.ui.shared.NoteCard
import org.koin.compose.koinInject

@Composable
fun ReportScreen(onEditClick: (Long) -> Unit) {
    val viewModel: NotesViewModel = koinInject()
    val weekNotes by viewModel.weekNotes.collectAsStateWithLifecycle()

    val emojiStats = remember(weekNotes) {
        weekNotes.groupingBy { it.emoji }.eachCount()
    }

    val pieData = remember(emojiStats) {
        if (emojiStats.isEmpty()) {
            listOf(
                Pie(
                    label = "No entries yet",
                    data = 1.0,
                    color = Color.Gray.copy(alpha = 0.3f)
                )
            )
        } else {
            emojiStats.entries.mapIndexed { _, (emoji, count) ->
                Pie(
                    label = emoji.name,
                    data = count.toDouble(),
                    color = getEmojiColor(emoji)
                )
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Weekly Report",
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Emotion Statistics",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                PieChart(
                    modifier = Modifier.size(250.dp),
                    data = pieData,
                    spaceDegree = 2f,
                    onPieClick = { pie ->
                        println("Clicked on: ${pie.label}")
                    },
                    selectedScale = 1.2f,
                    selectedPaddingDegree = 8f,
                    colorAnimEnterSpec = tween(300),
                    scaleAnimEnterSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    ),
                    spaceDegreeAnimEnterSpec = tween(300),
                    colorAnimExitSpec = tween(300),
                    scaleAnimExitSpec = tween(300),
                    spaceDegreeAnimExitSpec = tween(300),
                    style = Pie.Style.Fill
                )


                if (emojiStats.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(emojiStats.entries.toList()) { (emoji, count) ->
                            LegendItem(
                                emoji = emoji,
                                count = count,
                                color = getEmojiColor(emoji)
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Weekly Notes (${weekNotes.size})",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )
        }

        if (weekNotes.isEmpty()) {
            item {
                Text(
                    text = "No notes from the past week 😌\nStart sharing your emotions!",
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
            items(weekNotes) { note ->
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

private fun getEmojiColor(emoji: EmojiType): Color {
    return when (emoji) {
        EmojiType.SMILING -> Color(0xFFFFD700)
        EmojiType.SMIRKING -> Color(0xFF9370DB)
        EmojiType.KISS -> Color(0xFFFF69B4)
        EmojiType.FRUSTRATED -> Color(0xFFDC143C)
        EmojiType.CRYING_LOUDLY -> Color(0xFF4169E1)
        EmojiType.IN_LOVE -> Color(0xFFFF1493)
        EmojiType.COOL -> Color(0xFF00CED1)
        EmojiType.BLANK -> Color(0xFF708090)
        EmojiType.AMAZED -> Color(0xFFFF4500)
        EmojiType.SHOCKED -> Color(0xFFFFFF00)
        EmojiType.BIG_SMILE -> Color(0xFF32CD32)
        EmojiType.SAD -> Color(0xFF4682B4)
        EmojiType.DISAPPOINTED -> Color(0xFF8B4513)
        EmojiType.LAUGHING -> Color(0xFFFFB347)
        EmojiType.UNAMUSED -> Color(0xFF696969)
        EmojiType.ANGELIC -> Color(0xFFF0E68C)
        EmojiType.RELAXED -> Color(0xFF98FB98)
        EmojiType.SURPRISED -> Color(0xFFDDA0DD)
    }
}