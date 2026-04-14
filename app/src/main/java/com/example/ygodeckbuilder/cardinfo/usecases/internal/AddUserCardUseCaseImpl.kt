package com.example.ygodeckbuilder.cardinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.AddUserCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetExtraDecksWithRecCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetMainDecksWithRecCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.TurnCardFromRecommendedUseCase
import com.example.ygodeckbuilder.repository.UserCardsRepository
import javax.inject.Inject

class AddUserCardUseCaseImpl @Inject constructor(
    private val userCardsRepository: UserCardsRepository,
    private val getMainDecksWithRecCardUseCase: GetMainDecksWithRecCardUseCase,
    private val getExtraDecksWithRecCardUseCase: GetExtraDecksWithRecCardUseCase,
    private val turnCardFromRecommendedUseCase: TurnCardFromRecommendedUseCase,
) : AddUserCardUseCase {

    override suspend fun invoke(cardId: Long) {
        userCardsRepository.addUserCardId(cardId = cardId)

        getMainDecksWithRecCardUseCase(cardId).forEach { deck ->
            turnCardFromRecommendedUseCase(
                deck = deck,
                cardIds = listOf(cardId),
            )
        }

        getExtraDecksWithRecCardUseCase(cardId).forEach { deck ->
            val recommendedExtraDeckCard = deck.recommendedExtraDeckCardIds.firstOrNull {
                it == cardId
            }
            recommendedExtraDeckCard?.let { card ->
                turnCardFromRecommendedUseCase(
                    deck = deck,
                    cardIds = listOf(card),
                )
                return@forEach
            }
        }
    }
}
