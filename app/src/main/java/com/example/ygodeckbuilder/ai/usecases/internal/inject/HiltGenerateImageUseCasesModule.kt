package com.example.ygodeckbuilder.ai.usecases.internal.inject

import com.example.ygodeckbuilder.ai.usecases.GenerateImageForCardsUseCase
import com.example.ygodeckbuilder.ai.usecases.GenerateRemainingCardsForCardsUseCase
import com.example.ygodeckbuilder.ai.usecases.internal.GenerateImageForCardsUseCaseImpl
import com.example.ygodeckbuilder.ai.usecases.internal.GenerateRemainingCardsForCardsUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltGenerateImageUseCasesModule {

    @Binds
    abstract fun bindGenerateImageForCardsUseCase(
        generateImageForCardsUseCaseImpl: GenerateImageForCardsUseCaseImpl,
    ): GenerateImageForCardsUseCase

    @Binds
    abstract fun bindGenerateRemainingCardsForCardsUseCase(
        generateRemainingCardsForCardsUseCase: GenerateRemainingCardsForCardsUseCaseImpl,
    ): GenerateRemainingCardsForCardsUseCase
}
