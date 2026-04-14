package com.example.ygodeckbuilder.cardinfo.database.entities

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation
import com.example.ygodeckbuilder.cardinfo.api.entities.CardDataEntity
import com.example.ygodeckbuilder.cardinfo.api.entities.toDbEntity
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardType
import com.example.ygodeckbuilder.cardinfo.entities.enums.toLinkArrow

data class CardWithDetailsDbEntity(
    @Embedded
    val card: CardDataDbEntity,
    @Relation(parentColumn = "id", entityColumn = "cardId")
    val sets: List<CardSetDbEntity>,
    @Relation(parentColumn = "id", entityColumn = "cardId")
    val images: List<CardImageDbEntity>,
    @Relation(parentColumn = "id", entityColumn = "cardId")
    val prices: List<CardPriceDbEntity>,
)

@Entity
data class CardDataDbEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val typeline: String?,
    val type: String?,
    val humanReadableCardType: String,
    val frameType: String?,
    val description: String,
    val race: String?,
    val attackPoints: Int?,
    val defensePoints: Int?,
    val starLevel: Int?,
    val linkLevel: Int?,
    val linkArrows: String?,
    val scale: Int?,
    val attribute: String?,
    val archetype: String?,
    val ygoprodeckUrl: String,
)

fun CardWithDetailsDbEntity.toDomain(): CardData {
    val cardType = card.type?.let { CardType.fromStringValue(it) }

    return CardData(
        id = card.id,
        name = card.name,
        typeline = card.typeline?.split(","),
        type = cardType,
        humanReadableCardType = card.humanReadableCardType,
        frameType = card.frameType?.let { CardFrameType.fromStringValue(it) },
        description = card.description,
        race = card.race?.let { CardRace.fromStringValue(it, cardType) },
        attackPoints = card.attackPoints,
        defensePoints = card.defensePoints,
        starLevel = card.starLevel,
        linkLevel = card.linkLevel,
        linkArrows = card.linkArrows?.split('$')?.mapNotNull { it.toLinkArrow() },
        scale = card.scale,
        attribute = card.attribute?.let { CardAttribute.fromStringValue(it) },
        archetype = card.archetype,
        ygoprodeckUrl = card.ygoprodeckUrl,
        cardSets = sets.map { it.toDomain() },
        cardImages = images.map { it.toDomain() },
        cardPrices = prices.map { it.toDomain() },
    )
}

fun CardData.toDbEntity(): CardWithDetailsDbEntity {
    val cardEntity = CardDataDbEntity(
        id = id,
        name = name,
        typeline = typeline?.joinToString(","),
        type = type?.value,
        humanReadableCardType = humanReadableCardType,
        frameType = frameType?.value,
        description = description,
        race = race?.value,
        attackPoints = attackPoints,
        defensePoints = defensePoints,
        starLevel = starLevel,
        linkLevel = linkLevel,
        linkArrows = linkArrows?.joinToString(separator = "$") { it.value },
        scale = scale,
        attribute = attribute?.value,
        archetype = archetype,
        ygoprodeckUrl = ygoprodeckUrl,
    )

    val sets = cardSets?.map { it.toDbEntity(id) } ?: emptyList()
    val images = cardImages?.map { it.toDbEntity(id) } ?: emptyList()
    val prices = cardPrices?.map { it.toDbEntity(id) } ?: emptyList()

    return CardWithDetailsDbEntity(
        card = cardEntity,
        sets = sets,
        images = images,
        prices = prices,
    )
}

fun CardDataEntity.toDbWithDetailsEntity(): CardWithDetailsDbEntity {
    val cardId = this.id

    return CardWithDetailsDbEntity(
        card = this.toDbEntity(),
        sets = this.cardSets?.map { it.toDbEntity(cardId) } ?: emptyList(),
        images = this.cardImages?.map { it.toDbEntity(cardId) } ?: emptyList(),
        prices = this.cardPrices?.map { it.toDbEntity(cardId) } ?: emptyList()
    )
}
