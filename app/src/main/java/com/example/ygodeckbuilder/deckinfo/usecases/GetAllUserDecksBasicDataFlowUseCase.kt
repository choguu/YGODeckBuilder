package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import kotlinx.coroutines.flow.Flow

interface GetAllUserDecksBasicDataFlowUseCase {

    suspend operator fun invoke(): Flow<List<DeckBasicData>>
}
