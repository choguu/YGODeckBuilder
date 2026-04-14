package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.entities.DeckType
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.AddCardsToDeckUseCase
import com.example.ygodeckbuilder.repository.UserCardsRepository
import javax.inject.Inject

class AddCardsToDeckUseCaseImpl @Inject constructor(
    private val userCardsRepository: UserCardsRepository,
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : AddCardsToDeckUseCase {

    override suspend fun invoke(deck: DeckData, cards: List<CardData>) {
        val ownedCardCounts = userCardsRepository.getUserCardIds().groupingBy { it }.eachCount()

        val existingDeckCards = deck.mainDeckCards + deck.extraDeckCards + deck.sideDeckCards
        val deckCardCounts = existingDeckCards.groupingBy { it.cardData.id }.eachCount().toMutableMap()

        val (incomingExtraDeck, incomingMainDeck) = cards.partition {
            it.frameType?.deckType == DeckType.EXTRA
        }

        val availableMainSlots = (60 - deck.mainDeckCards.size).coerceAtLeast(0)
        val availableExtraSlots = (15 - deck.extraDeckCards.size).coerceAtLeast(0)

        fun createDeckCardList(
            incomingCards: List<CardData>,
            slots: Int,
        ): List<DeckCard> {
            return incomingCards.take(slots).map { card ->
                val cardId = card.id
                val ownedCount = ownedCardCounts.getOrDefault(cardId, 0)
                val currentDeckCount = deckCardCounts.getOrDefault(cardId, 0)

                val shouldBeRecommended = ownedCount <= currentDeckCount

                deckCardCounts[cardId] = currentDeckCount + 1

                DeckCard(
                    cardData = card,
                    isRecommended = shouldBeRecommended,
                )
            }
        }

        val newMainDeckCards = createDeckCardList(incomingMainDeck, availableMainSlots)
        val newExtraDeckCards = createDeckCardList(incomingExtraDeck, availableExtraSlots)

        val updatedDeck = DeckData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCards = deck.mainDeckCards + newMainDeckCards,
            extraDeckCards = deck.extraDeckCards + newExtraDeckCards,
            sideDeckCards = deck.sideDeckCards,
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
    }
}
