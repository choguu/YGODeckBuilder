package com.example.ygodeckbuilder.cardinfo.usecases.internal.inject

import com.example.ygodeckbuilder.cardinfo.usecases.AddUserCardUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.DeleteUserCardUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.FilterCardsUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetUserCardsDataFlowUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.GetUserCardsDataUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.SortCardsUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.internal.AddUserCardUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.usecases.internal.DeleteUserCardUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.usecases.internal.FilterCardsUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.usecases.internal.GetCardDataUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.usecases.internal.GetUserCardsDataFlowUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.usecases.internal.GetUserCardsDataUseCaseImpl
import com.example.ygodeckbuilder.cardinfo.usecases.internal.SortCardsUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltCardDataModule {

    @Binds
    abstract fun bindGetCardDataUseCase(
        getCardDataUseCaseImpl: GetCardDataUseCaseImpl,
    ): GetCardDataUseCase

    @Binds
    abstract fun bindGetUserCardsDataUseCase(
        getUserCardsDataUseCaseImpl: GetUserCardsDataUseCaseImpl,
    ): GetUserCardsDataUseCase

    @Binds
    abstract fun bindAddUserCardUseCase(
        addUserCardUseCaseImpl: AddUserCardUseCaseImpl,
    ): AddUserCardUseCase

    @Binds
    abstract fun bindDeleteUserCardUseCase(
        deleteUserCardUseCase: DeleteUserCardUseCaseImpl,
    ): DeleteUserCardUseCase

    @Binds
    abstract fun bindGetUserCardsDataFlowUseCase(
        getUserCardsDataFlowUseCase: GetUserCardsDataFlowUseCaseImpl,
    ): GetUserCardsDataFlowUseCase

    @Binds
    abstract fun bindSortCardsUseCase(
        sortCardsUseCase: SortCardsUseCaseImpl,
    ): SortCardsUseCase

    @Binds
    abstract fun bindFilterCardsUseCase(
        filterCardsUseCase: FilterCardsUseCaseImpl,
    ): FilterCardsUseCase
}
