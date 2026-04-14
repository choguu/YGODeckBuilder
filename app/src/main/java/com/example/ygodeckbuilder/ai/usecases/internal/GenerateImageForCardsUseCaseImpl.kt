package com.example.ygodeckbuilder.ai.usecases.internal

import com.example.ygodeckbuilder.ai.entities.OpenAIImageRequest
import com.example.ygodeckbuilder.ai.repository.internal.OpenAIApiRepositoryImpl
import com.example.ygodeckbuilder.ai.usecases.GenerateImageForCardsUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import javax.inject.Inject

class GenerateImageForCardsUseCaseImpl @Inject constructor(
    private val openAIApiRepositoryImpl: OpenAIApiRepositoryImpl,
) : GenerateImageForCardsUseCase {

    override suspend fun invoke(cards: List<CardData>): String? {
        val request = OpenAIImageRequest(
            prompt = getPrompt(cards)
        )

        return openAIApiRepositoryImpl.generateImage(request)?.data?.first()?.url
    }

    private fun getPrompt(cards: List<CardData>): String {
        val cardImageNames = cards.joinToString(separator = "\n") { it.name }
        return "Generate $IMAGE_COUNT cover image $IMAGE_SIZE for a deck that contains following cards:\n$cardImageNames"
    }

    companion object {
        private const val IMAGE_COUNT = 1
        private const val IMAGE_SIZE = "1024x512"
    }
}
