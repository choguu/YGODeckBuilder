package com.example.ygodeckbuilder.matchinfo.repositories

import com.example.ygodeckbuilder.matchinfo.database.entities.MatchDataDbEntity
import kotlinx.coroutines.flow.Flow

interface MatchInfoDatabaseRepository {

    suspend fun getAllMatchData(): List<MatchDataDbEntity>

    suspend fun getAllMatchDataFlow(): Flow<List<MatchDataDbEntity>>

    suspend fun createMatch(matchData: MatchDataDbEntity)
}
