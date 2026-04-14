package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.deckinfo.database.entities.toDomainEntity
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckUseCase
import javax.inject.Inject

class GetUserDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
    private val getCardDataUseCase: GetCardDataUseCase,
) : GetUserDeckUseCase {

    override suspend fun invoke(deckId: Long) =
        deckInfoDatabaseRepository.getDeckData(deckId = deckId)
            ?.toDomainEntity(cardConverter = getCardDataUseCase::invoke)

}
