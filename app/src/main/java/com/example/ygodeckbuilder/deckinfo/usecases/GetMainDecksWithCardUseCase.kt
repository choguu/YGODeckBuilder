package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData

interface GetMainDecksWithCardUseCase {

    suspend operator fun invoke(cardId: Long): List<DeckBasicData>
}
