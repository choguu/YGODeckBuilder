package com.example.ygodeckbuilder.ui

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.SettingsScreen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface MainScreenAction

data object MainScreenState

@HiltViewModel
class MainScreenViewModel @Inject constructor(
    val navigationManager: NavigationManager,
): YugiohViewModel<MainScreenState, MainScreenAction>(
    initialState = MainScreenState
) {
    override fun onInitialState() {

    }

    fun onSettingsIconClicked() = viewModelScope.launch {
        navigationManager.navigateTo(SettingsScreen.AppSettings)
    }
}
