package com.example.ygodeckbuilder.cardinfo.usecases

import com.example.ygodeckbuilder.cardinfo.entities.CardData
import kotlinx.coroutines.flow.Flow

interface GetUserCardsDataFlowUseCase {

    suspend operator fun invoke(): Flow<List<CardData>>
}