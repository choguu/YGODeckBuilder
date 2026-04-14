package com.example.ygodeckbuilder.matchinfo.entities

import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import java.util.Date

data class MatchData(
    val userDeck: DeckData?,
    val opponentDeck: DeckData?,
    val userScore: Int,
    val opponentScore: Int,
    val date: Date,
    val comment: String,
)