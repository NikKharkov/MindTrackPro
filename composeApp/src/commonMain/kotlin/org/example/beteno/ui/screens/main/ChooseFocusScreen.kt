package org.example.beteno.ui.screens.main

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import beteno.composeapp.generated.resources.btn_confirm
import org.example.beteno.domain.FocusCategory
import org.example.beteno.ui.screens.main.components.FocusCard
import org.example.beteno.ui.shared.AnimatedImageButton
import org.jetbrains.compose.resources.painterResource

@Composable
fun ChooseFocusScreen(
    onFocusSelected: (FocusCategory) -> Unit
) {
    var selectedFocus by remember { mutableStateOf<FocusCategory?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Where would you like to place your attention today?",
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        FocusCategory.entries.forEach { category ->
            FocusCard(
                categoryImage = category.icon,
                header = category.displayName,
                info = category.description,
                isSelected = selectedFocus == category,
                onClick = { selectedFocus = category }
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        AnimatedImageButton(
            painter = painterResource(Res.drawable.btn_confirm),
            onClick = {
                selectedFocus?.let { focus ->
                    onFocusSelected(focus)
                }
            },
            enabled = selectedFocus != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
        )
    }
}
