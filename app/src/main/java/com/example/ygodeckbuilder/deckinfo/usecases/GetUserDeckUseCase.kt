package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckData

interface GetUserDeckUseCase {

    suspend operator fun invoke(deckId: Long): DeckData?
}
