package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.deckinfo.database.entities.toBasicDataEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksBasicDataFlowUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetAllUserDecksBasicDataFlowUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : GetAllUserDecksBasicDataFlowUseCase {

    override suspend fun invoke(): Flow<List<DeckBasicData>> {
        val deckDbDataFlow = deckInfoDatabaseRepository.getAllDeckDataFlow()

        return deckDbDataFlow.distinctUntilChanged().map { deckDbData ->
            deckDbData.map { deck ->
                deck.toBasicDataEntity()
            }
        }
    }
}
