package com.example.ygodeckbuilder.ui.cards.cardprices

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.usecases.GetCardDataUseCase
import com.example.ygodeckbuilder.navigation.NavigationManager
import com.example.ygodeckbuilder.navigation.screen.CardsScreen
import com.example.ygodeckbuilder.ui.YugiohViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class CardPricesState {

    data object Loading : CardPricesState()

    data class Ready(
        val card: CardData,
        val buyingOptions: List<BuyingOption>,
        val isInfoDialogVisible: Boolean,
    ) : CardPricesState()
}

fun CardPricesState.asReadyState() = (this as? CardPricesState.Ready)

sealed class CardPricesAction {

    data class OpenBrowserWithUrl(val url: String): CardPricesAction()
}

@HiltViewModel
class CardPricesViewModel @Inject constructor(
    private val getCardDataUseCase: GetCardDataUseCase,
    private val navigationManager: NavigationManager,
    private val savedStateHandle: SavedStateHandle,
) : YugiohViewModel<CardPricesState, CardPricesAction>(
    initialState = CardPricesState.Loading
) {

    override fun onInitialState() {
        viewModelScope.launch {
            val cardId =
                savedStateHandle.get<String>(CardsScreen.CardPrices.CARD_ID_ARG)?.toLongOrNull()

            cardId?.let {
                getCardDataUseCase(it)?.let { card ->
                    val prices = card.cardPrices?.firstOrNull()

                    if (prices == null) {
                        navigateBack()
                        return@let
                    }

                    vmState = CardPricesState.Ready(
                        card = card,
                        buyingOptions = listOf(
                            BuyingOption.TCGPlayer(price = prices.tcgplayerPrice),
                            BuyingOption.CoolStuffInc(price = prices.coolstuffincPrice),
                            BuyingOption.CardMarket(price = prices.cardmarketPrice),
                        ),
                        isInfoDialogVisible = false,
                    )
                }
            } ?: navigateBack()
        }
    }

    fun onBuyingOptionClicked(index: Int) = vmState.asReadyState()?.let { readyState ->
        val buyingOption = readyState.buyingOptions.getOrNull(index) ?: return@let

        val url = buyingOption.url + readyState.card.name

        sendAction(action = CardPricesAction.OpenBrowserWithUrl(url))
    }

    fun onBackClicked() {
        navigateBack()
    }

    fun onMoreInfoClicked() {
        vmState = vmState.copy(isInfoDialogVisible = true)
    }

    fun onMoreInfoDialogDismissed() {
        vmState = vmState.copy(isInfoDialogVisible = false)
    }

    private fun navigateBack() {
        viewModelScope.launch {
            navigationManager.navigateBack()
        }
    }
}

private fun CardPricesState.copy(
    card: CardData? = this.asReadyState()?.card,
    buyingOptions: List<BuyingOption>? = this.asReadyState()?.buyingOptions,
    isInfoDialogVisible: Boolean? = this.asReadyState()?.isInfoDialogVisible,
): CardPricesState = when (this) {
    CardPricesState.Loading -> CardPricesState.Loading

    is CardPricesState.Ready -> CardPricesState.Ready(
        card = card ?: this.card,
        buyingOptions = buyingOptions ?: this.buyingOptions,
        isInfoDialogVisible = isInfoDialogVisible ?: this.isInfoDialogVisible,
    )
}

sealed class BuyingOption(
    val iconId: Int,
    val title: String,
    val url: String,
    open val price: String,
) {
    data class TCGPlayer(
        override val price: String
    ) : BuyingOption(
        iconId = R.drawable.tcgplayer_logo,
        title = "TCG Player",
        url = "https://www.tcgplayer.com/search/yugioh/product?productLineName=yugioh&q=",
        price = price,
    )

    data class CoolStuffInc(
        override val price: String
    ) : BuyingOption(
        iconId = R.drawable.coolstuffinc_logo,
        title = "CoolStuffInc",
        url = "https://www.coolstuffinc.com/main_search.php?pa=searchOnName&page=1&resultsPerPage=25&q=",
        price = price,
    )

    data class CardMarket(
        override val price: String
    ) : BuyingOption(
        iconId = R.drawable.cardmarket_logo,
        title = "Cardmarket",
        url = "https://www.cardmarket.com/en/YuGiOh/Products/Search?category=-1&searchString=",
        price = price,
    )
}
