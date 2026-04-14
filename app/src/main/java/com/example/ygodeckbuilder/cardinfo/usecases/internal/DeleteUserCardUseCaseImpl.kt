package com.example.ygodeckbuilder.cardinfo.usecases.internal

import com.example.ygodeckbuilder.cardinfo.usecases.DeleteUserCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetExtraDecksWithCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetMainDecksWithCardUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.TurnCardIntoRecommendedUseCase
import com.example.ygodeckbuilder.repository.UserCardsRepository
import javax.inject.Inject

class DeleteUserCardUseCaseImpl @Inject constructor(
    private val userCardsRepository: UserCardsRepository,
    private val getMainDecksWithCardUseCase: GetMainDecksWithCardUseCase,
    private val getExtraDecksWithCardUseCase: GetExtraDecksWithCardUseCase,
    private val turnCardIntoRecommendedUseCase: TurnCardIntoRecommendedUseCase,
) : DeleteUserCardUseCase {

    override suspend fun invoke(cardId: Long) {
        userCardsRepository.deleteUserCardId(cardId = cardId)

        val cardsRemaining = userCardsRepository.getUserCardIds().count { it == cardId }

        getMainDecksWithCardUseCase(cardId).forEach { deck ->
            val existingMainDeckCards = deck.mainDeckCardIds.filter { it == cardId }

            if (existingMainDeckCards.size > cardsRemaining) {
                turnCardIntoRecommendedUseCase(
                    deck = deck,
                    cardIds = existingMainDeckCards.take(
                        existingMainDeckCards.size - cardsRemaining
                    ),
                )
            }
        }

        getExtraDecksWithCardUseCase(cardId).forEach { deck ->
            val existingExtraDeckCards = deck.extraDeckCardIds.filter { it == cardId }

            if (existingExtraDeckCards.size > cardsRemaining) {
                turnCardIntoRecommendedUseCase(
                    deck = deck,
                    cardIds = existingExtraDeckCards.take(
                        existingExtraDeckCards.size - cardsRemaining
                    ),
                )
            }
        }
    }
}
