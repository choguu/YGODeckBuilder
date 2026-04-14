package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import kotlinx.coroutines.flow.Flow

interface GetUserDeckFlowUseCase {

    suspend operator fun invoke(deckId: Long): Flow<DeckData?>
}