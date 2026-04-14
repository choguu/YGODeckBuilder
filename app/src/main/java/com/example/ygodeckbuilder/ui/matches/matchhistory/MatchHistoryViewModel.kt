package com.example.ygodeckbuilder.ui.matches.matchhistory

import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.matchinfo.entities.MatchData
import com.example.ygodeckbuilder.matchinfo.usecases.GetAllMatchDataFlowUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.DecksScreen
import com.example.ygodeckbuilder.navigation.screen.MatchesScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import javax.inject.Inject

data class MatchHistoryState(
    val isLoading: Boolean,
    val matchBannerDataList: List<MatchBannerData>,
)

data class MatchBannerData(
    val userDeckId: Long,
    val opponentDeckId: Long,
    val userThumbnailCard: CardData?,
    val opponentThumbnailCard: CardData?,
    val userDeckName: String,
    val opponentDeckName: String,
    val userScore: Int,
    val opponentScore: Int,
    val dateText: String,
)

sealed class MatchHistoryAction

@HiltViewModel
class MatchHistoryViewModel @Inject constructor(
    private val getAllMatchDataFlowUseCase: GetAllMatchDataFlowUseCase,
    private val navigationManager: NavigationManager,
) : YugiohViewModel<MatchHistoryState, MatchHistoryAction>(
    initialState = MatchHistoryState(
        isLoading = true,
        matchBannerDataList = emptyList(),
    )
) {
    override fun onInitialState() {
        viewModelScope.launch {
            getAllMatchDataFlowUseCase().distinctUntilChanged().collectLatest { matches ->
                vmState = vmState.copy(
                    isLoading = false,
                    matchBannerDataList = matches.sortedByDescending {
                        it.date
                    }.mapNotNull { match ->
                        match.toMatchBannerData()
                    },
                )
            }
        }
    }

    private fun MatchData.toMatchBannerData(): MatchBannerData? {
        if (userDeck == null || opponentDeck == null) return null

        val userThumbnailCard: CardData? =
            (userDeck.mainDeckCards + userDeck.extraDeckCards).maxByOrNull {
                it.cardData.attackPoints ?: -1
            }?.cardData

        val opponentThumbnailCard: CardData? =
            (opponentDeck.mainDeckCards + opponentDeck.extraDeckCards)
                .maxByOrNull {
                    it.cardData.attackPoints ?: -1
                }?.cardData

        return MatchBannerData(
            userDeckId = userDeck.id,
            opponentDeckId = opponentDeck.id,
            userThumbnailCard = userThumbnailCard,
            opponentThumbnailCard = opponentThumbnailCard,
            userDeckName = userDeck.name,
            opponentDeckName = opponentDeck.name,
            userScore = userScore,
            opponentScore = opponentScore,
            dateText = date.toReadableString(),
        )
    }

    fun onDeckClicked(deckId: Long) = viewModelScope.launch {
        navigationManager.navigateTo(
            destination = DecksScreen.DeckPreview(
                deckId = deckId,
            ),
        )
    }

    fun onCreateMatchClicked() = viewModelScope.launch {
        navigationManager.navigateTo(destination = MatchesScreen.CreateMatch)
    }

    fun onBackButtonClicked() {
        viewModelScope.launch {
            navigationManager.navigateBack()
        }
    }
}

private fun Date.toReadableString(): String {
    val dayFormat = SimpleDateFormat("EEEE, MMMM d", Locale.getDefault())
    val yearFormat = SimpleDateFormat("yyyy", Locale.getDefault())

    val day =
        Calendar.getInstance().apply { time = this@toReadableString }.get(Calendar.DAY_OF_MONTH)
    val suffix = when {
        day in 11..13 -> "th"
        day % 10 == 1 -> "st"
        day % 10 == 2 -> "nd"
        day % 10 == 3 -> "rd"
        else -> "th"
    }

    return "${dayFormat.format(this)}$suffix ${yearFormat.format(this)}"
}