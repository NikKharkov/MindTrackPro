package org.example.beteno.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import beteno.composeapp.generated.resources.Res
import beteno.composeapp.generated.resources.btn_next
import beteno.composeapp.generated.resources.btn_skip
import beteno.composeapp.generated.resources.onboarding_btns_img
import org.example.beteno.ui.shared.AnimatedImageButton
import org.jetbrains.compose.resources.painterResource

@Composable
fun OnboardingScreen(onSkipClick: () -> Unit) {
    var currentPage by remember { mutableStateOf(0) }

    val onboardingInfo = listOf(
        OnboardingItem(
            header = "Start your day with intention",
            info = "Pick a daily focus:",
            image = Res.drawable.onboarding_btns_img
        ),
        OnboardingItem(
            header = "Track your awareness gently",
            info = "Add short notes when something shifts or feels hard.",
            image = null
        ),
        OnboardingItem(
            header = "See your weekly compass",
            info = "A simple overview of how your attention moved.",
            image = null
        )
    )

    val currentItem = onboardingInfo[currentPage]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = currentItem.header,
                fontSize = 40.sp,
                lineHeight = 39.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = currentItem.info,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            currentItem.image?.let { imageRes ->
                Spacer(modifier = Modifier.height(24.dp))
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(66.dp)
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(vertical = 32.dp)
        ) {
            repeat(onboardingInfo.size) { index ->
                Box(
                    modifier = Modifier
                        .size(width = if (index == currentPage) 134.dp else 24.dp, height = 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (index == currentPage) Color.White
                            else Color.Gray
                        )
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AnimatedImageButton(
                painter = painterResource(Res.drawable.btn_skip),
                onClick = onSkipClick,
                modifier = Modifier.size(width = 170.dp, height = 70.dp)
            )
            AnimatedImageButton(
                painter = painterResource(Res.drawable.btn_next),
                onClick = {
                    if (currentPage < onboardingInfo.size - 1) {
                        currentPage++
                    } else {
                        onSkipClick()
                    }
                },
                modifier = Modifier.size(width = 170.dp, height = 70.dp)
            )
        }
    }
}