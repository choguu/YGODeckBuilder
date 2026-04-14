package com.example.ygodeckbuilder.matchinfo.repositories.internal

import com.example.ygodeckbuilder.matchinfo.database.MatchDao
import com.example.ygodeckbuilder.matchinfo.database.entities.MatchDataDbEntity
import com.example.ygodeckbuilder.matchinfo.repositories.MatchInfoDatabaseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MatchInfoDatabaseRepositoryImpl @Inject constructor(
    private val matchDao: MatchDao,
) : MatchInfoDatabaseRepository {

    override suspend fun getAllMatchData(): List<MatchDataDbEntity> {
        return matchDao.getAllMatchData()
    }
    override suspend fun getAllMatchDataFlow(): Flow<List<MatchDataDbEntity>> {
        return matchDao.getAllMatchDataFlow()
    }

    override suspend fun createMatch(matchData: MatchDataDbEntity) {
        matchDao.insertMatch(matchData)
    }

}