package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.AddCardsToSideDeckUseCase
import javax.inject.Inject

class AddCardsToSideDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : AddCardsToSideDeckUseCase {

    override suspend fun invoke(deck: DeckData, cards: List<CardData>) {
        val availableSlots = (15 - deck.sideDeckCards.size).coerceAtLeast(0)

        val newSideDeckCards = cards.take(availableSlots).map { card ->
            DeckCard(
                cardData = card,
                isRecommended = false,
            )
        }

        val updatedDeck = DeckData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCards = deck.mainDeckCards,
            extraDeckCards = deck.extraDeckCards,
            sideDeckCards = deck.sideDeckCards + newSideDeckCards,
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
    }
}
