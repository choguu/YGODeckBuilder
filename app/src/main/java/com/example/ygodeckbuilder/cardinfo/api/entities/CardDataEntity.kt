package com.example.ygodeckbuilder.cardinfo.api.entities

import com.example.ygodeckbuilder.cardinfo.database.entities.CardDataDbEntity
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardType
import com.example.ygodeckbuilder.cardinfo.entities.enums.toLinkArrow
import com.google.gson.annotations.SerializedName

data class CardDataEntity(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String,
    @SerializedName("typeline") val typeline: List<String>?,
    @SerializedName("type") val type: String,
    @SerializedName("humanReadableCardType") val humanReadableCardType: String,
    @SerializedName("frameType") val frameType: String?,
    @SerializedName("desc") val description: String,
    @SerializedName("race") val race: String,
    @SerializedName("atk") val attackPoints: Int?,
    @SerializedName("def") val defensePoints: Int?,
    @SerializedName("level") val starLevel: Int?,
    @SerializedName("linkval") val linkLevel: Int?,
    @SerializedName("linkmarkers") val linkArrows: List<String>?,
    @SerializedName("scale") val scale: Int?,
    @SerializedName("attribute") val attribute: String?,
    @SerializedName("archetype") val archetype: String?,
    @SerializedName("ygoprodeck_url") val ygoprodeckUrl: String,
    @SerializedName("card_sets") val cardSets: List<CardSetEntity>?,
    @SerializedName("card_images") val cardImages: List<CardImageEntity>?,
    @SerializedName("card_prices") val cardPrices: List<CardPriceEntity>?
)

fun CardDataEntity.toDomainEntity(): CardData {
    val cardType = CardType.fromStringValue(type)

    return CardData(
        id = id,
        name = name,
        typeline = typeline,
        type = cardType,
        humanReadableCardType = humanReadableCardType,
        frameType = frameType?.let { CardFrameType.fromStringValue(it) },
        description = description,
        race = CardRace.fromStringValue(race, cardType),
        attackPoints = attackPoints,
        defensePoints = defensePoints,
        starLevel = starLevel,
        linkLevel = linkLevel,
        linkArrows = linkArrows?.mapNotNull { it.toLinkArrow() },
        scale = scale,
        attribute = attribute?.let { CardAttribute.fromStringValue(it) },
        archetype = archetype,
        ygoprodeckUrl = ygoprodeckUrl,
        cardSets = cardSets?.map { it.toDomainEntity() },
        cardImages = cardImages?.map { it.toDomainEntity() },
        cardPrices = cardPrices?.map { it.toDomainEntity() },
    )
}

fun CardDataEntity.toDbEntity(): CardDataDbEntity {
    return CardDataDbEntity(
        id = this.id,
        name = this.name,
        typeline = this.typeline?.joinToString(","),
        type = this.type,
        humanReadableCardType = this.humanReadableCardType,
        frameType = this.frameType,
        description = this.description,
        race = this.race,
        attackPoints = this.attackPoints,
        defensePoints = this.defensePoints,
        starLevel = this.starLevel,
        linkLevel = this.linkLevel,
        linkArrows = this.linkArrows?.joinToString(","),
        scale = this.scale,
        attribute = this.attribute,
        archetype = this.archetype,
        ygoprodeckUrl = this.ygoprodeckUrl
    )
}
