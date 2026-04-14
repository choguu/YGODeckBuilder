package com.example.ygodeckbuilder.ai.usecases

import com.example.ygodeckbuilder.cardinfo.entities.CardData

interface GenerateImageForCardsUseCase {

    suspend operator fun invoke(cards: List<CardData>): String?
}