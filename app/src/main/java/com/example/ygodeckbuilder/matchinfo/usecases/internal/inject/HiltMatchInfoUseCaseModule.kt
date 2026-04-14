package com.example.ygodeckbuilder.matchinfo.usecases.internal.inject

import com.example.ygodeckbuilder.matchinfo.usecases.CreateMatchUseCase
import com.example.ygodeckbuilder.matchinfo.usecases.GetAllMatchDataFlowUseCase
import com.example.ygodeckbuilder.matchinfo.usecases.internal.CreateMatchUseCaseImpl
import com.example.ygodeckbuilder.matchinfo.usecases.internal.GetAllMatchDataFlowUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltMatchInfoUseCaseModule {

    @Binds
    abstract fun bindGetAllMatchDataFlowUseCase(
        getAllMatchDataFlowUseCaseImpl: GetAllMatchDataFlowUseCaseImpl,
    ): GetAllMatchDataFlowUseCase

    @Binds
    abstract fun bindCreateMatchUseCase(
        createMatchUseCaseImpl: CreateMatchUseCaseImpl,
    ): CreateMatchUseCase
}
