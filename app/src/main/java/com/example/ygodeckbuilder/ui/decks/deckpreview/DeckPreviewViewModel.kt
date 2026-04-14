package com.example.ygodeckbuilder.ui.decks.deckpreview

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ai.usecases.GenerateRemainingCardsForCardsUseCase
import com.example.ygodeckbuilder.ai.usecases.internal.SuggestionEvent
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.usecases.AddUserCardUseCase
import com.example.ygodeckbuilder.cardinfo.usecases.SortCardsUseCase
import com.example.ygodeckbuilder.deckinfo.database.entities.toBasicDataEntity
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.deckinfo.entities.DeckType
import com.example.ygodeckbuilder.deckinfo.usecases.AddCardsToDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.ExportDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.GetUserDeckFlowUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.MoveCardsFromSideDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.MoveCardsToSideDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.RemoveCardsFromDeckUseCase
import com.example.ygodeckbuilder.deckinfo.usecases.RemoveCardsFromSideDeckUseCase
import com.example.ygodeckbuilder.generation.usecases.AddGenerationDurationToAverageUseCase
import com.example.ygodeckbuilder.generation.usecases.GetAverageGenerationDurationUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.CardsScreen
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class DeckPreviewState {

    data object Loading : DeckPreviewState()

    data class Ready(
        val deck: DeckData,
        val sortedMainDeck: List<DeckCard>,
        val sortedExtraDeck: List<DeckCard>,
        val sortedSideDeck: List<DeckCard>,
        val newCards: List<CardData>,
        val newMainDeckCardIndices: List<Int>,
        val newExtraDeckCardIndices: List<Int>,
        val cardsAddedOverlayVisible: Boolean,
        val selectedCard: DeckCard?,
        val selectedCardDeckType: DeckType?,
        val areCardsGenerating: Boolean,
        val generationProgress: Float,
        val estimatedGenerationDuration: Long,
        val autofillDialogVisible: Boolean,
        val deckPriceDialogVisible: Boolean,
        val exportDialogVisible: Boolean,
        val removeCardDialogVisible: Boolean,
        val addCardDialogVisible: Boolean,
        val priceOptions: List<DeckPriceOption>,
    ) : DeckPreviewState()

}

fun DeckPreviewState.asReadyState() = this as? DeckPreviewState.Ready

sealed class DeckPreviewAction

