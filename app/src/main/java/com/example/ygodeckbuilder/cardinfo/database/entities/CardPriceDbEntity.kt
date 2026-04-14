package com.example.ygodeckbuilder.cardinfo.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.ygodeckbuilder.cardinfo.entities.CardPrice

@Entity(foreignKeys = [ForeignKey(entity = CardDataDbEntity::class, parentColumns = ["id"], childColumns = ["cardId"])])
data class CardPriceDbEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(index = true) val cardId: Long,
    val cardmarketPrice: String,
    val tcgplayerPrice: String,
    val ebayPrice: String,
    val amazonPrice: String,
    val coolstuffincPrice: String
)

fun CardPriceDbEntity.toDomain() = CardPrice(
    cardmarketPrice = cardmarketPrice,
    tcgplayerPrice = tcgplayerPrice,
    ebayPrice = ebayPrice,
    amazonPrice = amazonPrice,
    coolstuffincPrice = coolstuffincPrice
)

fun CardPrice.toDbEntity(cardId: Long) = CardPriceDbEntity(
    cardId = cardId,
    cardmarketPrice = cardmarketPrice,
    tcgplayerPrice = tcgplayerPrice,
    ebayPrice = ebayPrice,
    amazonPrice = amazonPrice,
    coolstuffincPrice = coolstuffincPrice
)
