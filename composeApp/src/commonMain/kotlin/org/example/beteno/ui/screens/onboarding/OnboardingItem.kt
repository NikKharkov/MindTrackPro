package org.example.beteno.ui.screens.onboarding

import org.jetbrains.compose.resources.DrawableResource

data class OnboardingItem(
    val header: String,
    val info: String,
    val image: DrawableResource?
)
