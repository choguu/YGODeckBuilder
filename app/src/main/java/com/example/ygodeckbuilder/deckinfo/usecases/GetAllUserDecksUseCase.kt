package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckData

interface GetAllUserDecksUseCase {

    suspend operator fun invoke(): List<DeckData>
}
