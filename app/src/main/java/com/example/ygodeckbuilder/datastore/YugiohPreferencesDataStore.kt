package com.example.ygodeckbuilder.datastore

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface YugiohPreferencesDataStore {

    suspend fun <T> save(key: Preferences.Key<T>, value: T)

    suspend fun <T> load(key: Preferences.Key<T>): T?

    fun <T> loadAsFlow(key: Preferences.Key<T>): Flow<T?>

    fun <T> loadAsFlow(key: Preferences.Key<T>, defaultValue: T): Flow<T>

    suspend fun <T> clear(key: Preferences.Key<T>)
}
