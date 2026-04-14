package com.example.ygodeckbuilder.deckinfo.repositories.internal.inject

import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.repositories.internal.DeckInfoDatabaseRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltDeckInfoRepositoryModule {

    @Binds
    abstract fun bindDeckInfoDatabaseRepository(
        deckInfoDatabaseRepositoryImpl: DeckInfoDatabaseRepositoryImpl,
    ): DeckInfoDatabaseRepository
}
