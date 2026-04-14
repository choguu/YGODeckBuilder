package com.example.ygodeckbuilder.deckinfo.usecases

import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData

interface ExportDeckUseCase {

    operator fun invoke(deck: DeckBasicData): String
}