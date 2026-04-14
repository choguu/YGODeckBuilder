package com.example.ygodeckbuilder.deckinfo.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.ygodeckbuilder.deckinfo.database.entities.DeckDataDbEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DeckDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(deck: DeckDataDbEntity): Long

    @Update
    suspend fun update(deck: DeckDataDbEntity)

    @Delete
    suspend fun delete(deck: DeckDataDbEntity)

    @Query("SELECT * FROM deck_data WHERE id = :id")
    suspend fun getDeckById(id: Long): DeckDataDbEntity?

    @Query("SELECT * FROM deck_data WHERE id = :id")
    fun getDeckFlowById(id: Long): Flow<DeckDataDbEntity?>

    @Query("SELECT * FROM deck_data")
    suspend fun getAllDecks(): List<DeckDataDbEntity>

    @Query("SELECT * FROM deck_data")
    fun getAllDecksFlow(): Flow<List<DeckDataDbEntity>>

    @Query(""" 
        SELECT * FROM deck_data
        WHERE ',' || REPLACE(REPLACE(mainDeckCardIds, '[', ''), ']', '') || ',' 
        LIKE '%,' || :cardId || ',%'
    """)
    suspend fun getMainDecksContainingCard(cardId: Long): List<DeckDataDbEntity>

    @Query(""" 
        SELECT * FROM deck_data
        WHERE ',' || REPLACE(REPLACE(extraDeckCardIds, '[', ''), ']', '') || ',' 
        LIKE '%,' || :cardId || ',%'
    """)
    suspend fun getExtraDecksContainingCard(cardId: Long): List<DeckDataDbEntity>

    @Query(""" 
        SELECT * FROM deck_data
        WHERE ',' || REPLACE(REPLACE(recommendedMainDeckCardIds, '[', ''), ']', '') || ',' 
        LIKE '%,' || :cardId || ',%'
    """)
    suspend fun getMainDecksContainingRecommendedCard(cardId: Long): List<DeckDataDbEntity>

    @Query(""" 
        SELECT * FROM deck_data
        WHERE ',' || REPLACE(REPLACE(recommendedExtraDeckCardIds, '[', ''), ']', '') || ',' 
        LIKE '%,' || :cardId || ',%'
    """)
    suspend fun getExtraDecksContainingRecommendedCard(cardId: Long): List<DeckDataDbEntity>
}
