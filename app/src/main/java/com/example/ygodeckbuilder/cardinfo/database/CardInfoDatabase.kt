package com.example.ygodeckbuilder.cardinfo.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.ygodeckbuilder.cardinfo.database.converters.UriConverters
import com.example.ygodeckbuilder.cardinfo.database.entities.CardDataDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.CardImageDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.CardPriceDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.CardSetDbEntity

@Database(
    entities = [
        CardDataDbEntity::class,
        CardSetDbEntity::class,
        CardImageDbEntity::class,
        CardPriceDbEntity::class,
    ],
    version = 1,
)
@TypeConverters(UriConverters::class)
abstract class CardInfoDatabase : RoomDatabase() {
    abstract fun cardDao(): CardDao
}
