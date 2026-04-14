package com.example.ygodeckbuilder.matchinfo.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.matchinfo.entities.MatchData
import java.util.Date

@Entity
data class MatchDataDbEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val userDeckId: Long,
    val opponentDeckId: Long,
    val userScore: Int,
    val opponentScore: Int,
    val date: Date,
    val comment: String,
)

suspend fun MatchDataDbEntity.toDomainEntity(
    deckConverter: suspend (Long) -> DeckData?,
) = MatchData(
    userDeck = deckConverter(userDeckId),
    opponentDeck = deckConverter(opponentDeckId),
    userScore = userScore,
    opponentScore = opponentScore,
    date = date,
    comment = comment
)

fun MatchData.toDbEntity() =
    MatchDataDbEntity(
        id = 0,
        userDeckId = userDeck?.id ?: 0,
        opponentDeckId = opponentDeck?.id ?:0,
        userScore = userScore,
        opponentScore = opponentScore,
        date = date,
        comment = comment
    )