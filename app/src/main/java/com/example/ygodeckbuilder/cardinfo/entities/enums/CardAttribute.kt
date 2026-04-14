package com.example.ygodeckbuilder.cardinfo.entities.enums

enum class CardAttribute(val value: String) {
    DARK("dark"),
    EARTH("earth"),
    FIRE("fire"),
    LIGHT("light"),
    WATER("water"),
    WIND("wind"),
    DIVINE("divine");

    companion object {
        fun fromStringValue(value: String) = CardAttribute.entries.find {
            it.value.lowercase() == value.lowercase()
        }
    }
}
