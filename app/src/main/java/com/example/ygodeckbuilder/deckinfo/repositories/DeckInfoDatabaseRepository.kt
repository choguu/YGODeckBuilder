package com.example.ygodeckbuilder.deckinfo.repositories

import com.example.ygodeckbuilder.deckinfo.database.entities.DeckDataDbEntity
import kotlinx.coroutines.flow.Flow

interface DeckInfoDatabaseRepository {

    suspend fun createNewDeckData(deckName: String, isOpponentDeck: Boolean): DeckDataDbEntity

    suspend fun updateDeckData(deckData: DeckDataDbEntity)

    suspend fun deleteDeck(deckData: DeckDataDbEntity)

    suspend fun getDeckData(deckId: Long): DeckDataDbEntity?

    suspend fun getDeckDataFlow(deckId: Long): Flow<DeckDataDbEntity?>

    suspend fun getAllDeckData(): List<DeckDataDbEntity>

    suspend fun getAllDeckDataFlow(): Flow<List<DeckDataDbEntity>>

    suspend fun getMainDecksContainingCard(cardId: Long): List<DeckDataDbEntity>

    suspend fun getExtraDecksContainingCard(cardId: Long): List<DeckDataDbEntity>

    suspend fun getMainDecksContainingRecommendedCard(cardId: Long): List<DeckDataDbEntity>

    suspend fun getExtraDecksContainingRecommendedCard(cardId: Long): List<DeckDataDbEntity>
}
