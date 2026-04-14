package com.example.ygodeckbuilder.datastore.internal

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.example.ygodeckbuilder.datastore.YugiohPreferencesDataStore
import com.example.ygodeckbuilder.datastore.internal.inject.YugiohDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class YugiohPreferencesDataStoreImpl @Inject constructor(
    @YugiohDataStore private val datastore: DataStore<Preferences>
) : YugiohPreferencesDataStore {

    override suspend fun <T> save(key: Preferences.Key<T>, value: T) {
        datastore.edit { preferences ->
            preferences[key] = value
        }
    }

    override suspend fun <T> load(key: Preferences.Key<T>): T? {
        return datastore
            .data
            .map { it[key] }
            .firstOrNull()
    }

    override fun <T> loadAsFlow(key: Preferences.Key<T>): Flow<T?> {
        return datastore
            .data
            .map { it[key] }
    }

    override fun <T> loadAsFlow(key: Preferences.Key<T>, defaultValue: T): Flow<T> {
        return loadAsFlow(key).map { it ?: defaultValue }
    }

    override suspend fun <T> clear(key: Preferences.Key<T>) {
        datastore.edit {
            it.remove(key)
        }
    }
}
