package com.example.ygodeckbuilder.deckinfo.usecases.internal.inject

import com.example.ygodeckbuilder.deckinfo.usecases.AddCardsToDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.AddCardsToSideDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.CreateUserDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.DeleteUserDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.ExportDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksBasicDataFlowUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksFlowUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetExtraDecksWithCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetExtraDecksWithRecCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetMainDecksWithCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetMainDecksWithRecCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckFlowUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.ImportDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.MoveCardsFromSideDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.MoveCardsToSideDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.RemoveCardsFromDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.RemoveCardsFromSideDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.TurnCardFromRecommendedUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.TurnCardIntoRecommendedUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.internal.AddCardsToDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.AddCardsToSideDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.TurnCardFromRecommendedUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.CreateUserDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.DeleteUserDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.ExportDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetAllUserDecksBasicDataFlowUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetAllUserDecksFlowUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetAllUserDecksUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetExtraDecksWithCardUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetExtraDecksWithRecCardUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetMainDecksWithCardUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetMainDecksWithRecCardUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetUserDeckFlowUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.GetUserDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.ImportDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.MoveCardsFromSideDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.MoveCardsToSideDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.RemoveCardsFromDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.RemoveCardsFromSideDeckUseCaseImpl
import com.example.ygodeckbuilder.deckinfo.usecases.internal.TurnCardIntoRecommendedUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class HiltDeckInfoUseCaseModule {

    @Binds
    abstract fun bindGetAllUserDecksUseCase(
        getAllUserDecksUseCaseImpl: GetAllUserDecksUseCaseImpl,
    ): GetAllUserDecksUseCase

    @Binds
    abstract fun bindGetAllUserDecksFlowUseCase(
        getAllUserDecksFlowUseCaseImpl: GetAllUserDecksFlowUseCaseImpl,
    ): GetAllUserDecksFlowUseCase

    @Binds
    abstract fun bindGetAllUserDecksBasicDataFlowUseCase(
        getAllUserDecksBasicDataFlowUseCaseImpl: GetAllUserDecksBasicDataFlowUseCaseImpl,
    ): GetAllUserDecksBasicDataFlowUseCase

    @Binds
    abstract fun bindGetUserDeckUseCase(
        getUserDeckUseCase: GetUserDeckUseCaseImpl,
    ): GetUserDeckUseCase

    @Binds
    abstract fun bindGetUserDeckFlowUseCase(
        getUserDeckFlowUseCase: GetUserDeckFlowUseCaseImpl,
    ): GetUserDeckFlowUseCase

    @Binds
    abstract fun bindCreateUserDeckUseCase(
        createUserDeckUseCaseImpl: CreateUserDeckUseCaseImpl,
    ): CreateUserDeckUseCase

    @Binds
    abstract fun bindAddCardsToDeckUseCase(
        addCardsToDeckUseCaseImpl: AddCardsToDeckUseCaseImpl,
    ): AddCardsToDeckUseCase

    @Binds
    abstract fun bindAddCardsToSideDeckUseCase(
        addCardsToSideDeckUseCaseImpl: AddCardsToSideDeckUseCaseImpl,
    ): AddCardsToSideDeckUseCase

    @Binds
    abstract fun bindRemoveCardsFromDeckUseCase(
        removeCardsFromDeckUseCase: RemoveCardsFromDeckUseCaseImpl,
    ): RemoveCardsFromDeckUseCase

    @Binds
    abstract fun bindRemoveCardsFromSideDeckUseCase(
        removeCardsFromSideDeckUseCase: RemoveCardsFromSideDeckUseCaseImpl,
    ): RemoveCardsFromSideDeckUseCase

    @Binds
    abstract fun bindMoveCardsFromSideDeckUseCase(
        moveCardsFromDeckUseCase: MoveCardsFromSideDeckUseCaseImpl,
    ): MoveCardsFromSideDeckUseCase

    @Binds
    abstract fun bindMoveCardsToSideDeckUseCase(
        moveCardsToDeckUseCase: MoveCardsToSideDeckUseCaseImpl,
    ): MoveCardsToSideDeckUseCase

    @Binds
    abstract fun bindDeleteUserDeckUseCase(
        deleteDeckUseCase: DeleteUserDeckUseCaseImpl,
    ): DeleteUserDeckUseCase

    @Binds
    abstract fun bindTurnCardFromRecommendedUseCase(
        turnCardIntoRecommendedUseCase: TurnCardFromRecommendedUseCaseImpl,
    ): TurnCardFromRecommendedUseCase

    @Binds
    abstract fun bindTurnCardIntoRecommendedUseCase(
        turnCardIntoRecommendedUseCase: TurnCardIntoRecommendedUseCaseImpl,
    ): TurnCardIntoRecommendedUseCase

    @Binds
    abstract fun bindGetMainDecksWithCardUseCase(
        getMainDecksWithCardUseCase: GetMainDecksWithCardUseCaseImpl,
    ): GetMainDecksWithCardUseCase

    @Binds
    abstract fun bindGetExtraDecksWithCardUseCase(
        getExtraDecksWithCardUseCase: GetExtraDecksWithCardUseCaseImpl,
    ): GetExtraDecksWithCardUseCase

    @Binds
    abstract fun bindGetMainDecksWithRecCardUseCase(
        getMainDecksWithRecCardUseCase: GetMainDecksWithRecCardUseCaseImpl,
    ): GetMainDecksWithRecCardUseCase

    @Binds
    abstract fun bindGetExtraDecksWithRecCardUseCase(
        getExtraDecksWithRecCardUseCase: GetExtraDecksWithRecCardUseCaseImpl,
    ): GetExtraDecksWithRecCardUseCase

    @Binds
    abstract fun bindExportDeckUseCase(
        exportDeckUseCase: ExportDeckUseCaseImpl,
    ): ExportDeckUseCase

    @Binds
    abstract fun bindImportDeckUseCase(
        importDeckUseCase: ImportDeckUseCaseImpl,
    ): ImportDeckUseCase
}
