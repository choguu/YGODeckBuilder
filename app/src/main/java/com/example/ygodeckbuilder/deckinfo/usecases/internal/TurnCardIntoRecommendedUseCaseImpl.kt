package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.TurnCardIntoRecommendedUseCase
import com.example.ygodeckbuilder.helpers.minusOnce
import javax.inject.Inject

class TurnCardIntoRecommendedUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : TurnCardIntoRecommendedUseCase {

    override suspend fun invoke(
        deck: DeckBasicData,
        cardIds: List<Long>,
    ) {
        if (cardIds.isEmpty()) return

        val oldMainDeckSize = deck.mainDeckCardIds.size
        val oldExtraDeckSize = deck.extraDeckCardIds.size

        val mainDeckAfterRemoval = deck.mainDeckCardIds.minusOnce(cardIds)
        val extraDeckAfterRemoval = deck.extraDeckCardIds.minusOnce(cardIds)

        val updatedDeck = DeckBasicData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCardIds = mainDeckAfterRemoval,
            recommendedMainDeckCardIds =
                if (oldMainDeckSize > mainDeckAfterRemoval.size)
                    deck.recommendedMainDeckCardIds.plus(cardIds)
                else deck.recommendedMainDeckCardIds,
            extraDeckCardIds = extraDeckAfterRemoval,
            recommendedExtraDeckCardIds =
                if (oldExtraDeckSize > extraDeckAfterRemoval.size)
                    deck.recommendedExtraDeckCardIds.plus(cardIds)
                else deck.recommendedExtraDeckCardIds,
            sideDeckCardIds = deck.sideDeckCardIds,
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
    }

}