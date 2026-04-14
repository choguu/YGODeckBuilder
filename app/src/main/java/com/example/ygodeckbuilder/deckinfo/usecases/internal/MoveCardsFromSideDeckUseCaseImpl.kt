package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.entities.DeckType
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.MoveCardsFromSideDeckUseCase
import com.example.ygodeckbuilder.helpers.minusOnce
import javax.inject.Inject

class MoveCardsFromSideDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : MoveCardsFromSideDeckUseCase {

    override suspend fun invoke(
        deck: DeckData,
        cards: List<DeckCard>,
    ): Boolean {
        val (incomingExtraDeck, incomingMainDeck) = cards.partition {
            it.cardData.frameType?.deckType == DeckType.EXTRA
        }

        val fitsMain  = deck.mainDeckCards.size + incomingMainDeck.size <= 60
        val fitsExtra = deck.extraDeckCards.size + incomingExtraDeck.size <= 15
        if (!fitsMain || !fitsExtra) return false

        val mainAfterAdd  = deck.mainDeckCards + incomingMainDeck
        val extraAfterAdd = deck.extraDeckCards + incomingExtraDeck
        val sideAfterRemoval = deck.sideDeckCards.minusOnce(cards)

        val updatedDeck = DeckData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCards = mainAfterAdd,
            extraDeckCards = extraAfterAdd,
            sideDeckCards = sideAfterRemoval,
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
        return true
    }
}
