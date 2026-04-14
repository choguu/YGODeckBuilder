package com.example.ygodeckbuilder.cardinfo.api.usecases.internal

import com.example.ygodeckbuilder.cardinfo.api.entities.toDomainEntity
import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardsUseCase
import com.example.ygodeckbuilder.cardinfo.api.usecases.IsRemoteDatabaseOutdatedUseCase
import com.example.ygodeckbuilder.cardinfo.database.entities.toDbWithDetailsEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.toDomain
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoDatabaseRepository
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoRemoteRepository
import javax.inject.Inject

class GetAndCacheAllExistingCardsUseCaseImpl @Inject constructor(
    private val isRemoteDatabaseOutdatedUseCase: IsRemoteDatabaseOutdatedUseCase,
    private val cardInfoDatabaseRepository: CardInfoDatabaseRepository,
    private val cardInfoRemoteRepository: CardInfoRemoteRepository,
) : GetAndCacheAllExistingCardsUseCase {

    override suspend fun invoke(): List<CardData> {
        if (isRemoteDatabaseOutdatedUseCase()) {
            val cards = cardInfoRemoteRepository.getAllCardsInfo()
            cardInfoDatabaseRepository.insertAllCards(
                cardsWithDetails = cards.map { it.toDbWithDetailsEntity() }
            )
            return cards.asSequence().map { it.toDomainEntity() }.toList()
        }
        return cardInfoDatabaseRepository.getAllCardDetails().map { it.toDomain() }
    }
}
