package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckData

interface ImportDeckUseCase {

    suspend operator fun invoke(
        deckName: String,
        deckCode: String,
        isOpponentDeck: Boolean,
    ): DeckData?
}