@HiltViewModel
class DeckPreviewViewModel @Inject constructor(
    private val addUserCardUseCase: AddUserCardUseCase,
    private val addCardsToDeckUseCase: AddCardsToDeckUseCase,
    private val exportDeckUseCase: ExportDeckUseCase,
    private val generateRemainingCardsForCardsUseCase: GenerateRemainingCardsForCardsUseCase,
    private val getAverageGenerationDurationUseCase: GetAverageGenerationDurationUseCase,
    private val addGenerationDurationToAverageUseCase: AddGenerationDurationToAverageUseCase,
    private val getUserDeckFlowUseCase: GetUserDeckFlowUseCase,
    private val moveCardsFromSideDeckUseCase: MoveCardsFromSideDeckUseCase,
    private val moveCardsToSideDeckUseCase: MoveCardsToSideDeckUseCase,
    private val removeCardsFromDeckUseCase: RemoveCardsFromDeckUseCase,
    private val removeCardsFromSideDeckUseCase: RemoveCardsFromSideDeckUseCase,
    private val sortCardsUseCase: SortCardsUseCase,
    private val navigationManager: NavigationManager,
    private val savedStateHandle: SavedStateHandle,
) : YugiohViewModel<DeckPreviewState, DeckPreviewAction>(
    initialState = DeckPreviewState.Loading
) {

    override fun onInitialState() {
        viewModelScope.launch {
            val deckId =
                savedStateHandle.get<String>(DecksScreen.DeckPreview.DECK_ID_ARG)?.toLongOrNull()

            deckId?.let {
                observeDeckData(deckId = it)
            } ?: navigateBack()
        }
    }

    private suspend fun observeDeckData(deckId: Long) {
        getUserDeckFlowUseCase(deckId = deckId).distinctUntilChanged().collectLatest { deck ->
            deck?.let {
                when (vmState) {
                    DeckPreviewState.Loading ->
                        vmState = DeckPreviewState.Ready(
                            deck = deck,
                            sortedMainDeck = sortCardsUseCase(deck.mainDeckCards, false),
                            sortedExtraDeck = sortCardsUseCase(deck.extraDeckCards, false),
                            sortedSideDeck = sortCardsUseCase(deck.sideDeckCards, false),
                            newCards = emptyList(),
                            newMainDeckCardIndices = emptyList(),
                            newExtraDeckCardIndices = emptyList(),
                            cardsAddedOverlayVisible = false,
                            selectedCard = null,
                            selectedCardDeckType = null,
                            areCardsGenerating = false,
                            generationProgress = 0f,
                            estimatedGenerationDuration = getAverageGenerationDurationUseCase(),
                            autofillDialogVisible = false,
                            deckPriceDialogVisible = false,
                            exportDialogVisible = false,
                            removeCardDialogVisible = false,
                            addCardDialogVisible = false,
                            priceOptions = listOf(
                                DeckPriceOption.TCGPlayer(price = deck.deckPrice.tcgplayerPrice),
                                DeckPriceOption.CoolStuffInc(price = deck.deckPrice.coolstuffincPrice),
                                DeckPriceOption.CardMarket(price = deck.deckPrice.cardmarketPrice),
                            ),
                        )

                    is DeckPreviewState.Ready ->
                        vmState = vmState.copy(
                            deck = deck,
                            sortedMainDeck = sortCardsUseCase(deck.mainDeckCards, false),
                            sortedExtraDeck = sortCardsUseCase(deck.extraDeckCards, false),
                            sortedSideDeck = sortCardsUseCase(deck.sideDeckCards, false),
                        )
                }
            }
        }
    }

    fun onBackClicked() {
        when {
            vmState.asReadyState()?.areCardsGenerating == true -> return

            vmState.asReadyState()?.selectedCard != null -> {
                vmState = vmState.copy(selectedCard = null)
            }

            else -> navigateBack()
        }
    }

    fun onExportIconClicked() = vmState.asReadyState()?.let { readyState ->
        vmState = vmState.copy(
            exportDialogVisible = true,
        )
    }

    fun onGenerateIconClicked() = vmState.asReadyState()?.let { readyState ->
        vmState = vmState.copy(
            autofillDialogVisible = true,
        )
    }

    fun onDeckPriceIconClicked() = vmState.asReadyState()?.let { readyState ->
        vmState = vmState.copy(
            deckPriceDialogVisible = true,
        )
    }

    fun onRemoveSelectedCardClicked() = vmState.asReadyState()?.let { readyState ->
        vmState = vmState.copy(
            removeCardDialogVisible = true,
        )
    }

    fun onAddRecommendedCardClicked() = vmState.asReadyState()?.let { readyState ->
        vmState = vmState.copy(
            addCardDialogVisible = true,
        )
    }

    fun onExportDialogConfirmed() = vmState.asReadyState()?.let { readyState ->
        exportDeckUseCase(readyState.deck.toBasicDataEntity())
        onDialogDismissed()
    }

    fun onAutofillDialogConfirmed() = vmState.asReadyState()?.let {
        generateRemainingCards()
        onDialogDismissed()
    }

    fun onRemoveCardDialogConfirmed() = vmState.asReadyState()?.let {
        removeSelectedCard()
        onDialogDismissed()
    }

    fun onAddCardDialogConfirmed() = vmState.asReadyState()?.let {
        addRecommendedCard()
        onDialogDismissed()
    }

    fun onDialogDismissed() = vmState.asReadyState()?.let {
        vmState = vmState.copy(
            autofillDialogVisible = false,
            deckPriceDialogVisible = false,
            exportDialogVisible = false,
            removeCardDialogVisible = false,
            addCardDialogVisible = false,
        )
    }

    @OptIn(FlowPreview::class)
    private fun generateRemainingCards() = vmState.asReadyState()?.let { readyState ->
        if (readyState.areCardsGenerating) return@let

        val generationStartTime = System.currentTimeMillis()
        val generatedCardsBuffer = mutableListOf<CardData>()

        vmState = vmState.copy(
            areCardsGenerating = true,
            generationProgress = 0.05f,
            newCards = emptyList(),
        )

        viewModelScope.launch {
            generateRemainingCardsForCardsUseCase(readyState.deck)
                .catch { throwable ->
                    vmState = vmState.copy(
                        areCardsGenerating = false,
                        generationProgress = 0f,
                    )
                }
                .onCompletion {
                    if (generatedCardsBuffer.isNotEmpty()) {
                        addCardsToDeckUseCase(
                            deck = readyState.deck,
                            cards = generatedCardsBuffer,
                        )
                        vmState = vmState.copy(
                            newCards = generatedCardsBuffer,
                            cardsAddedOverlayVisible = true,
                        )
                    }

                    vmState = vmState.copy(
                        areCardsGenerating = false,
                        generationProgress = 0f,
                    )

                    val timeElapsedMillis = System.currentTimeMillis() - generationStartTime
                    addGenerationDurationToAverageUseCase(durationMillis = timeElapsedMillis)
                }
                .collect { event ->
                    when (event) {
                        is SuggestionEvent.CardResolved -> {
                            generatedCardsBuffer.add(event.card)
                        }

                        SuggestionEvent.Loading -> {}

                        is SuggestionEvent.Completed -> {
                            vmState = vmState.copy(generationProgress = 1.0f)
                        }

                        is SuggestionEvent.Error -> {
                            // TODO(DOGU): add error message
                        }
                    }
                }
        }
    }

    fun onCardsAddedOverlayConfirmed() = vmState.asReadyState()?.let { readyState ->
        viewModelScope.launch {
            vmState = vmState.copy(
                cardsAddedOverlayVisible = false,
                newMainDeckCardIndices = getIndicesOfLastOccurrences(
                    deck = readyState.sortedMainDeck,
                    cards = readyState.newCards,
                ),
                newExtraDeckCardIndices = getIndicesOfLastOccurrences(
                    deck = readyState.sortedExtraDeck,
                    cards = readyState.newCards,
                ),
                newCards = emptyList(),
            )
        }
    }

    fun onCardClicked(card: DeckCard, cardIndex: Int, deckType: DeckType) =
        vmState.asReadyState()?.let { readyState ->
            vmState = vmState.copy(
                selectedCard = card,
                selectedCardDeckType = deckType,
            )

            when (deckType) {
                DeckType.MAIN -> {
                    vmState = vmState.copy(
                        newMainDeckCardIndices = readyState.newMainDeckCardIndices.minus(cardIndex)
                    )
                }

                DeckType.EXTRA -> {
                    vmState = vmState.copy(
                        newExtraDeckCardIndices = readyState.newExtraDeckCardIndices.minus(cardIndex)
                    )
                }

                DeckType.SIDE -> Unit
            }

        }

    fun onSelectedCardDismissed() {
        deselectCurrentCard()
    }

    fun onAddCardsToMainDeckClicked() = onAddCardsClicked(DeckType.MAIN)
    fun onAddCardsToExtraDeckClicked() = onAddCardsClicked(DeckType.EXTRA)
    fun onAddCardsToSideDeckClicked() = onAddCardsClicked(DeckType.SIDE)

    fun onAddCardsClicked(deckType: DeckType): Boolean {
        vmState.asReadyState()?.let { readyState ->
            val maxCardsToAdd = when (deckType) {
                DeckType.MAIN -> 60 - readyState.deck.mainDeckCards.size
                DeckType.EXTRA -> 15 - readyState.deck.extraDeckCards.size
                DeckType.SIDE -> 15 - readyState.deck.sideDeckCards.size
            }

            if (maxCardsToAdd <= 0) return false

            viewModelScope.launch {
                navigationManager.navigateTo(
                    destination = DecksScreen.AddCards(
                        deckId = readyState.deck.id,
                        deckType = deckType,
                        maxCards = maxCardsToAdd,
                    )
                )
            }

            return true
        }
        return false
    }

    fun onMoveSelectedCardFromSideDeckClicked() = vmState.asReadyState()?.let { readyState ->
        readyState.selectedCard?.let { card ->
            viewModelScope.launch {
                val successfullyMoved =
                    moveCardsFromSideDeckUseCase(readyState.deck, listOf(card))

                if (successfullyMoved) {
                    deselectCurrentCard()
                }
            }
        }
    }

    fun onMoveSelectedCardToSideDeckClicked() = vmState.asReadyState()?.let { readyState ->
        readyState.selectedCard?.let { card ->
            viewModelScope.launch {
                val successfullyMoved =
                    moveCardsToSideDeckUseCase(readyState.deck, listOf(card))

                if (successfullyMoved) {
                    deselectCurrentCard()
                }
            }
        }
    }

    private fun removeSelectedCard() = vmState.asReadyState()?.let { readyState ->
        readyState.selectedCard?.let { card ->
            viewModelScope.launch {
                if (readyState.selectedCardDeckType == DeckType.SIDE) {
                    removeCardsFromSideDeckUseCase(readyState.deck, listOf(card))
                } else {
                    removeCardsFromDeckUseCase(readyState.deck, listOf(card))
                }

                deselectCurrentCard()
            }
        }
    }

    private fun addRecommendedCard() = vmState.asReadyState()?.let { readyState ->
        readyState.selectedCard?.let { card ->
            if (!card.isRecommended) return@let

            viewModelScope.launch {
                addUserCardUseCase(card.cardData.id)

                deselectCurrentCard()
            }
        }
    }

    fun onCheckCardPricesClicked() = vmState.asReadyState()?.let { readyState ->
        readyState.selectedCard?.let { card ->
            viewModelScope.launch {
                navigationManager.navigateTo(
                    destination = CardsScreen.CardPrices(
                        cardId = card.cardData.id,
                    )
                )
            }
        }
    }

    private fun deselectCurrentCard() = vmState.asReadyState()?.let {
        vmState = vmState.copy(
            selectedCard = null,
            selectedCardDeckType = null,
        )
    }

    private fun navigateBack() {
        viewModelScope.launch {
            navigationManager.navigateBack()
        }
    }

    private fun getIndicesOfLastOccurrences(
        deck: List<DeckCard>,
        cards: List<CardData>
    ): List<Int> {
        val requiredCounts = cards.groupingBy { it.id }.eachCount()

        val deckIndicesById = deck
            .withIndex()
            .filter { requiredCounts.containsKey(it.value.cardData.id) }
            .groupBy(
                keySelector = { it.value.cardData.id },
                valueTransform = { it.index }
            )

        return requiredCounts.flatMap { (id, count) ->
            val foundIndices = deckIndicesById[id] ?: emptyList()
            foundIndices.takeLast(count)
        }.sorted()
    }
}


