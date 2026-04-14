package com.example.ygodeckbuilder.deckinfo.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.ygodeckbuilder.deckinfo.database.converters.DeckInfoConverters
import com.example.ygodeckbuilder.deckinfo.database.entities.DeckDataDbEntity

@Database(entities = [DeckDataDbEntity::class], version = 1, exportSchema = false)
@TypeConverters(DeckInfoConverters::class)
abstract class DeckInfoDatabase : RoomDatabase() {
    abstract fun deckDao(): DeckDao
}
