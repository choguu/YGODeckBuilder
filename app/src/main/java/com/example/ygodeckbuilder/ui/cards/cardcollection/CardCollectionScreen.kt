package com.example.ygodeckbuilder.ui.cards.cardcollection

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.imageLoader
import coil.request.ImageRequest
import coil.size.Precision
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.cards.components.FullScreenYugiohCard
import com.example.ygodeckbuilder.ui.components.ConfirmationDialog
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray300
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray500
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun CardCollectionScreen(viewModel: CardCollectionViewModel) {
    val viewState = viewModel.vmState

    CardCollectionScreenContent(
        viewState = viewState,
        onSmallCardClicked = viewModel::onSmallCardClicked,
        onAddCardClicked = viewModel::onAddCardClicked,
        onSelectedCardDismissed = viewModel::onSelectedCardDismissed,
        onApplySortClicked = viewModel::onApplySortClicked,
        onApplyFilterClicked = viewModel::onApplyFilterClicked,
        onDeleteCardClicked = viewModel::onDeleteCardClicked,
        onCheckCardPricesClicked = viewModel::onCheckCardPricesClicked,
        onShowCardAppearancesClicked = viewModel::onShowCardAppearancesClicked,
    )

    if (viewState.removeCardDialogVisible) {
        ConfirmationDialog(
            iconRes = R.drawable.ico_delete,
            title = stringResource(R.string.card_collection_remove_card_dialog_title),
            subtitle = stringResource(R.string.card_collection_remove_card_dialog_message),
            primaryButtonCta =
                stringResource(R.string.card_collection_remove_card_dialog_primary_cta),
            secondaryButtonCta =
                stringResource(R.string.card_collection_remove_card_dialog_secondary_cta),
            onDialogConfirmed = viewModel::onDeleteCardDialogConfirmed,
            onDialogDismissed = viewModel::onDialogDismissed,
        )
    }

    BackHandler(onBack = viewModel::onBackClicked)
}

@Composable
fun CardCollectionScreenContent(
    viewState: CardCollectionState,
    onSmallCardClicked: (Long) -> Unit,
    onAddCardClicked: () -> Unit,
    onSelectedCardDismissed: () -> Unit,
    onApplySortClicked: (Set<SortCriterion>, Boolean) -> Unit,
    onApplyFilterClicked: (CardFilters) -> Unit,
    onDeleteCardClicked: () -> Unit,
    onCheckCardPricesClicked: (Long) -> Unit,
    onShowCardAppearancesClicked: (Long) -> Unit,
) {
    val context = LocalContext.current

    var filterPanelOpen by rememberSaveable { mutableStateOf(false) }
    var sortPanelOpen by rememberSaveable { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewState.cards.forEach { card ->
            card.cardImages?.first()?.croppedUrl?.let { imageUrl ->
                val request = ImageRequest.Builder(context)
                    .data(imageUrl)
                    .precision(Precision.EXACT)
                    .build()
                context.imageLoader.execute(request)
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.card_collection_title),
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.Bold,
                    fontSize = 40.sp,
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_filter),
                        tint = Color.White,
                        contentDescription = null,
                        modifier = Modifier
                            .noRippleClickable { filterPanelOpen = !filterPanelOpen }
                            .size(30.dp),
                    )
                    Icon(
                        painter = painterResource(id = R.drawable.ic_sort),
                        tint = Color.White,
                        contentDescription = null,
                        modifier = Modifier
                            .noRippleClickable { sortPanelOpen = !sortPanelOpen }
                            .size(30.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (viewState.cardsToDisplay.isEmpty()) {
                Text(
                    text = stringResource(
                        if (viewState.isLoading) R.string.loading
                        else if (viewState.cards.isEmpty()) R.string.card_collection_no_cards_added
                        else R.string.card_collection_no_cards_found
                    ),
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.Normal,
                    fontSize = 25.sp,
                    color = NeutralsGray300,
                )

                Spacer(modifier = Modifier.height(20.dp))

                Spacer(modifier = Modifier.height(20.dp))
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(110.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    itemsIndexed(viewState.cardsToDisplay) { idx, card ->
                        card.cardImages?.first()?.smallUrl?.let { imageUrl ->
                            AsyncImage(
                                model = imageUrl,
                                contentDescription = "Card Artwork",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(5.dp)
                                    .clickable {
                                        onSmallCardClicked(card.id)
                                    }
                                    .clip(RoundedCornerShape(5.dp))
                            )
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onAddCardClicked,
            containerColor = NeutralsGray500,
            modifier = Modifier
                .clip(shape = RoundedCornerShape(12.dp))
                .size(130.dp)
                .padding(30.dp)
                .align(Alignment.BottomEnd),
        ) {
            Icon(painter = painterResource(id = R.drawable.ic_add), contentDescription = null)
        }
    }

    SortSidePanel(
        visible = sortPanelOpen,
        onClose = { sortPanelOpen = false },
        onApplyClicked = { selected, ascending ->
            onApplySortClicked(selected, ascending)
            sortPanelOpen = false
        }
    )

    FilterSidePanel(
        visible = filterPanelOpen,
        onClose = { filterPanelOpen = false },
        onApplyClicked = { filters ->
            onApplyFilterClicked(filters)
            filterPanelOpen = false
        }
    )

    viewState.selectedCard?.let { card ->
        FullScreenYugiohCard(
            card = card,
            onClickOutside = onSelectedCardDismissed,
            buttonIconTitleActionTriples = listOf(
                Triple(
                    R.drawable.ic_deck,
                    stringResource(R.string.card_collection_show_in_decks_button_label),
                    { onShowCardAppearancesClicked(card.id) }
                ),
                Triple(
                    R.drawable.ic_customization,
                    stringResource(R.string.card_collection_check_prices_button_label),
                    { onCheckCardPricesClicked(card.id) }
                ),
                Triple(
                    R.drawable.ico_delete,
                    stringResource(R.string.card_collection_delete_card_button_label),
                    { onDeleteCardClicked() },
                ),
            ),
            modifier = Modifier.padding(vertical = 15.dp),
        )
    }
}
