package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.DeleteUserDeckUseCase
import javax.inject.Inject

class DeleteUserDeckUseCaseImpl @Inject constructor(
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : DeleteUserDeckUseCase {

    override suspend fun invoke(deckId: Long): Boolean {
        val deckData = deckInfoDatabaseRepository.getDeckData(deckId = deckId)

        deckData?.let { it ->
            deckInfoDatabaseRepository.deleteDeck(deckData = it)
            return true
        }

        return false
    }
}