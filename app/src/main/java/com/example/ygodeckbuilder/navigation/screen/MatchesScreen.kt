package com.example.ygodeckbuilder.navigation.screen

sealed class MatchesScreen(
    override val route: String,
) : Destination {

    data object MatchHistory : MatchesScreen(route = "match_history")

    data object CreateMatch : MatchesScreen(route = "create_match")
}
