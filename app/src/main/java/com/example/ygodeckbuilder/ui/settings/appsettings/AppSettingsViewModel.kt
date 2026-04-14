package com.example.ygodeckbuilder.ui.settings.appsettings

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.repository.SettingsRepository
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AppSettingsState(
    val isLoading: Boolean,
    val username: String,
    val language: SettingsLanguageOption,
    val languageSelected: SettingsLanguageOption,
)

enum class SettingsLanguageOption(val code: String) {
    ENGLISH("en"),
    SERBIAN("sr");
}

private fun String.toSettingsLanguageOption() = when (this) {
    "en" -> SettingsLanguageOption.ENGLISH
    "sr" -> SettingsLanguageOption.SERBIAN
    else -> SettingsLanguageOption.ENGLISH
}

sealed class AppSettingsAction

@HiltViewModel
class AppSettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<AppSettingsState, AppSettingsAction>(
    initialState = AppSettingsState(
        isLoading = true,
        username = "",
        language = SettingsLanguageOption.ENGLISH,
        languageSelected = SettingsLanguageOption.ENGLISH,
    )
) {
    override fun onInitialState() {
        viewModelScope.launch {
            val language =
                AppCompatDelegate.getApplicationLocales().toLanguageTags().toSettingsLanguageOption()
            vmState = AppSettingsState(
                isLoading = false,
                username = settingsRepository.getUsername().ifBlank { "User123" },
                language = language,
                languageSelected = language,
            )
        }
    }

    fun onBackClicked() = viewModelScope.launch {
        navigationManager.navigateBack()
    }

    fun onLanguageOptionClicked(language: SettingsLanguageOption) {
        vmState = vmState.copy(languageSelected = language)
    }

    fun onConfirmButtonClicked(
        username: String,
    ) = viewModelScope.launch {
        settingsRepository.setUsername(username)
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(vmState.languageSelected.code)
        )
        vmState = vmState.copy(
            username = username,
            language = vmState.languageSelected,
        )
    }
}