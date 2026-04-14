package com.example.ygodeckbuilder.matchinfo.usecases

import com.example.ygodeckbuilder.matchinfo.entities.MatchData
import kotlinx.coroutines.flow.Flow

interface GetAllMatchDataFlowUseCase {

    suspend operator fun invoke(): Flow<List<MatchData>>
}