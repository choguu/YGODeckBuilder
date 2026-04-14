package com.example.ygodeckbuilder.navigation.screen

sealed class DuelScreen(
    override val route: String,
) : Destination {

    data object DuelSettings : DuelScreen("duel_settings")

    data object DuelAssistant : DuelScreen("duel_assistant")

}
