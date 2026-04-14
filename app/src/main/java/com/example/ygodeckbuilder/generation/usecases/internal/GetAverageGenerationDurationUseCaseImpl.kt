package com.example.ygodeckbuilder.generation.usecases.internal

import com.example.ygodeckbuilder.generation.usecases.GetAverageGenerationDurationUseCase
import com.example.ygodeckbuilder.repository.GenerationRepository
import javax.inject.Inject

class GetAverageGenerationDurationUseCaseImpl @Inject constructor(
    private val generationRepository: GenerationRepository,
) : GetAverageGenerationDurationUseCase {

    override suspend fun invoke(): Long = generationRepository.getAverageGenerationDurationMillis()

}