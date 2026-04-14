package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.TurnCardFromRecommendedUseCase
import com.example.ygodeckbuilder.helpers.minusOnce
import javax.inject.Inject

class TurnCardFromRecommendedUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : TurnCardFromRecommendedUseCase {

    override suspend fun invoke(
        deck: DeckBasicData,
        cardIds: List<Long>,
    ) {
        if (cardIds.isEmpty()) return

        val oldMainDeckSize = deck.recommendedMainDeckCardIds.size
        val oldExtraDeckSize = deck.recommendedExtraDeckCardIds.size

        val mainDeckAfterRemoval = deck.recommendedMainDeckCardIds.minusOnce(cardIds)
        val extraDeckAfterRemoval = deck.recommendedExtraDeckCardIds.minusOnce(cardIds)

        val updatedDeck = DeckBasicData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCardIds =
                if (oldMainDeckSize > mainDeckAfterRemoval.size)
                    deck.mainDeckCardIds.plus(cardIds)
                else deck.mainDeckCardIds,
            recommendedMainDeckCardIds = mainDeckAfterRemoval,
            extraDeckCardIds =
                if (oldExtraDeckSize > extraDeckAfterRemoval.size)
                    deck.extraDeckCardIds.plus(cardIds)
                else deck.extraDeckCardIds,
            recommendedExtraDeckCardIds = extraDeckAfterRemoval,
            sideDeckCardIds = deck.sideDeckCardIds,
            isOpponentDeck = deck.isOpponentDeck,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())
    }
}