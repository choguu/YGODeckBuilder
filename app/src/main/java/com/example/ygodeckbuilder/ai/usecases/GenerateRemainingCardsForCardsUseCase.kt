package com.example.ygodeckbuilder.ai.usecases

import com.example.ygodeckbuilder.ai.usecases.internal.SuggestionEvent
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import kotlinx.coroutines.flow.Flow

interface GenerateRemainingCardsForCardsUseCase {

    suspend operator fun invoke(deck: DeckData): Flow<SuggestionEvent>
}
