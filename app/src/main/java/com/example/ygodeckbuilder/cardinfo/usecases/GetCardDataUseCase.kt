package com.example.ygodeckbuilder.cardinfo.usecases

import android.net.Uri
import com.example.ygodeckbuilder.cardinfo.entities.CardData

interface GetCardDataUseCase {

    suspend operator fun invoke(cardId: Long): CardData?

    suspend operator fun invoke(cardName: String): CardData?

    suspend operator fun invoke(imageUri: Uri): CardData?
}