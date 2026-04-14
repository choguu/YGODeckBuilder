package com.example.ygodeckbuilder.deckinfo.entities

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import kotlin.collections.forEach

data class DeckPrice(
    val cardmarketPrice: String,
    val tcgplayerPrice: String,
    val ebayPrice: String,
    val amazonPrice: String,
    val coolstuffincPrice: String
)

fun List<CardData>.toDeckPrice(): DeckPrice {
    var cardmarket = 0.0
    var tcgplayer = 0.0
    var ebay = 0.0
    var amazon = 0.0
    var coolstuffinc = 0.0

    forEach { card ->
        card.cardPrices?.forEach { price ->
            cardmarket += price.cardmarketPrice.toDoubleOrNull() ?: 0.0
            tcgplayer += price.tcgplayerPrice.toDoubleOrNull() ?: 0.0
            ebay += price.ebayPrice.toDoubleOrNull() ?: 0.0
            amazon += price.amazonPrice.toDoubleOrNull() ?: 0.0
            coolstuffinc += price.coolstuffincPrice.toDoubleOrNull() ?: 0.0
        }
    }

    return DeckPrice(
        cardmarketPrice = cardmarket.formatPrice(),
        tcgplayerPrice = tcgplayer.formatPrice(),
        ebayPrice = ebay.formatPrice(),
        amazonPrice = amazon.formatPrice(),
        coolstuffincPrice = coolstuffinc.formatPrice()
    )
}

private fun Double.formatPrice(): String = "%.2f".format(this)
