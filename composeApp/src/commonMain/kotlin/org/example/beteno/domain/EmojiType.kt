package org.example.beteno.domain

import beteno.composeapp.generated.resources.Res
import beteno.composeapp.generated.resources.emoji_amazed
import beteno.composeapp.generated.resources.emoji_angelic
import beteno.composeapp.generated.resources.emoji_big_smile
import beteno.composeapp.generated.resources.emoji_blank
import beteno.composeapp.generated.resources.emoji_cool
import beteno.composeapp.generated.resources.emoji_crying_loudly
import beteno.composeapp.generated.resources.emoji_disappointed
import beteno.composeapp.generated.resources.emoji_frustrated
import beteno.composeapp.generated.resources.emoji_in_love
import beteno.composeapp.generated.resources.emoji_kiss
import beteno.composeapp.generated.resources.emoji_laughing
import beteno.composeapp.generated.resources.emoji_relaxed
import beteno.composeapp.generated.resources.emoji_sad
import beteno.composeapp.generated.resources.emoji_shocked
import beteno.composeapp.generated.resources.emoji_smiling
import beteno.composeapp.generated.resources.emoji_smirking
import beteno.composeapp.generated.resources.emoji_surprised
import beteno.composeapp.generated.resources.emoji_unamused
import org.jetbrains.compose.resources.DrawableResource

enum class EmojiType(val id: Int, val imageRes: DrawableResource) {
    SMILING(1, Res.drawable.emoji_smiling),
    SMIRKING(2, Res.drawable.emoji_smirking),
    KISS(3, Res.drawable.emoji_kiss),
    FRUSTRATED(4, Res.drawable.emoji_frustrated),

    CRYING_LOUDLY(5, Res.drawable.emoji_crying_loudly),
    IN_LOVE(6, Res.drawable.emoji_in_love),
    COOL(7, Res.drawable.emoji_cool),
    BLANK(8, Res.drawable.emoji_blank),

    AMAZED(9, Res.drawable.emoji_amazed),
    SHOCKED(10, Res.drawable.emoji_shocked),
    BIG_SMILE(11, Res.drawable.emoji_big_smile),
    SAD(12, Res.drawable.emoji_sad),

    DISAPPOINTED(13, Res.drawable.emoji_disappointed),
    LAUGHING(14, Res.drawable.emoji_laughing),
    UNAMUSED(15, Res.drawable.emoji_unamused),
    ANGELIC(16, Res.drawable.emoji_angelic),

    RELAXED(17, Res.drawable.emoji_relaxed),
    SURPRISED(18, Res.drawable.emoji_surprised);

    companion object {
        fun fromId(id: Int): EmojiType? = entries.find { it.id == id }
        fun getAllEmojis(): List<EmojiType> = entries
    }
}
