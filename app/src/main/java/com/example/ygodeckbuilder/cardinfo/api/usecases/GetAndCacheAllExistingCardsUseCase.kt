package com.example.ygodeckbuilder.cardinfo.api.usecases

import com.example.ygodeckbuilder.cardinfo.entities.CardData

interface GetAndCacheAllExistingCardsUseCase {

    suspend operator fun invoke(): List<CardData>
}
