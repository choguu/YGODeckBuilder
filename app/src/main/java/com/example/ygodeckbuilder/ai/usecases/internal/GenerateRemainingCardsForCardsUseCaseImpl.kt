package com.example.ygodeckbuilder.ai.usecases.internal

import android.util.Log
import com.example.ygodeckbuilder.ai.usecases.GenerateRemainingCardsForCardsUseCase
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.content
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.isActive
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class GenerateRemainingCardsForCardsUseCaseImpl @Inject constructor(
    private val getCardDataUseCase: GetCardDataUseCase,
) : GenerateRemainingCardsForCardsUseCase {

    override suspend fun invoke(deck: DeckData): Flow<SuggestionEvent> = flow {
        emit(SuggestionEvent.Loading)

        val text = try {
            generateText(getPrompt(deck))
        } catch (e: Exception) {
            emit(SuggestionEvent.Error(e))
            return@flow
        }

        if (text.isNullOrBlank()) {
            emit(SuggestionEvent.Error(IllegalStateException("AI returned empty response")))
            return@flow
        }

        val names = text.split(',')
            .map { it.trim().trim('"') }
            .filter { it.isNotBlank() }

        var count = 0
        for (name in names) {
            // Ensure we stop processing if the user cancels the coroutine (navigates away)
            if (!currentCoroutineContext().isActive) throw CancellationException()

            runCatching { getCardDataUseCase(name) }
                .onSuccess { card ->
                    if (card != null) {
                        count++
                        emit(SuggestionEvent.CardResolved(card))
                    }
                }
                .onFailure {
                    Log.w("DOGU", "Failed to resolve card: $name", it)
                }
        }
        emit(SuggestionEvent.Completed(count))
    }.flowOn(Dispatchers.IO)

    private suspend fun generateText(prompt: String): String? {
        val model: GenerativeModel = Firebase.ai(backend = GenerativeBackend.vertexAI())
            .generativeModel("gemini-2.5-flash")

        var currentDelay = 1000L
        val maxRetries = 3

        repeat(maxRetries) { attempt ->
            try {
                val response = model.generateContent(
                    content { text(prompt) }
                )
                return response.text
            } catch (e: Exception) {
                if (e is ServerException || e.message?.contains("overloaded", ignoreCase = true) == true) {
                    if (attempt == maxRetries - 1) {
                        Log.e("DOGU", "Max retries reached for AI request", e)
                        throw e
                    }
                    Log.w(
                        "DOGU",
                        "AI Overloaded. Retrying in $currentDelay ms (Attempt ${attempt + 1})"
                    )
                    delay(currentDelay)
                    currentDelay *= 2
                } else {
                    Log.e("DOGU", "Non-retriable AI error", e)
                    throw e
                }
            }
        }
        return null
    }

    private fun getPrompt(deck: DeckData): String {
        val mainDeckCardNames = deck.mainDeckCards.joinToString(",") { it.cardData.name }
        val extraDeckCardNames = deck.extraDeckCards.joinToString(",") { it.cardData.name }

        return buildString {
            appendLine("You are a Yu-Gi-Oh! deckbuilding assistant. Use only real printed cards. If unsure or illegal, omit.")
            appendLine("Make sure that Main Deck size after fill is >= 40 and <= 60, and Extra Deck is <= 15.")
            appendLine("Copy limits per banlist; do not exceed when combined with current deck.")
            appendLine("Avoid off-plan tech unless clearly beneficial.")
            appendLine("If there is an established theme within the existing cards, try to align new cards with it.")
            appendLine("Return ONLY additional card names, comma-separated. No commentary, counts, or quotes.")
            appendLine("If nothing valid improves the deck, return an empty string.")
            appendLine()
            appendLine("Current Main Deck: $mainDeckCardNames")
            appendLine("Current Extra Deck: $extraDeckCardNames")
            appendLine()
            appendLine("Self-check (do not print):")
            appendLine("1) All names exist and legal.")
            appendLine("2) Respect copy limits with existing cards.")
            appendLine("3) Sizes achievable: Main 40–60, Extra ≤15. Do your best to give as many card names as can fit.")
            appendLine("4) Output format: Name1,Name2,...NameN single line, no trailing comma.")
        }
    }
}

sealed interface SuggestionEvent {
    object Loading : SuggestionEvent
    data class CardResolved(val card: CardData) : SuggestionEvent
    data class Completed(val total: Int) : SuggestionEvent
    data class Error(val throwable: Throwable) : SuggestionEvent
}
