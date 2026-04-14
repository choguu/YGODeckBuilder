package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.deckinfo.database.entities.toDomainEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksFlowUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetAllUserDecksFlowUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
    private val getCardDataUseCase: GetCardDataUseCase,
) : GetAllUserDecksFlowUseCase {

    override suspend fun invoke(): Flow<List<DeckData>> {
        val deckDbDataFlow = deckInfoDatabaseRepository.getAllDeckDataFlow()

        return deckDbDataFlow.distinctUntilChanged().map { deckDbData ->
            deckDbData.map { deck ->
                deck.toDomainEntity(cardConverter = getCardDataUseCase::invoke)
            }
        }
    }
}
