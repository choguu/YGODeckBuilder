package com.example.ygodeckbuilder.deckinfo.database.entities

import android.net.Uri
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.entities.toDeckCards

@Entity(tableName = "deck_data")
data class DeckDataDbEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val coverImage: Uri?,
    val mainDeckCardIds: List<Long>,
    val recommendedMainDeckCardIds: List<Long>,
    val extraDeckCardIds: List<Long>,
    val recommendedExtraDeckCardIds: List<Long>,
    val sideDeckCardIds: List<Long>,
    val isOpponentDeck: Boolean,
)

fun DeckData.toDbEntity() = DeckDataDbEntity(
    id = id,
    name = name,
    coverImage = coverImage,
    mainDeckCardIds = mainDeckCards.filter { !it.isRecommended }.map { it.cardData.id },
    recommendedMainDeckCardIds = mainDeckCards.filter { it.isRecommended }.map { it.cardData.id },
    extraDeckCardIds = extraDeckCards.filter { !it.isRecommended }.map { it.cardData.id },
    recommendedExtraDeckCardIds = extraDeckCards.filter { it.isRecommended }.map { it.cardData.id },
    sideDeckCardIds = sideDeckCards.map { it.cardData.id },
    isOpponentDeck = isOpponentDeck,
)

suspend fun DeckDataDbEntity.toDomainEntity(
    cardConverter: suspend (Long) -> CardData?,
) = DeckData(
    id = id,
    name = name,
    coverImage = coverImage,
    mainDeckCards = mainDeckCardIds.mapNotNull {
        cardConverter(it)
    }.toDeckCards(false) + recommendedMainDeckCardIds.mapNotNull {
        cardConverter(it)
    }.toDeckCards(true),
    extraDeckCards = extraDeckCardIds.mapNotNull {
        cardConverter(it)
    }.toDeckCards(false) + recommendedExtraDeckCardIds.mapNotNull {
        cardConverter(it)
    }.toDeckCards(true),
    sideDeckCards = sideDeckCardIds.mapNotNull {
        cardConverter(it)
    }.toDeckCards(false),
    isOpponentDeck = isOpponentDeck,
)

fun DeckBasicData.toDbEntity() = DeckDataDbEntity(
    id = id,
    name = name,
    coverImage = coverImage,
    mainDeckCardIds = mainDeckCardIds,
    recommendedMainDeckCardIds = recommendedMainDeckCardIds,
    extraDeckCardIds = extraDeckCardIds,
    recommendedExtraDeckCardIds = recommendedExtraDeckCardIds,
    sideDeckCardIds = sideDeckCardIds,
    isOpponentDeck = isOpponentDeck,
)

fun DeckDataDbEntity.toBasicDataEntity() = DeckBasicData(
    id = id,
    name = name,
    coverImage = coverImage,
    mainDeckCardIds = mainDeckCardIds,
    recommendedMainDeckCardIds = recommendedMainDeckCardIds,
    extraDeckCardIds = extraDeckCardIds,
    recommendedExtraDeckCardIds = recommendedExtraDeckCardIds,
    sideDeckCardIds = sideDeckCardIds,
    isOpponentDeck = isOpponentDeck,
)

fun DeckData.toBasicDataEntity(): DeckBasicData {
    val (recMainDeckCards, realMainDeckCards) = mainDeckCards.partition { it.isRecommended }
    val (recExtraDeckCards, realExtraDeckCards) = extraDeckCards.partition { it.isRecommended }

    return DeckBasicData(
        id = id,
        name = name,
        coverImage = coverImage,
        mainDeckCardIds = realMainDeckCards.map { it.cardData.id },
        recommendedMainDeckCardIds = recMainDeckCards.map { it.cardData.id },
        extraDeckCardIds = realExtraDeckCards.map { it.cardData.id },
        recommendedExtraDeckCardIds = recExtraDeckCards.map { it.cardData.id },
        sideDeckCardIds = sideDeckCards.map { it.cardData.id },
        isOpponentDeck = isOpponentDeck,
    )
}
