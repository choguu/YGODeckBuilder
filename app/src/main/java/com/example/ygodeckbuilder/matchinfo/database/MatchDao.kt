package com.example.ygodeckbuilder.matchinfo.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ygodeckbuilder.matchinfo.database.entities.MatchDataDbEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MatchDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMatch(matchData: MatchDataDbEntity)

    @Query("SELECT * FROM MatchDataDbEntity")
    suspend fun getAllMatchData(): List<MatchDataDbEntity>

    @Query("SELECT * FROM MatchDataDbEntity")
    fun getAllMatchDataFlow(): Flow<List<MatchDataDbEntity>>
}
