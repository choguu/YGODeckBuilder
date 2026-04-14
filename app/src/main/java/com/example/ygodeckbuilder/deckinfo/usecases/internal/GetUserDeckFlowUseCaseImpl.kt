package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.deckinfo.database.entities.toDomainEntity
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckFlowUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.mapLatest
import javax.inject.Inject

class GetUserDeckFlowUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
    private val getCardDataUseCase: GetCardDataUseCase,
) : GetUserDeckFlowUseCase {

    @OptIn(ExperimentalCoroutinesApi::class)
    override suspend fun invoke(deckId: Long) =
        deckInfoDatabaseRepository.getDeckDataFlow(deckId = deckId).distinctUntilChanged()
            .mapLatest { dbEntity ->
                dbEntity?.toDomainEntity(cardConverter = getCardDataUseCase::invoke)
            }

}
