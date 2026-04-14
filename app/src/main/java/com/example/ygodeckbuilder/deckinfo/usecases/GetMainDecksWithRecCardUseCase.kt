package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData

interface GetMainDecksWithRecCardUseCase {

    suspend operator fun invoke(cardId: Long): List<DeckBasicData>
}
