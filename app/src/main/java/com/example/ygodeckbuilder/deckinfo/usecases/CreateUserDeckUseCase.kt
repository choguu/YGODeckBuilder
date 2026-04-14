package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckData

interface CreateUserDeckUseCase {

    suspend operator fun invoke(deckName: String, isOpponentDeck: Boolean) : DeckData
}
