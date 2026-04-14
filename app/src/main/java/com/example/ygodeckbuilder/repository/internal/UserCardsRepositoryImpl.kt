package com.example.ygodeckbuilder.repository.internal

import android.util.Log
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.ygodeckbuilder.datastore.YugiohPreferencesDataStore
import com.example.ygodeckbuilder.repository.UserCardsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserCardsRepositoryImpl @Inject constructor(
    private val dataStore: YugiohPreferencesDataStore,
) : UserCardsRepository {

    override suspend fun addUserCardId(cardId: Long) {
        withContext(Dispatchers.IO) {
            try {
                val serializedData = dataStore.load(SERIALIZED_USER_CARD_IDS_KEY)
                val cardIds = serializedData?.let { deserializeList(it) } ?: emptyList()
                dataStore.save(
                    SERIALIZED_USER_CARD_IDS_KEY,
                    serializeList(cardIds.plus(cardId))
                )
            } catch (e: Throwable) {
                Log.e(
                    "DOGU",
                    "[UserCardsRepositoryImpl] addUserCardId failed for cardId=$cardId.",
                    e
                )
            }
        }
    }

    override suspend fun addUserCardIds(cardIds: List<Long>) {
        withContext(Dispatchers.IO) {
            try {
                val serializedData = dataStore.load(SERIALIZED_USER_CARD_IDS_KEY)
                val cardIds = serializedData?.let { deserializeList(it) } ?: emptyList()
                dataStore.save(
                    SERIALIZED_USER_CARD_IDS_KEY,
                    serializeList(cardIds.plus(cardIds))
                )
            } catch (e: Throwable) {
                Log.e(
                    "DOGU",
                    "[UserCardsRepositoryImpl] addUserCardId failed for cardIds=$cardIds.",
                    e
                )
            }
        }
    }

    override suspend fun deleteUserCardId(cardId: Long) {
        withContext(Dispatchers.IO) {
            try {
                val serializedData = dataStore.load(SERIALIZED_USER_CARD_IDS_KEY)
                val cardIds = serializedData?.let { deserializeList(it) }?.toMutableList() ?: mutableListOf()

                val index = cardIds.indexOf(cardId)
                if (index != -1) {
                    cardIds.removeAt(index)
                    dataStore.save(
                        SERIALIZED_USER_CARD_IDS_KEY,
                        serializeList(cardIds)
                    )
                }
                Unit
            } catch (e: Throwable) {
                Log.e(
                    "DOGU",
                    "[UserCardsRepositoryImpl] deleteUserCardId failed for cardId=$cardId.",
                    e
                )
            }
        }
    }

    override suspend fun getUserCardIds(): List<Long> = withContext(Dispatchers.IO) {
        return@withContext try {
            val serializedData = dataStore.load(SERIALIZED_USER_CARD_IDS_KEY)
            serializedData?.let {
                deserializeList(it)
            } ?: emptyList()
        } catch (e: Throwable) {
            Log.e("DOGU", "[UserCardsRepositoryImpl] getUserCardsIds failed.", e)
            emptyList()
        }
    }

    override suspend fun getUserCardIdsFlow(): Flow<List<Long>> = withContext(Dispatchers.IO) {
        return@withContext try {
            dataStore.loadAsFlow(SERIALIZED_USER_CARD_IDS_KEY)
                .mapNotNull { serializedData ->
                    serializedData?.let {
                        deserializeList(it)
                    }
                }
        } catch (e: Throwable) {
            Log.e("DOGU", "[UserCardsRepositoryImpl] getUserCardsIds failed.", e)
            flowOf(emptyList())
        }
    }

    private fun serializeList(list: List<Long>): String {
        return list.joinToString(separator = ",")
    }

    private fun deserializeList(serialized: String): List<Long> {
        return serialized.split(",").mapNotNull { it.toLongOrNull() }
    }

    companion object {
        private const val SERIALIZED_USER_CARD_IDS_KEY_NAME = "serialized_user_card_ids"

        val SERIALIZED_USER_CARD_IDS_KEY = stringPreferencesKey(SERIALIZED_USER_CARD_IDS_KEY_NAME)
    }
}