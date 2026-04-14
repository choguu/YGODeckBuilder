package com.example.ygodeckbuilder.cardinfo.repositories.internal

import com.example.ygodeckbuilder.cardinfo.database.CardDao
import com.example.ygodeckbuilder.cardinfo.database.entities.CardWithDetailsDbEntity
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoDatabaseRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardInfoDatabaseRepositoryImpl @Inject constructor(
    private val cardDao: CardDao,
) : CardInfoDatabaseRepository {

    override suspend fun getCardCount(): Int {
        return cardDao.getCardCount()
    }

    override suspend fun getAllCardDetails(): List<CardWithDetailsDbEntity> {
        return cardDao.getAllCardDetails()
    }

    override suspend fun getCardDetails(cardId: Long): CardWithDetailsDbEntity? {
        return cardDao.getCardWithDetails(cardId)
    }

    override suspend fun getCardDetails(cardName: String): CardWithDetailsDbEntity? {
        return cardDao.getCardWithDetails(cardName)
    }

    override suspend fun insertCard(cardWithDetails: CardWithDetailsDbEntity) {
        cardDao.insertCard(cardWithDetails.card)
        cardDao.insertCardSets(cardWithDetails.sets)
        cardDao.insertCardImages(cardWithDetails.images)
        cardDao.insertCardPrices(cardWithDetails.prices)
    }

    override suspend fun insertAllCards(cardsWithDetails: List<CardWithDetailsDbEntity>) {
        val allCards = cardsWithDetails.asSequence().map { it.card }.toList()
        val allSets = cardsWithDetails.asSequence().flatMap { it.sets }.toList()
        val allImages = cardsWithDetails.asSequence().flatMap { it.images }.toList()
        val allPrices = cardsWithDetails.asSequence().flatMap { it.prices }.toList()

        withContext(Dispatchers.IO) {
            cardDao.insertFullFamily(allCards, allSets, allImages, allPrices)
        }
    }
}