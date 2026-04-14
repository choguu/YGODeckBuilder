package com.example.ygodeckbuilder.repository.internal

import android.util.Log
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.ygodeckbuilder.datastore.YugiohPreferencesDataStore
import com.example.ygodeckbuilder.repository.DuelSettingsRepository
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.settings.StartingLifePoints
import com.example.ygodeckbuilder.ui.duel.toDuelAssistantTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DuelSettingsRepositoryImpl @Inject constructor(
    private val dataStore: YugiohPreferencesDataStore,
) : DuelSettingsRepository {

    override suspend fun setStartingPoints(startingLifePoints: StartingLifePoints) {
        withContext(Dispatchers.IO) {
            try {
                dataStore.save(
                    DUEL_STARTING_POINTS_KEY,
                    startingLifePoints.amount
                )
            } catch (e: Throwable) {
                Log.e(
                    "DOGU",
                    "[DuelSettingsRepositoryImpl] setStartingPoints failed for " +
                            "startingLifePoints=$startingLifePoints.",
                    e
                )
            }
        }
    }

    override suspend fun setDuelAssistantTheme(theme: DuelAssistantTheme) {
        withContext(Dispatchers.IO) {
            try {
                dataStore.save(
                    DUEL_ASSISTANT_THEME_KEY,
                    theme.textName,
                )
            } catch (e: Throwable) {
                Log.e(
                    "DOGU",
                    "[DuelSettingsRepositoryImpl] setDuelAssistantTheme failed for theme=$theme.",
                    e
                )
            }
        }
    }

    override suspend fun getStartingPointsFlow(): Flow<StartingLifePoints> = withContext(Dispatchers.IO) {
        return@withContext try {
            dataStore.loadAsFlow(DUEL_STARTING_POINTS_KEY)
                .mapNotNull { data ->
                    StartingLifePoints.entries.firstOrNull { it.amount == data } ?: StartingLifePoints.EIGHT_THOUSAND
                }
        } catch (e: Throwable) {
            Log.e("DOGU", "[DuelSettingsRepositoryImpl] getStartingPointsFlow failed.", e)
            flowOf(StartingLifePoints.EIGHT_THOUSAND)
        }
    }

    override suspend fun getDuelAssistantThemeFlow(): Flow<DuelAssistantTheme> = withContext(Dispatchers.IO) {
        return@withContext try {
            dataStore.loadAsFlow(DUEL_ASSISTANT_THEME_KEY).mapNotNull { data ->
                data?.let {
                    data.toDuelAssistantTheme()
                } ?: DuelAssistantTheme.SLIFER
            }
        } catch (e: Throwable) {
            Log.e("DOGU", "[DuelSettingsRepositoryImpl] getDuelAssistantThemeFlow failed.", e)
            flowOf(DuelAssistantTheme.SLIFER)
        }
    }

    companion object {
        private const val DUEL_ASSISTANT_THEME_KEY_NAME = "duel_assistant_theme"
        private const val DUEL_STARTING_POINTS_KEY_NAME = "duel_starting_points"

        val DUEL_ASSISTANT_THEME_KEY = stringPreferencesKey(DUEL_ASSISTANT_THEME_KEY_NAME)
        val DUEL_STARTING_POINTS_KEY = intPreferencesKey(DUEL_STARTING_POINTS_KEY_NAME)
    }
}