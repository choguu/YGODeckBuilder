package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.deckinfo.database.entities.toDomainEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetAllUserDecksUseCase
import javax.inject.Inject

class GetAllUserDecksUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
    private val getCardDataUseCase: GetCardDataUseCase,
) : GetAllUserDecksUseCase {

    override suspend fun invoke(): List<DeckData> {
        val deckDbData = deckInfoDatabaseRepository.getAllDeckData()

        return deckDbData.map { deck ->
            deck.toDomainEntity(cardConverter = getCardDataUseCase::invoke)
        }
    }
}
