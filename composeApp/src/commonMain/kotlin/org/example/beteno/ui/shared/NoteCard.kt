package org.example.beteno.ui.shared

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import beteno.composeapp.generated.resources.Res
import beteno.composeapp.generated.resources.btn_delete
import beteno.composeapp.generated.resources.btn_edit
import org.example.beteno.domain.NoteModel
import org.jetbrains.compose.resources.painterResource

@Composable
fun NoteCard(
    note: NoteModel,
    onEditClick: (Long) -> Unit,
    onDeleteClick: (Long) -> Unit,
    showDate: Boolean = false,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(121.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 12.dp)
                .background(
                    color = Color.White.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (showDate) note.getFormattedDateTime() else note.getFormattedTime(),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    modifier = Modifier.align(Alignment.Start)
                )

                Text(
                    text = note.text,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    AnimatedImageButton(
                        painter = painterResource(Res.drawable.btn_edit),
                        onClick = {
                            onEditClick(note.id)
                        },
                        modifier = Modifier.size(width = 134.dp, height = 30.dp)
                    )

                    AnimatedImageButton(
                        painter = painterResource(Res.drawable.btn_delete),
                        onClick = {
                            onDeleteClick(note.id)
                        },
                        modifier = Modifier.size(width = 134.dp, height = 30.dp)
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .size(55.dp)
                .align(Alignment.TopEnd)
                .offset(x = (-16).dp, y = 0.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(note.emoji.imageRes),
                contentDescription = note.emoji.name,
                modifier = Modifier.size(55.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}