package com.example.ygodeckbuilder.matchinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckUseCase
import com.example.ygodeckbuilder.matchinfo.database.entities.toDomainEntity
import com.example.ygodeckbuilder.matchinfo.entities.MatchData
import com.example.ygodeckbuilder.matchinfo.repositories.MatchInfoDatabaseRepository
import com.example.ygodeckbuilder.matchinfo.usecases.GetAllMatchDataFlowUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetAllMatchDataFlowUseCaseImpl @Inject constructor(
    private val matchInfoDatabaseRepository: MatchInfoDatabaseRepository,
    private val getUserDeckUseCase: GetUserDeckUseCase,
) : GetAllMatchDataFlowUseCase {

    override suspend fun invoke(): Flow<List<MatchData>> {
        val matchDbDataFlow = matchInfoDatabaseRepository.getAllMatchDataFlow()

        return matchDbDataFlow.distinctUntilChanged().map { matchDbData ->
            matchDbData.map { match ->
                match.toDomainEntity(deckConverter = getUserDeckUseCase::invoke)
            }
        }
    }
}
