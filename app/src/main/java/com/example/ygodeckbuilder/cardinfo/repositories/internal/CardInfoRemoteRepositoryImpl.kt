package com.example.ygodeckbuilder.cardinfo.repositories.internal

import android.util.Log
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.example.ygodeckbuilder.cardinfo.api.CardInfoApi
import com.example.ygodeckbuilder.cardinfo.api.entities.CardDataEntity
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoRemoteRepository
import com.example.ygodeckbuilder.datastore.YugiohPreferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardInfoRemoteRepositoryImpl @Inject constructor(
    private val dataStore: YugiohPreferencesDataStore,
    private val cardInfoApi: CardInfoApi
): CardInfoRemoteRepository {

    override suspend fun getAllCardsInfo(): List<CardDataEntity> {
        return try {
            cardInfoApi.getAllCardsInfo().data
        } catch (e: Exception) {
            Log.e("DOGU", "[CardInfoRemoteRepository] getAllCardsInfo failed.", e)
            emptyList()
        }
    }

    override suspend fun getCardInfo(cardId: Long): List<CardDataEntity> {
        return try {
            cardInfoApi.getCardInfo(cardId).data
        } catch (e: Exception) {
            Log.e("DOGU", "[CardInfoRemoteRepository] getCardInfo failed for cardId=$cardId.", e)
            emptyList()
        }
    }

    override suspend fun getCardInfo(cardName: String): List<CardDataEntity> {
        return try {
            cardInfoApi.getCardInfo(cardName).data
        } catch (e: Exception) {
            Log.e("DOGU", "[CardInfoRemoteRepository] getCardInfo failed for cardName=$cardName.", e)
            emptyList()
        }
    }

    override suspend fun getAllCardIdsList(): List<String> = withContext(Dispatchers.IO) {
        return@withContext try {
            dataStore.load(ALL_CARD_IDS_LIST_KEY)?.toList() ?: emptyList()
        } catch (e: Throwable) {
            Log.e("DOGU", "[CardInfoRemoteRepository] getAllCardIdsList failed.", e)
            emptyList()
        }
    }

    override suspend fun storeAllCardIdsList(ids: List<String>) {
        withContext(Dispatchers.IO) {
            return@withContext try {
                dataStore.save(ALL_CARD_IDS_LIST_KEY, ids.toSet())
            } catch (e: Throwable) {
                Log.e("DOGU", "[CardInfoRemoteRepository] storeAllCardIdsList failed.", e)
            }
        }
    }

    override suspend fun getAllCardNamesList(): List<String> = withContext(Dispatchers.IO) {
        return@withContext try {
            dataStore.load(ALL_CARD_NAMES_LIST_KEY)?.toList() ?: emptyList()
        } catch (e: Throwable) {
            Log.e("DOGU", "[CardInfoRemoteRepository] getAllNamesList failed.", e)
            emptyList()
        }
    }

    override suspend fun storeAllCardNamesList(names: List<String>) {
        withContext(Dispatchers.IO) {
            return@withContext try {
                dataStore.save(ALL_CARD_NAMES_LIST_KEY, names.toSet())
            } catch (e: Throwable) {
                Log.e("DOGU", "[CardInfoRemoteRepository] storeAllCardNamesList failed.", e)
            }
        }
    }

    override suspend fun getDatabaseVersion(): String? {
        return try {
            cardInfoApi.getDatabaseVersion().firstOrNull()?.version
        } catch (e: Exception) {
            Log.e("DOGU", "[CardInfoRemoteRepository] getDatabaseVersion failed.", e)
            null
        }
    }

    override suspend fun getStoredDatabaseVersion(): String? = withContext(Dispatchers.IO) {
        return@withContext try {
            dataStore.load(REMOTE_DATABASE_VERSION_KEY)
        } catch (e: Throwable) {
            Log.e("DOGU", "[CardInfoRemoteRepository] getStoredDatabaseVersion failed.", e)
            null
        }
    }

    override suspend fun storeDatabaseVersion(version: String) {
        withContext(Dispatchers.IO) {
            try {
                dataStore.save(REMOTE_DATABASE_VERSION_KEY, version)
            } catch (e: Throwable) {
                Log.e("DOGU", "[CardInfoRemoteRepository] storeDatabaseVersion failed.", e)
            }
        }
    }


    companion object {
        private const val ALL_CARD_IDS_LIST_KEY_NAME = "all_card_ids_list"
        private const val ALL_CARD_NAMES_LIST_KEY_NAME = "all_card_names_list"
        private const val REMOTE_DATABASE_VERSION_KEY_NAME = "remote_database_version"

        val ALL_CARD_IDS_LIST_KEY = stringSetPreferencesKey(ALL_CARD_IDS_LIST_KEY_NAME)
        val ALL_CARD_NAMES_LIST_KEY = stringSetPreferencesKey(ALL_CARD_NAMES_LIST_KEY_NAME)
        val REMOTE_DATABASE_VERSION_KEY = stringPreferencesKey(REMOTE_DATABASE_VERSION_KEY_NAME)
    }
}