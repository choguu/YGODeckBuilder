package com.example.ygodeckbuilder.generation.usecases.internal

import com.example.ygodeckbuilder.generation.usecases.AddGenerationDurationToAverageUseCase
import com.example.ygodeckbuilder.repository.GenerationRepository
import javax.inject.Inject

class AddGenerationDurationToAverageUseCaseImpl @Inject constructor(
    private val generationRepository: GenerationRepository,
) : AddGenerationDurationToAverageUseCase {

    override suspend fun invoke(durationMillis: Long) {
        generationRepository.addGenerationDurationToAverage(
            durationMillis = durationMillis.coerceIn(
                minimumValue = 10000L,
                maximumValue = 100000L,
            )
        )
    }
}
