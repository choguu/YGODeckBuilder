package com.example.ygodeckbuilder.cardinfo.repositories

import com.example.ygodeckbuilder.cardinfo.database.entities.CardWithDetailsDbEntity

interface CardInfoDatabaseRepository {
    suspend fun getCardCount(): Int

    suspend fun getAllCardDetails(): List<CardWithDetailsDbEntity>

    suspend fun getCardDetails(cardId: Long): CardWithDetailsDbEntity?

    suspend fun getCardDetails(cardName: String): CardWithDetailsDbEntity?

    suspend fun insertCard(cardWithDetails: CardWithDetailsDbEntity)

    suspend fun insertAllCards(cardsWithDetails: List<CardWithDetailsDbEntity>)
}