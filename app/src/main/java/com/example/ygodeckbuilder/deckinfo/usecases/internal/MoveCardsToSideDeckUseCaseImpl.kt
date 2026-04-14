package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.entities.DeckType
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.MoveCardsToSideDeckUseCase
import com.example.ygodeckbuilder.helpers.minusOnce
import javax.inject.Inject

class MoveCardsToSideDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : MoveCardsToSideDeckUseCase {

    override suspend fun invoke(deck: DeckData, cards: List<DeckCard>): Boolean {
        val (extraDeckCardsToRemove, mainDeckCardsToRemove) = cards.partition {
            it.cardData.frameType?.deckType == DeckType.EXTRA
        }

        val newSize = deck.sideDeckCards.size + cards.size
        if (newSize > 15) return false

        val mainAfterRemoval = deck.mainDeckCards.minusOnce(mainDeckCardsToRemove)
        val extraAfterRemoval = deck.extraDeckCards.minusOnce(extraDeckCardsToRemove)

        val sideAfterAdd = deck.sideDeckCards + cards

        val updatedDeck = DeckData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCards = mainAfterRemoval,
            extraDeckCards = extraAfterRemoval,
            sideDeckCards = sideAfterAdd,
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
        return true
    }
}

