package com.example.ygodeckbuilder.deckinfo.usecases.internal

import com.example.ygodeckbuilder.deckinfo.DeckCodeSerializer
import com.example.ygodeckbuilder.deckinfo.database.entities.toBasicDataEntity
import com.example.ygodeckbuilder.deckinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.repositories.DeckInfoDatabaseRepository
import com.example.ygodeckbuilder.deckinfo.usecases.CreateUserDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.ImportDeckUseCase
import com.example.ygodeckbuilder.repository.UserCardsRepository
import javax.inject.Inject

class ImportDeckUseCaseImpl @Inject constructor(
    private val getUserDeckUseCase: GetUserDeckUseCase,
    private val userCardsRepository: UserCardsRepository,
    private val createUserDeckUseCase: CreateUserDeckUseCase,
    private val deckInfoDatabaseRepository: DeckInfoDatabaseRepository,
) : ImportDeckUseCase {

    override suspend fun invoke(
        deckName: String,
        deckCode: String,
        isOpponentDeck: Boolean,
    ): DeckData? {
        val decodedDeck = DeckCodeSerializer.decode(deckCode) ?: return null

        val newDeck = createUserDeckUseCase(deckName, isOpponentDeck)

        val availableUserCards = userCardsRepository.getUserCardIds().toMutableList()

        val (mainIds, recMainIds) = distributeCards(
            importedIds = decodedDeck.mainDeckCardIds,
            availablePool = availableUserCards
        )

        val (extraIds, recExtraIds) = distributeCards(
            importedIds = decodedDeck.extraDeckCardIds,
            availablePool = availableUserCards
        )

        val updatedDeck = newDeck.toBasicDataEntity().copy(
            mainDeckCardIds = mainIds,
            recommendedMainDeckCardIds = recMainIds,
            extraDeckCardIds = extraIds,
            recommendedExtraDeckCardIds = recExtraIds,
            sideDeckCardIds = decodedDeck.sideDeckCardIds,
        )

        deckInfoDatabaseRepository.updateDeckData(updatedDeck.toDbEntity())

        return getUserDeckUseCase(newDeck.id)
    }

    private fun distributeCards(
        importedIds: List<Long>,
        availablePool: MutableList<Long>
    ): Pair<List<Long>, List<Long>> {
        val owned = mutableListOf<Long>()
        val recommended = mutableListOf<Long>()

        importedIds.forEach { id ->
            if (availablePool.remove(id)) {
                owned.add(id)
            } else {
                recommended.add(id)
            }
        }
        return Pair(owned, recommended)
    }
}
