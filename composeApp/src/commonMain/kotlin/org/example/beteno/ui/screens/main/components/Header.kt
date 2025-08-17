package org.example.beteno.ui.screens.main.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import beteno.composeapp.generated.resources.Res
import beteno.composeapp.generated.resources.btn_add_note
import org.example.beteno.domain.FocusCategory
import org.example.beteno.ui.shared.AnimatedImageButton
import org.jetbrains.compose.resources.painterResource

@Composable
fun Header(
    modifier: Modifier = Modifier,
    selectedFocus: FocusCategory?,
    onAddNoteClick: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        selectedFocus?.let { focus ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    painter = painterResource(focus.icon),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(20.dp)
                )

                Text(
                    text = focus.displayName,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Text(
                text = focus.description,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White.copy(alpha = 0.8f)
            )

            AnimatedImageButton(
                painter = painterResource(Res.drawable.btn_add_note),
                onClick = onAddNoteClick,
                modifier = Modifier.fillMaxWidth().height(50.dp)
            )
        }
    }
}