package com.example.ygodeckbuilder.deckinfo.repositories.internal

import com.example.ygodeckbuilder.deckinfo.database.DeckDao
import com.example.ygodeckbuilder.deckinfo.database.entities.DeckDataDbEntity
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DeckInfoDatabaseRepositoryImpl @Inject constructor(
    private val deckDao: DeckDao,
) : DeckInfoDatabaseRepository {

    override suspend fun createNewDeckData(
        deckName: String,
        isOpponentDeck: Boolean,
    ): DeckDataDbEntity {
        val deckData = DeckDataDbEntity(
            name = deckName,
            coverImage = null,
            mainDeckCardIds = emptyList(),
            recommendedMainDeckCardIds = emptyList(),
            extraDeckCardIds = emptyList(),
            recommendedExtraDeckCardIds = emptyList(),
            sideDeckCardIds = emptyList(),
            isOpponentDeck = isOpponentDeck,
        )
        val deckId = deckDao.insert(deckData)
        return deckData.copy(
            id = deckId
        )
    }

    override suspend fun updateDeckData(deckData: DeckDataDbEntity) {
        deckDao.update(deckData)
    }


    override suspend fun deleteDeck(deckData: DeckDataDbEntity) {
        deckDao.delete(deckData)
    }

    override suspend fun getDeckData(deckId: Long): DeckDataDbEntity? {
        return deckDao.getDeckById(deckId)
    }

    override suspend fun getDeckDataFlow(deckId: Long): Flow<DeckDataDbEntity?> {
        return deckDao.getDeckFlowById(deckId)
    }

    override suspend fun getAllDeckData(): List<DeckDataDbEntity> {
        return deckDao.getAllDecks()
    }

    override suspend fun getAllDeckDataFlow(): Flow<List<DeckDataDbEntity>> {
        return deckDao.getAllDecksFlow()
    }

    override suspend fun getMainDecksContainingCard(cardId: Long): List<DeckDataDbEntity> {
        return deckDao.getMainDecksContainingCard(cardId)
    }

    override suspend fun getExtraDecksContainingCard(cardId: Long): List<DeckDataDbEntity> {
        return deckDao.getExtraDecksContainingCard(cardId)
    }

    override suspend fun getMainDecksContainingRecommendedCard(cardId: Long): List<DeckDataDbEntity> {
        return deckDao.getMainDecksContainingRecommendedCard(cardId)
    }

    override suspend fun getExtraDecksContainingRecommendedCard(cardId: Long): List<DeckDataDbEntity> {
        return deckDao.getExtraDecksContainingRecommendedCard(cardId)
    }
}