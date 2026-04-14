package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData

interface TurnCardFromRecommendedUseCase {

    suspend operator fun invoke(deck: DeckBasicData, cardIds: List<Long>)
}
