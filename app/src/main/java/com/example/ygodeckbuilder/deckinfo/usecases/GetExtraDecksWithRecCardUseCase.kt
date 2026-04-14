package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData

interface GetExtraDecksWithRecCardUseCase {

    suspend operator fun invoke(cardId: Long): List<DeckBasicData>
}
