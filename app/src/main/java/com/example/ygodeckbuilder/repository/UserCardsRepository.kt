package com.example.ygodeckbuilder.repository

import kotlinx.coroutines.flow.Flow

interface UserCardsRepository {

    suspend fun addUserCardId(cardId: Long)

    suspend fun addUserCardIds(cardIds: List<Long>)

    suspend fun deleteUserCardId(cardId: Long)

    suspend fun getUserCardIds(): List<Long>

    suspend fun getUserCardIdsFlow(): Flow<List<Long>>
}