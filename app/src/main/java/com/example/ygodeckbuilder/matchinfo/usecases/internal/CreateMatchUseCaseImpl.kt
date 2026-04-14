package com.example.ygodeckbuilder.matchinfo.usecases.internal

import com.example.ygodeckbuilder.matchinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.matchinfo.entities.MatchData
import com.example.ygodeckbuilder.matchinfo.repositories.MatchInfoDatabaseRepository
import com.example.ygodeckbuilder.matchinfo.usecases.CreateMatchUseCase
import javax.inject.Inject

class CreateMatchUseCaseImpl @Inject constructor(
    private val matchInfoDatabaseRepository: MatchInfoDatabaseRepository,
) : CreateMatchUseCase {

    override suspend fun invoke(matchData: MatchData) {
        matchInfoDatabaseRepository.createMatch(matchData.toDbEntity())
    }
}
