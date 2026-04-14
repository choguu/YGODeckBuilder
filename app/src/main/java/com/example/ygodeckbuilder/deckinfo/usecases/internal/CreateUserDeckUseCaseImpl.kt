package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.CreateUserDeckUseCase
import javax.inject.Inject

class CreateUserDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : CreateUserDeckUseCase {

    override suspend fun invoke(
        deckName: String,
        isOpponentDeck: Boolean,
    ): DeckData {
        val deck = deckInfoDatabaseRepository.createNewDeckData(deckName, isOpponentDeck)

        return DeckData(
            id = deck.id,
            name = deck.name,
            coverImage = deck.coverImage,
            mainDeckCards = emptyList(),
            extraDeckCards = emptyList(),
            sideDeckCards = emptyList(),
            isOpponentDeck = isOpponentDeck,
        )
    }
}
