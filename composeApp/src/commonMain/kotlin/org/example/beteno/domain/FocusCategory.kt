package org.example.beteno.domain

import beteno.composeapp.generated.resources.Res
import beteno.composeapp.generated.resources.ic_calm
import beteno.composeapp.generated.resources.ic_contact
import beteno.composeapp.generated.resources.ic_control
import beteno.composeapp.generated.resources.ic_movement
import org.jetbrains.compose.resources.DrawableResource

enum class FocusCategory(
    val displayName: String,
    val description: String,
    val icon: DrawableResource
) {
    CALM("Calm", "Allowing rest and presence.", Res.drawable.ic_calm),
    CONTACT("Contact", "Connection with people or space.", Res.drawable.ic_contact),
    MOVEMENT("Movement", "Energy, action, transition.", Res.drawable.ic_movement),
    CONTROL("Control", "Order, clarity, structure.", Res.drawable.ic_control)
}