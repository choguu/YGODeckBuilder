package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toBasicDataEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetMainDecksWithRecCardUseCase
import javax.inject.Inject

class GetMainDecksWithRecCardUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : GetMainDecksWithRecCardUseCase {

    override suspend fun invoke(cardId: Long): List<DeckBasicData> {
        val deckDbData = deckInfoDatabaseRepository.getMainDecksContainingRecommendedCard(cardId)
        return deckDbData.map { deck ->
            deck.toBasicDataEntity()
        }
    }
}
