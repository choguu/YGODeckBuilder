package com.example.ygodeckbuilder.generation.usecases.internal.inject

import com.example.ygodeckbuilder.generation.usecases.AddGenerationDurationToAverageUseCase
import com.example.ygodeckbuilder.generation.usecases.GetAverageGenerationDurationUseCase
import com.example.ygodeckbuilder.generation.usecases.internal.AddGenerationDurationToAverageUseCaseImpl
import com.example.ygodeckbuilder.generation.usecases.internal.GetAverageGenerationDurationUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltGenerationModule {

    @Binds
    abstract fun bindGetAverageGenerationDurationUseCase(
        getAverageGenerationDurationUseCaseImpl: GetAverageGenerationDurationUseCaseImpl,
    ): GetAverageGenerationDurationUseCase

    @Binds
    abstract fun bindAddGenerationDurationToAverageUseCase(
        addGenerationDurationToAverageUseCaseImpl: AddGenerationDurationToAverageUseCaseImpl,
    ): AddGenerationDurationToAverageUseCase
}
