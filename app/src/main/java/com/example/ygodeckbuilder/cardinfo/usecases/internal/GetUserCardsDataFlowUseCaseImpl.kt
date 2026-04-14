package com.example.ygodeckbuilder.cardinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetUserCardsDataFlowUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.repository.UserCardsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetUserCardsDataFlowUseCaseImpl @Inject constructor(
    private val userCardsRepository: UserCardsRepository,
    private val getCardDataUseCase: GetCardDataUseCase,
) : GetUserCardsDataFlowUseCase {

    override suspend fun invoke(): Flow<List<CardData>> {
        return userCardsRepository.getUserCardIdsFlow().distinctUntilChanged().map { userCardIds ->
            userCardIds.mapNotNull { id ->
                getCardDataUseCase(cardId = id)
            }
        }
    }
}
