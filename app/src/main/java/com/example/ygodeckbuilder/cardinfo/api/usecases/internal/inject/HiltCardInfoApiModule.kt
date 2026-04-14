package com.example.ygodeckbuilder.cardinfo.api.usecases.internal.inject

import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardNamesUseCase
import com.example.ygodeckbuilder.cardinfo.api.usecases.GetAndCacheAllExistingCardsUseCase
import com.example.ygodeckbuilder.cardinfo.api.usecases.IsRemoteDatabaseOutdatedUseCase
import com.example.ygodeckbuilder.cardinfo.api.usecases.internal.GetAndCacheAllExistingCardNamesUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.api.usecases.internal.GetAndCacheAllExistingCardsUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.api.usecases.internal.IsRemoteDatabaseOutdatedUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltCardInfoApiModule {

    @Binds
    abstract fun bindIsRemoteDatabaseOutdatedUseCase(
        isRemoteDatabaseOutdatedUseCaseImpl: IsRemoteDatabaseOutdatedUseCaseImpl,
    ): IsRemoteDatabaseOutdatedUseCase

    @Binds
    abstract fun bindGetAllExistingCardNamesUseCase(
        getAndCacheAllExistingCardNamesUseCaseImpl: GetAndCacheAllExistingCardNamesUseCaseImpl,
    ): GetAndCacheAllExistingCardNamesUseCase

    @Binds
    abstract fun bindGetAllExistingCardsUseCase(
        getAndCacheAllExistingCardsUseCaseImpl: GetAndCacheAllExistingCardsUseCaseImpl,
    ): GetAndCacheAllExistingCardsUseCase
}
