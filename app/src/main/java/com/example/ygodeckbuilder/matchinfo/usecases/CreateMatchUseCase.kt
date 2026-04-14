package com.example.ygodeckbuilder.matchinfo.usecases

import com.example.ygodeckbuilder.matchinfo.entities.MatchData

interface CreateMatchUseCase {

    suspend operator fun invoke(matchData: MatchData)
}