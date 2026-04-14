package com.example.ygodeckbuilder.cardinfo.api.entities

import com.example.ygodeckbuilder.cardinfo.database.entities.CardPriceDbEntity
import com.example.ygodeckbuilder.cardinfo.entities.CardPrice
import com.google.gson.annotations.SerializedName

data class CardPriceEntity(
    @SerializedName("cardmarket_price") val cardmarketPrice: String,
    @SerializedName("tcgplayer_price") val tcgplayerPrice: String,
    @SerializedName("ebay_price") val ebayPrice: String,
    @SerializedName("amazon_price") val amazonPrice: String,
    @SerializedName("coolstuffinc_price") val coolstuffincPrice: String
)

fun CardPriceEntity.toDomainEntity() = CardPrice(
    cardmarketPrice = cardmarketPrice,
    tcgplayerPrice = tcgplayerPrice,
    ebayPrice = ebayPrice,
    amazonPrice = amazonPrice,
    coolstuffincPrice = coolstuffincPrice,
)

fun CardPriceEntity.toDbEntity(cardId: Long): CardPriceDbEntity {
    return CardPriceDbEntity(
        cardId = cardId,
        cardmarketPrice = this.cardmarketPrice,
        tcgplayerPrice = this.tcgplayerPrice,
        ebayPrice = this.ebayPrice,
        amazonPrice = this.amazonPrice,
        coolstuffincPrice = this.coolstuffincPrice
    )
}
