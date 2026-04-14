package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.database.entities.toBasicDataEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.GetExtraDecksWithRecCardUseCase
import javax.inject.Inject

class GetExtraDecksWithRecCardUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : GetExtraDecksWithRecCardUseCase {

    override suspend fun invoke(cardId: Long): List<DeckBasicData> {
        val deckDbData = deckInfoDatabaseRepository.getExtraDecksContainingRecommendedCard(cardId)

        return deckDbData.map { deck ->
            deck.toBasicDataEntity()
        }
    }
}
