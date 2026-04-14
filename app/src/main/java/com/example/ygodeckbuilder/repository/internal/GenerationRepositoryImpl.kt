package com.example.ygodeckbuilder.repository.internal

import android.util.Log
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import com.example.ygodeckbuilder.datastore.YugiohPreferencesDataStore
import com.example.ygodeckbuilder.repository.GenerationRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GenerationRepositoryImpl @Inject constructor(
    private val dataStore: YugiohPreferencesDataStore,
) : GenerationRepository {

    override suspend fun addGenerationDurationToAverage(durationMillis: Long) {
        withContext(Dispatchers.IO) {
            try {
                val count = dataStore.load(GENERATION_COUNT_KEY) ?: 0
                val averageDuration = dataStore.load(
                    AVERAGE_GENERATION_DURATION_KEY
                ) ?: 0L

                dataStore.save(
                    AVERAGE_GENERATION_DURATION_KEY,
                    (averageDuration * count + durationMillis) / (count + 1)
                )

                dataStore.save(GENERATION_COUNT_KEY, count + 1)
            } catch (e: Throwable) {
                Log.e(
                    "DOGU",
                    "[GenerationRepositoryImpl] addGenerationDurationToAverage failed for " +
                            "durationMillis=$durationMillis.",
                    e
                )
            }
        }
    }

    override suspend fun getAverageGenerationDurationMillis(): Long =
        withContext(Dispatchers.IO) {
            return@withContext try {
                dataStore.load(AVERAGE_GENERATION_DURATION_KEY) ?: 40000L
            } catch (e: Throwable) {
                Log.e("DOGU", "[DuelSettingsRepositoryImpl] getStartingPointsFlow failed.", e)
                0L
            }
        }

    companion object {
        private const val AVERAGE_GENERATION_DURATION_KEY_NAME = "average_generation_duration"
        private const val GENERATION_COUNT_KEY_NAME = "generation_count"

        val AVERAGE_GENERATION_DURATION_KEY =
            longPreferencesKey(AVERAGE_GENERATION_DURATION_KEY_NAME)
        val GENERATION_COUNT_KEY = intPreferencesKey(GENERATION_COUNT_KEY_NAME)
    }
}