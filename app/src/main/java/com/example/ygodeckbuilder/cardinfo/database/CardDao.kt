package com.example.ygodeckbuilder.cardinfo.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.ygodeckbuilder.cardinfo.database.entities.CardDataDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.CardImageDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.CardPriceDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.CardSetDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.CardWithDetailsDbEntity

@Dao
interface CardDao {
    @Query("SELECT COUNT(*) FROM CardDataDbEntity")
    suspend fun getCardCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: CardDataDbEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCardSets(sets: List<CardSetDbEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCardImages(images: List<CardImageDbEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCardPrices(prices: List<CardPriceDbEntity>)

    @Transaction
    suspend fun insertFullFamily(
        cards: List<CardDataDbEntity>,
        sets: List<CardSetDbEntity>,
        images: List<CardImageDbEntity>,
        prices: List<CardPriceDbEntity>
    ) {
        insertAllCards(cards)
        insertAllSets(sets)
        insertAllImages(images)
        insertAllPrices(prices)
    }

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllCards(cards: List<CardDataDbEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllSets(sets: List<CardSetDbEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllImages(images: List<CardImageDbEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPrices(prices: List<CardPriceDbEntity>)

    @Query("SELECT * FROM CardDataDbEntity")
    suspend fun getAllCardDetails(): List<CardWithDetailsDbEntity>

    @Transaction
    @Query("SELECT * FROM CardDataDbEntity WHERE id = :cardId")
    suspend fun getCardWithDetails(cardId: Long): CardWithDetailsDbEntity?

    @Transaction
    @Query("SELECT * FROM CardDataDbEntity WHERE name = :cardName COLLATE NOCASE")
    suspend fun getCardWithDetails(cardName: String): CardWithDetailsDbEntity?
}