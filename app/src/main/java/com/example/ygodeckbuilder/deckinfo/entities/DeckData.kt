package com.example.ygodeckbuilder.deckinfo.entities

import android.net.Uri
import com.example.ygodeckbuilder.cardinfo.entities.CardData

data class DeckData(
    val id: Long,
    val name: String,
    val coverImage: Uri?,
    val mainDeckCards: List<DeckCard>,
    val extraDeckCards: List<DeckCard>,
    val sideDeckCards: List<DeckCard>,
    val isOpponentDeck: Boolean,
) {
    val ownedCards
        get() = (mainDeckCards + extraDeckCards + sideDeckCards).filter { !it.isRecommended }

    val deckPrice: DeckPrice
        get() = ownedCards.map { it.cardData }.toDeckPrice()
}

data class DeckBasicData(
    val id: Long,
    val name: String,
    val coverImage: Uri?,
    val mainDeckCardIds: List<Long>,
    val recommendedMainDeckCardIds: List<Long>,
    val extraDeckCardIds: List<Long>,
    val recommendedExtraDeckCardIds: List<Long>,
    val sideDeckCardIds: List<Long>,
    val isOpponentDeck: Boolean,
) {
    val mainDeckSize
        get() = mainDeckCardIds.size + recommendedMainDeckCardIds.size

    val extraDeckSize
        get() = extraDeckCardIds.size + recommendedExtraDeckCardIds.size

    val sideDeckSize
        get() = sideDeckCardIds.size

    val allCardIds: List<Long>
        get() = mainDeckCardIds + recommendedMainDeckCardIds +
                extraDeckCardIds + recommendedExtraDeckCardIds + sideDeckCardIds
}

data class DeckCard(
    val cardData: CardData,
    val isRecommended: Boolean,
)

fun CardData.toDeckCard(isRecommended: Boolean) =
    DeckCard(cardData = this, isRecommended = isRecommended)

fun List<CardData>.toDeckCards(areRecommended: Boolean) = this.map {
    it.toDeckCard(isRecommended = areRecommended)
}

fun DeckData.allCards(): List<DeckCard> {
    return mainDeckCards + extraDeckCards + sideDeckCards
}

enum class DeckType {
    MAIN,
    EXTRA,
    SIDE;
}
