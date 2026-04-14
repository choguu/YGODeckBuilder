package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toBasicDataEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetMainDecksWithCardUseCase
import javax.inject.Inject

class GetMainDecksWithCardUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : GetMainDecksWithCardUseCase {

    override suspend fun invoke(cardId: Long): List<DeckBasicData> {
        val deckDbData = deckInfoDatabaseRepository.getMainDecksContainingCard(cardId)

        return deckDbData.map { deck ->
            deck.toBasicDataEntity()
        }
    }
}
