package com.example.ygodeckbuilder.cardinfo.api.usecases.internal

import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardNamesUseCase
import com.example.ygodeckbuilder.cardinfo.api.usecases.IsRemoteDatabaseOutdatedUseCase
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoRemoteRepository
import javax.inject.Inject

class GetAndCacheAllExistingCardNamesUseCaseImpl @Inject constructor(
    private val isRemoteDatabaseOutdatedUseCase: IsRemoteDatabaseOutdatedUseCase,
    private val cardInfoRemoteRepository: CardInfoRemoteRepository,
) : GetAndCacheAllExistingCardNamesUseCase {

    override suspend fun invoke(): List<String> {
        if (isRemoteDatabaseOutdatedUseCase()) {
            val cardNames = cardInfoRemoteRepository.getAllCardsInfo().map {
                it.name
            }
            cardInfoRemoteRepository.storeAllCardNamesList(names = cardNames)
            return cardNames
        }
        return cardInfoRemoteRepository.getAllCardNamesList()
    }
}
