package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.RemoveCardsFromSideDeckUseCase
import com.example.ygodeckbuilder.helpers.minusOnce
import javax.inject.Inject

class RemoveCardsFromSideDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : RemoveCardsFromSideDeckUseCase {

    override suspend fun invoke(deck: DeckData, cards: List<DeckCard>) {
        val updatedDeck = DeckData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCards = deck.mainDeckCards,
            extraDeckCards = deck.extraDeckCards,
            sideDeckCards = deck.sideDeckCards.minusOnce(cards),
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
    }
}
