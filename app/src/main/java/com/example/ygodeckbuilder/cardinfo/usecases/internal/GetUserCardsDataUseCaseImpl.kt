package com.example.ygodeckbuilder.cardinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetUserCardsDataUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.repository.UserCardsRepository
import javax.inject.Inject

class GetUserCardsDataUseCaseImpl @Inject constructor(
    private val userCardsRepository: UserCardsRepository,
    private val getCardDataUseCase: GetCardDataUseCase,
) : GetUserCardsDataUseCase {

    override suspend fun invoke(): List<CardData> {
        return userCardsRepository.getUserCardIds().mapNotNull { id ->
            getCardDataUseCase(cardId = id)
        }
    }
}
