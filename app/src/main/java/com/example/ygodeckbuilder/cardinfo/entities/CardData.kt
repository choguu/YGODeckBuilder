package com.example.ygodeckbuilder.cardinfo.entities

import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardType
import com.example.ygodeckbuilder.cardinfo.entities.enums.LinkArrow

data class CardData(
    val id: Long,
    val name: String,
    val typeline: List<String>?,
    val type: CardType?,
    val humanReadableCardType: String,
    val frameType: CardFrameType?,
    val description: String,
    val race: CardRace?,
    val attackPoints: Int?,
    val defensePoints: Int?,
    val starLevel: Int?,
    val linkLevel: Int?,
    val linkArrows: List<LinkArrow>?,
    val scale: Int?,
    val attribute: CardAttribute?,
    val archetype: String?,
    val ygoprodeckUrl: String,
    val cardSets: List<CardSet>?,
    val cardImages: List<CardImage>?,
    val cardPrices: List<CardPrice>?,
)

data class ParsedDescriptions(
    val pendulumEffect: String?,
    val monsterEffect: String,
)

fun CardData.parseCardDescriptions(): ParsedDescriptions {
    val trimmed = description.trim()

    val rex = Regex(
        pattern = """(?s)\[\s*Pendulum\s+Effect\s*]\s*(.*?)\s*\[\s*Monster\s+Effect\s*]\s*(.*)"""
    )

    val m = rex.find(trimmed)
    return if (m != null) {
        val pendulumEffect = m.groupValues[1].trim()
        val monsterEffect  = m.groupValues[2].trim()

        ParsedDescriptions(pendulumEffect = pendulumEffect, monsterEffect = monsterEffect)
    } else {
        val monsterEffect = Regex("""(?s)^\s*\[\s*Monster\s+Effect\s*]\s*""")
            .replace(trimmed, "")
            .trim()

        ParsedDescriptions(pendulumEffect = null, monsterEffect = monsterEffect)
    }
}
