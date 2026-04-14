package com.example.ygodeckbuilder.ui.duel.settings

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.DuelScreen
import com.example.ygodeckbuilder.repository.DuelSettingsRepository
import com.example.ygodeckbuilder.ui.YugiohViewModel
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DuelSettingsState(
    val startingLifePoints: StartingLifePoints,
    val duelAssistantTheme: DuelAssistantTheme,
)

sealed class DuelSettingsAction

enum class StartingLifePoints(val amount: Int) {
    EIGHT_THOUSAND(8000),
    FOUR_THOUSAND(4000);
}

@HiltViewModel
class DuelSettingsViewModel @Inject constructor(
    private val duelSettingsRepository: DuelSettingsRepository,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<DuelSettingsState, DuelSettingsAction>(
    initialState = DuelSettingsState(
        startingLifePoints = StartingLifePoints.EIGHT_THOUSAND,
        duelAssistantTheme = DuelAssistantTheme.SLIFER,
    )
) {
    override fun onInitialState() {
        viewModelScope.launch {
            combine(
                duelSettingsRepository.getStartingPointsFlow(),
                duelSettingsRepository.getDuelAssistantThemeFlow()
            ) { points, theme -> points to theme }.collectLatest { (points, theme) ->
                vmState = vmState.copy(
                    startingLifePoints = points,
                    duelAssistantTheme = theme,
                )
            }
        }
    }

    fun onStartDuelClicked() = viewModelScope.launch {
        navigationManager.navigateTo(DuelScreen.DuelAssistant)
    }

    fun onLifePointsOptionClicked(value: StartingLifePoints) = viewModelScope.launch {
        duelSettingsRepository.setStartingPoints(value)
    }

    fun onThemeOptionClicked(theme: DuelAssistantTheme) = viewModelScope.launch {
        duelSettingsRepository.setDuelAssistantTheme(theme)
    }

    fun onBackButtonClicked() = viewModelScope.launch {
        navigationManager.navigateBack()
    }
}