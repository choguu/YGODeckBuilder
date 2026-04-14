package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData

interface GetExtraDecksWithCardUseCase {

    suspend operator fun invoke(cardId: Long): List<DeckBasicData>
}
