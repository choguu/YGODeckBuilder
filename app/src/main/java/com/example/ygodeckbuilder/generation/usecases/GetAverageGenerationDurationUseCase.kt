package com.example.ygodeckbuilder.generation.usecases

interface GetAverageGenerationDurationUseCase {

    suspend operator fun invoke(): Long
}