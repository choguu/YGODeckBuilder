package com.example.ygodeckbuilder.matchinfo.repositories.internal.inject

import com.example.ygodeckbuilder.matchinfo.repositories.MatchInfoDatabaseRepository
import com.example.ygodeckbuilder.matchinfo.repositories.internal.MatchInfoDatabaseRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltMatchInfoRepositoryModule {

    @Binds
    abstract fun bindMatchInfoDatabaseRepository(
        matchInfoDatabaseRepositoryImpl: MatchInfoDatabaseRepositoryImpl,
    ): MatchInfoDatabaseRepository
}
