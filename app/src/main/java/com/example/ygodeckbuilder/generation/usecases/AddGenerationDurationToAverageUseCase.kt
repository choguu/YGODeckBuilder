package com.example.ygodeckbuilder.generation.usecases

interface AddGenerationDurationToAverageUseCase {

    suspend operator fun invoke(durationMillis: Long)
}