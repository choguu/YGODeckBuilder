package com.example.ygodeckbuilder.matchinfo.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.ygodeckbuilder.matchinfo.database.entities.DateConverters
import com.example.ygodeckbuilder.matchinfo.database.entities.MatchDataDbEntity

@Database(entities = [MatchDataDbEntity::class], version = 1)
@TypeConverters(DateConverters::class)
abstract class MatchInfoDatabase : RoomDatabase() {
    abstract fun matchDao(): MatchDao
}