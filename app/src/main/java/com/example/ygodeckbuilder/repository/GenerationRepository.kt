package com.example.ygodeckbuilder.repository

interface GenerationRepository {

    suspend fun addGenerationDurationToAverage(durationMillis: Long)
    suspend fun getAverageGenerationDurationMillis(): Long
}