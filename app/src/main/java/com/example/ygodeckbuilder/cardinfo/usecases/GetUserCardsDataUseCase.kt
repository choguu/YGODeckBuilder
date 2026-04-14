package com.example.ygodeckbuilder.cardinfo.usecases

import com.example.ygodeckbuilder.cardinfo.entities.CardData

interface GetUserCardsDataUseCase {

    suspend operator fun invoke(): List<CardData>
}