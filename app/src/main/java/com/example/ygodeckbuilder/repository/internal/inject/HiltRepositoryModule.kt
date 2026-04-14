package com.example.ygodeckbuilder.repository.internal.inject

import com.example.ygodeckbuilder.repository.DuelSettingsRepository
import com.example.ygodeckbuilder.repository.GenerationRepository
import com.example.ygodeckbuilder.repository.SettingsRepository
import com.example.ygodeckbuilder.repository.UserCardsRepository
import com.example.ygodeckbuilder.repository.internal.DuelSettingsRepositoryImpl
import com.example.ygodeckbuilder.repository.internal.GenerationRepositoryImpl
import com.example.ygodeckbuilder.repository.internal.SettingsRepositoryImpl
import com.example.ygodeckbuilder.repository.internal.UserCardsRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltRepositoryModule {

    @Binds
    abstract fun bindUserCardsRepository(
        userCardsRepositoryImpl: UserCardsRepositoryImpl,
    ): UserCardsRepository

    @Binds
    abstract fun bindDuelSettingsRepository(
        duelSettingsRepositoryImpl: DuelSettingsRepositoryImpl,
    ): DuelSettingsRepository

    @Binds
    abstract fun bindGenerationRepository(
        generationRepositoryImpl: GenerationRepositoryImpl,
    ): GenerationRepository

    @Binds
    abstract fun bindSettingsRepository(
        settingsRepositoryImpl: SettingsRepositoryImpl,
    ): SettingsRepository
}