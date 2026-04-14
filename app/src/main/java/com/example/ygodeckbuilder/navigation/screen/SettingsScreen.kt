package com.example.ygodeckbuilder.navigation.screen

sealed class SettingsScreen(
    override val route: String,
) : Destination {

    data object AppSettings : SettingsScreen(route = "app_settings")

}
