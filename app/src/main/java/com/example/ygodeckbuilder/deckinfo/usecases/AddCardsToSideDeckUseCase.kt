package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.deckinfo.entities.DeckData

interface AddCardsToSideDeckUseCase {

    suspend operator fun invoke(
        deck: DeckData,
        cards: List<CardData>,
    )
}
