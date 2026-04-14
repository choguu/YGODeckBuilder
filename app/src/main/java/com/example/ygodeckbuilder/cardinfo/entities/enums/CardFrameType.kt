package com.example.ygodeckbuilder.cardinfo.entities.enums

import com.example.ygodeckbuilder.deckinfo.entities.DeckType

enum class CardFrameType(val value: String, val deckType: DeckType) {
    NORMAL("normal", DeckType.MAIN),
    EFFECT("effect", DeckType.MAIN),
    RITUAL("ritual", DeckType.MAIN),
    FUSION("fusion", DeckType.EXTRA),
    SYNCHRO("synchro", DeckType.EXTRA),
    XYZ("xyz", DeckType.EXTRA),
    LINK("link", DeckType.EXTRA),
    NORMAL_PENDULUM("normal_pendulum", DeckType.MAIN),
    EFFECT_PENDULUM("effect_pendulum", DeckType.MAIN),
    RITUAL_PENDULUM("ritual_pendulum", DeckType.MAIN),
    FUSION_PENDULUM("fusion_pendulum", DeckType.EXTRA),
    SYNCHRO_PENDULUM("synchro_pendulum", DeckType.EXTRA),
    XYZ_PENDULUM("xyz_pendulum", DeckType.EXTRA),
    SPELL("spell", DeckType.MAIN),
    TRAP("trap", DeckType.MAIN),
    TOKEN("token", DeckType.SIDE),
    SKILL("skill", DeckType.SIDE);

    companion object {
        fun fromStringValue(value: String) = CardFrameType.entries.find {
            it.value.lowercase() == value.lowercase()
        }
    }
}

fun CardFrameType.isPendulum() = when (this) {
    CardFrameType.NORMAL,
    CardFrameType.EFFECT,
    CardFrameType.RITUAL,
    CardFrameType.FUSION,
    CardFrameType.SYNCHRO,
    CardFrameType.XYZ,
    CardFrameType.LINK,
    CardFrameType.SPELL,
    CardFrameType.TRAP,
    CardFrameType.TOKEN,
    CardFrameType.SKILL -> false

    CardFrameType.NORMAL_PENDULUM,
    CardFrameType.EFFECT_PENDULUM,
    CardFrameType.RITUAL_PENDULUM,
    CardFrameType.FUSION_PENDULUM,
    CardFrameType.SYNCHRO_PENDULUM,
    CardFrameType.XYZ_PENDULUM -> true
}

