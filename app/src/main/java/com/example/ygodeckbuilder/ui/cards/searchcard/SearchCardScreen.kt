package com.example.ygodeckbuilder.ui.cards.searchcard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.ui.cards.cardcollection.CardFilters
import com.example.ygodeckbuilder.ui.cards.cardcollection.FilterSidePanel
import com.example.ygodeckbuilder.ui.cards.components.FullScreenYugiohCard
import com.example.ygodeckbuilder.ui.decks.addcards.CardRow
import com.example.ygodeckbuilder.ui.decks.deckpreview.LoadingOverlay
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray300
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter

@Composable
fun SearchCardScreen(viewModel: SearchCardViewModel) {
    val viewState = viewModel.vmState

    if (viewState.isLoading) {
        LoadingOverlay(
            text = stringResource(R.string.loading),
            generationProgress = 0.5f,
        )
    } else {
        SearchCardScreenContent(
            searchQuery = viewState.activeFilters.nameQuery,
            cards = viewState.cardStates,
            selectedCard = viewState.selectedCard,
            onSearchQueryChanged = viewModel::onSearchQueryChanged,
            onApplyFilterClicked = viewModel::onApplyFilterClicked,
            onCardClicked = viewModel::onCardClicked,
            onCardInfoClicked = viewModel::onCardInfoClicked,
            onSelectedCardDismissed = viewModel::onSelectedCardDismissed,
            onBackClicked = viewModel::onBackClicked,
            onLoadMore = viewModel::onLoadMore,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchCardScreenContent(
    searchQuery: String,
    cards: List<CardData>,
    selectedCard: CardData?,
    onSearchQueryChanged: (String) -> Unit,
    onApplyFilterClicked: (CardFilters) -> Unit,
    onCardClicked: (CardData) -> Unit,
    onCardInfoClicked: (Long) -> Unit,
    onSelectedCardDismissed: () -> Unit,
    onBackClicked: () -> Unit,
    onLoadMore: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    var filterPanelOpen by rememberSaveable { mutableStateOf(false) }
    val listState = rememberLazyListState()

    LaunchedEffect(listState) {
        snapshotFlow {
            val lastVisible = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            val total = listState.layoutInfo.totalItemsCount
            lastVisible >= total - 10 && total > 0
        }
            .distinctUntilChanged()
            .filter { it }
            .collect { onLoadMore() }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(5.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 5.dp),
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_left),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.noRippleClickable { onBackClicked() },
                )
                Text(
                    text = stringResource(R.string.search_card_title),
                    color = Color.White,
                    fontSize = 35.sp,
                    fontFamily = MatrixBook,
                )
                Icon(
                    painter = painterResource(id = R.drawable.ic_left),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.noRippleClickable { }.alpha(0f),
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 5.dp),
            ) {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { onSearchQueryChanged(it) },
                    onSearch = { focusManager.clearFocus() },
                    active = false,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_card_searchbar_placeholder),
                            color = NeutralsGray300,
                            fontSize = 25.sp,
                            fontFamily = MatrixBook,
                            modifier = Modifier.padding(start = 3.dp, bottom = 3.dp)
                        )
                    },
                    onActiveChange = { if (!it) focusManager.clearFocus() },
                    trailingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_search),
                            tint = NeutralsGray300,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                        )
                    },
                    modifier = Modifier.padding(end = 10.dp)
                ) {}

                Icon(
                    painter = painterResource(id = R.drawable.ic_filter),
                    tint = NeutralsGray300,
                    contentDescription = null,
                    modifier = Modifier
                        .noRippleClickable { filterPanelOpen = !filterPanelOpen }
                        .size(40.dp)
                        .padding(top = 5.dp),
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (cards.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = stringResource(R.string.search_card_no_cards_found),
                        fontFamily = MatrixBook,
                        fontWeight = FontWeight.Normal,
                        fontSize = 30.sp,
                        color = NeutralsGray300,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.weight(1f),
                ) {
                    items(cards, key = { it.id }) { card ->
                        CardRow(
                            isVisible = true,
                            isInfoModeEnabled = true,
                            counter = 0,
                            card = card,
                            maxCards = 1,
                            onAddCardClicked = { onCardClicked(card) },
                            onRemoveCardClicked = {  },
                            onCardInfoClicked = { onCardInfoClicked(card.id) },
                            modifier = Modifier
                                .fillMaxWidth(),
                        )
                        Spacer(Modifier.height(15.dp))
                    }
                }
            }
        }
    }

    FilterSidePanel(
        visible = filterPanelOpen,
        onClose = { filterPanelOpen = false },
        onApplyClicked = { filters ->
            onApplyFilterClicked(filters)
            filterPanelOpen = false
        }
    )

    selectedCard?.let { card ->
        FullScreenYugiohCard(
            card = card,
            onClickOutside = onSelectedCardDismissed,
            buttonIconTitleActionTriples = emptyList(),
        )
    }
}