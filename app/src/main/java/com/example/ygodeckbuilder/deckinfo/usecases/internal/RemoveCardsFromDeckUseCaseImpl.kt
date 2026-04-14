package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.entities.DeckType
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.RemoveCardsFromDeckUseCase
import com.example.ygodeckbuilder.helpers.minusOnce
import javax.inject.Inject

class RemoveCardsFromDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : RemoveCardsFromDeckUseCase {

    override suspend fun invoke(deck: DeckData, cards: List<DeckCard>) {
        val (extraDeckCardsToRemove, mainDeckCardsToRemove) = cards.partition {
            it.cardData.frameType?.deckType == DeckType.EXTRA
        }

        val updatedDeck = DeckData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCards = deck.mainDeckCards.minusOnce(mainDeckCardsToRemove),
            extraDeckCards = deck.extraDeckCards.minusOnce(extraDeckCardsToRemove),
            sideDeckCards = deck.sideDeckCards,
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
    }
}