private fun DeckPreviewState.copy(
    deck: DeckData? = this.asReadyState()?.deck,
    sortedMainDeck: List<DeckCard>? = this.asReadyState()?.sortedMainDeck,
    sortedExtraDeck: List<DeckCard>? = this.asReadyState()?.sortedExtraDeck,
    sortedSideDeck: List<DeckCard>? = this.asReadyState()?.sortedSideDeck,
    newCards: List<CardData>? = this.asReadyState()?.newCards,
    newMainDeckCardIndices: List<Int>? = this.asReadyState()?.newMainDeckCardIndices,
    newExtraDeckCardIndices: List<Int>? = this.asReadyState()?.newExtraDeckCardIndices,
    cardsAddedOverlayVisible: Boolean? = this.asReadyState()?.cardsAddedOverlayVisible,
    selectedCard: DeckCard? = this.asReadyState()?.selectedCard,
    selectedCardDeckType: DeckType? = this.asReadyState()?.selectedCardDeckType,
    areCardsGenerating: Boolean? = this.asReadyState()?.areCardsGenerating,
    generationProgress: Float? = this.asReadyState()?.generationProgress,
    estimatedGenerationDuration: Long? = this.asReadyState()?.estimatedGenerationDuration,
    autofillDialogVisible: Boolean? = this.asReadyState()?.autofillDialogVisible,
    deckPriceDialogVisible: Boolean? = this.asReadyState()?.deckPriceDialogVisible,
    exportDialogVisible: Boolean? = this.asReadyState()?.exportDialogVisible,
    removeCardDialogVisible: Boolean? = this.asReadyState()?.removeCardDialogVisible,
    addCardDialogVisible: Boolean? = this.asReadyState()?.addCardDialogVisible,
    priceOptions: List<DeckPriceOption>? = this.asReadyState()?.priceOptions,
): DeckPreviewState = when (this) {
    DeckPreviewState.Loading -> DeckPreviewState.Loading

    is DeckPreviewState.Ready -> DeckPreviewState.Ready(
        deck = deck ?: this.deck,
        sortedMainDeck = sortedMainDeck ?: this.sortedMainDeck,
        sortedExtraDeck = sortedExtraDeck ?: this.sortedExtraDeck,
        sortedSideDeck = sortedSideDeck ?: this.sortedSideDeck,
        newCards = newCards ?: this.newCards,
        newMainDeckCardIndices = newMainDeckCardIndices ?: this.newMainDeckCardIndices,
        newExtraDeckCardIndices = newExtraDeckCardIndices ?: this.newExtraDeckCardIndices,
        cardsAddedOverlayVisible = cardsAddedOverlayVisible ?: this.cardsAddedOverlayVisible,
        selectedCard = selectedCard,
        selectedCardDeckType = selectedCardDeckType,
        areCardsGenerating = areCardsGenerating ?: this.areCardsGenerating,
        generationProgress = generationProgress ?: this.generationProgress,
        estimatedGenerationDuration =
            estimatedGenerationDuration ?: this.estimatedGenerationDuration,
        autofillDialogVisible = autofillDialogVisible ?: this.autofillDialogVisible,
        deckPriceDialogVisible = deckPriceDialogVisible ?: this.deckPriceDialogVisible,
        exportDialogVisible = exportDialogVisible ?: this.exportDialogVisible,
        removeCardDialogVisible = removeCardDialogVisible ?: this.removeCardDialogVisible,
        addCardDialogVisible = addCardDialogVisible ?: this.addCardDialogVisible,
        priceOptions = priceOptions ?: this.priceOptions,
    )
}


sealed class DeckPriceOption(
    val iconId: Int,
    val title: String,
    open val price: String,
) {
    data class TCGPlayer(
        override val price: String
    ) : DeckPriceOption(
        iconId = R.drawable.tcgplayer_logo,
        title = "TCG Player",
        price = price,
    )

    data class CoolStuffInc(
        override val price: String
    ) : DeckPriceOption(
        iconId = R.drawable.coolstuffinc_logo,
        title = "CoolStuffInc",
        price = price,
    )

    data class CardMarket(
        override val price: String
    ) : DeckPriceOption(
        iconId = R.drawable.cardmarket_logo,
        title = "Cardmarket",
        price = price,
    )
}
