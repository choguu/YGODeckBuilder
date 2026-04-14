package com.example.ygodeckbuilder.cardinfo.repositories.internal.inject

import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoDatabaseRepository
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoRemoteRepository
import com.example.ygodeckbuilder.cardinfo.repositories.internal.CardInfoDatabaseRepositoryImpl
import com.example.ygodeckbuilder.cardinfo.repositories.internal.CardInfoRemoteRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltCardInfoRepositoryModule {

    @Binds
    abstract fun bindCardInfoRemoteRepository(
        cardInfoRemoteRepositoryImpl: CardInfoRemoteRepositoryImpl,
    ): CardInfoRemoteRepository

    @Binds
    abstract fun bindCardInfoDatabaseRepository(
        cardInfoDatabaseRepositoryImpl: CardInfoDatabaseRepositoryImpl,
    ): CardInfoDatabaseRepository
}
