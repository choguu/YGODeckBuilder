package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import kotlinx.coroutines.flow.Flow

interface GetAllUserDecksFlowUseCase {

    suspend operator fun invoke(): Flow<List<DeckData>>
}
