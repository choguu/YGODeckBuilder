package com.example.ygodeckbuilder.ui.duel

import androidx.compose.ui.graphics.Color
import com.example.ygodeckbuilder.R

enum class DuelAssistantTheme(
    val textName: String,
    val color: Color,
    val buttonRes: Int,
    val artworkRes: Int,
    val backgroundRes: Int,
    val fullCardRes: Int,
) {
    OBELISK(
        "obelisk",
        Color(0xFF6B799F),
        R.drawable.duel_assistant_obelisk_button,
        R.drawable.obelisk_the_tormentor,
        R.drawable.obelisk_the_tormentor_card_back,
        R.drawable.obelisk_the_tormentor_full_card,
    ),
    RA(
        "ra",
        Color(0xFF9F9C6B),
        R.drawable.duel_assistant_ra_button,
        R.drawable.the_winged_dragon_of_ra,
        R.drawable.the_winged_dragon_of_ra_card_back,
        R.drawable.the_winged_dragon_of_ra_full_card,
    ),
    SLIFER(
        "slifer",
        Color(0xFF9F6D6B),
        R.drawable.duel_assistant_slifer_button,
        R.drawable.slifer_the_sky_dragon,
        R.drawable.slifer_the_sky_dragon_card_back,
        R.drawable.slifer_the_sky_dragon_full_card,
    );
}

fun String.toDuelAssistantTheme(): DuelAssistantTheme? = when (this) {
    "obelisk" -> DuelAssistantTheme.OBELISK
    "slifer" -> DuelAssistantTheme.SLIFER
    "ra" -> DuelAssistantTheme.RA
    else -> null
}