package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toBasicDataEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetExtraDecksWithCardUseCase
import javax.inject.Inject

class GetExtraDecksWithCardUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : GetExtraDecksWithCardUseCase {

    override suspend fun invoke(cardId: Long): List<DeckBasicData> {
        val deckDbData = deckInfoDatabaseRepository.getExtraDecksContainingCard(cardId)

        return deckDbData.map { deck ->
            deck.toBasicDataEntity()
        }
    }
}
