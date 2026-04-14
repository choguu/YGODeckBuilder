package com.example.ygodeckbuilder.cardinfo.usecases.internal

import android.net.Uri
import com.example.ygodeckbuilder.cardinfo.api.entities.toDomainEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.toDbEntity
import com.example.ygodeckbuilder.cardinfo.database.entities.toDomain
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoDatabaseRepository
import com.example.ygodeckbuilder.cardinfo.repositories.CardInfoRemoteRepository
import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.image.usecases.GetCardNamesFromImageUseCase
import javax.inject.Inject

class GetCardDataUseCaseImpl @Inject constructor(
    private val getCardNamesFromImageUseCase: GetCardNamesFromImageUseCase,
    private val cardInfoDatabaseRepository: CardInfoDatabaseRepository,
    private val cardInfoRemoteRepository: CardInfoRemoteRepository,
) : GetCardDataUseCase {

    override suspend fun invoke(cardId: Long): CardData? = getCardDataById(cardId = cardId)

    override suspend fun invoke(cardName: String): CardData? = getCardDataByName(cardName = cardName)

    override suspend fun invoke(imageUri: Uri): CardData? {
        val cardNames = getCardNamesFromImageUseCase(imageUri = imageUri)

        cardNames?.forEach { cardName ->
            getCardDataByName(cardName = cardName)?.let { card ->
                return card
            }
        }

        return null
    }

    private suspend fun getCardDataById(cardId: Long): CardData? {
        cardInfoDatabaseRepository.getCardDetails(cardId = cardId)?.let {
            return it.toDomain()
        }

        val remoteCard = cardInfoRemoteRepository.getCardInfo(
            cardId = cardId
        ).firstOrNull() ?: return null

        val cardData = remoteCard.toDomainEntity()

        cardInfoDatabaseRepository.insertCard(cardData.toDbEntity())

        return cardData
    }

    private suspend fun getCardDataByName(cardName: String): CardData? {
        cardInfoDatabaseRepository.getCardDetails(cardName)?.let {
            return it.toDomain()
        }

        val remoteCard = cardInfoRemoteRepository.getCardInfo(
            cardName = cardName
        ).firstOrNull() ?: return null


        val cardData = remoteCard.toDomainEntity()

        cardInfoDatabaseRepository.insertCard(cardData.toDbEntity())

        return cardData
    }
}