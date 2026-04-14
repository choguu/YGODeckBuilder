package com.example.ygodeckbuilder.repository

import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.settings.StartingLifePoints
import kotlinx.coroutines.flow.Flow

interface   DuelSettingsRepository {

    suspend fun setStartingPoints(startingLifePoints: StartingLifePoints)

    suspend fun setDuelAssistantTheme(theme: DuelAssistantTheme)

    suspend fun getStartingPointsFlow(): Flow<StartingLifePoints>

    suspend fun getDuelAssistantThemeFlow(): Flow<DuelAssistantTheme>
}