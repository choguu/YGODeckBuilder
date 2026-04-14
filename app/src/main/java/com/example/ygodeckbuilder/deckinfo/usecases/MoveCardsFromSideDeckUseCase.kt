package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData

interface MoveCardsFromSideDeckUseCase {

    suspend operator fun invoke(
        deck: DeckData,
        cards: List<DeckCard>,
    ): Boolean
}
