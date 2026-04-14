package com.example.ygodeckbuilder.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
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
import coil.imageLoader
import coil.request.ImageRequest
import coil.size.Precision
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.deckinfo.entities.DeckType
import com.example.ygodeckbuilder.deckinfo.entities.allCards
import com.example.ygodeckbuilder.ui.cards.components.FullScreenYugiohCard
import com.example.ygodeckbuilder.ui.decks.deckpreview.DeckPreviewState
import com.example.ygodeckbuilder.ui.decks.deckpreview.DeckPreviewViewModel
import com.example.ygodeckbuilder.ui.decks.deckpreview.DeckPriceOption
import com.example.ygodeckbuilder.ui.decks.deckpreview.DeckSection
import com.example.ygodeckbuilder.ui.decks.deckpreview.LoadingOverlay
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray450
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp10
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp20
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp5
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook
import kotlinx.coroutines.FlowPreview

@Composable
fun DeckPreviewScreen(viewModel: DeckPreviewViewModel) {
    when (val viewState = viewModel.vmState) {
        DeckPreviewState.Loading ->
            LoadingOverlay(
                text = stringResource(R.string.loading),
                generationProgress = 0.5f,
            )

        is DeckPreviewState.Ready -> {
            DeckPreviewReadyContent(
                readyState = viewState,
                onBackClicked = viewModel::onBackClicked,
                onGenerateIconClicked = viewModel::onGenerateIconClicked,
                onDeckPriceIconClicked = viewModel::onDeckPriceIconClicked,
                onExportIconClicked = viewModel::onExportIconClicked,
                onAddCardsToMainDeckClicked = viewModel::onAddCardsToMainDeckClicked,
                onAddCardsToExtraDeckClicked = viewModel::onAddCardsToExtraDeckClicked,
                onAddCardsToSideDeckClicked = viewModel::onAddCardsToSideDeckClicked,
                onCardClicked = viewModel::onCardClicked,
                onCardDismissed = viewModel::onSelectedCardDismissed,
                onMoveSelectedCardFromSideDeckClicked = viewModel::onMoveSelectedCardFromSideDeckClicked,
                onMoveSelectedCardToSideDeckClicked = viewModel::onMoveSelectedCardToSideDeckClicked,
                onRemoveSelectedCardClicked = viewModel::onRemoveSelectedCardClicked,
                onAddRecommendedCardClicked = viewModel::onAddRecommendedCardClicked,
                onCheckCardPricesClicked = viewModel::onCheckCardPricesClicked,
            )

            when {
                viewState.autofillDialogVisible ->
                    ConfirmationDialog(
                        iconRes = R.drawable.ic_magic_wand,
                        title = stringResource(R.string.deck_preview_autofill_dialog_title),
                        subtitle = stringResource(R.string.deck_preview_autofill_dialog_message),
                        primaryButtonCta = stringResource(R.string.deck_preview_autofill_dialog_primary_cta),
                        secondaryButtonCta = stringResource(R.string.deck_preview_autofill_dialog_secondary_cta),
                        onDialogConfirmed = viewModel::onAutofillDialogConfirmed,
                        onDialogDismissed = viewModel::onDialogDismissed,
                    )

                viewState.deckPriceDialogVisible ->
                    ConfirmationDialog(
                        iconRes = R.drawable.ic_dollar,
                        title = stringResource(R.string.deck_preview_deck_price_dialog_title),
                        subtitle = stringResource(R.string.deck_preview_deck_price_dialog_message),
                        primaryButtonCta = stringResource(R.string.deck_preview_deck_price_dialog_primary_cta),
                        secondaryButtonCta = null,
                        onDialogConfirmed = viewModel::onDialogDismissed,
                        onDialogDismissed = viewModel::onDialogDismissed,
                        middleContent = { PriceOptionsList(viewState.priceOptions) },
                    )

                viewState.exportDialogVisible ->
                    ConfirmationDialog(
                        iconRes = R.drawable.ic_export,
                        title = stringResource(R.string.deck_preview_export_dialog_title),
                        subtitle = stringResource(R.string.deck_preview_export_dialog_message),
                        primaryButtonCta = stringResource(R.string.deck_preview_export_dialog_primary_cta),
                        secondaryButtonCta = stringResource(R.string.deck_preview_export_dialog_secondary_cta),
                        onDialogConfirmed = viewModel::onExportDialogConfirmed,
                        onDialogDismissed = viewModel::onDialogDismissed,
                    )

                viewState.removeCardDialogVisible ->
                    ConfirmationDialog(
                        iconRes = R.drawable.ico_delete,
                        title = stringResource(R.string.deck_preview_remove_card_dialog_title),
                        subtitle = stringResource(R.string.deck_preview_remove_card_dialog_message),
                        primaryButtonCta = stringResource(R.string.deck_preview_remove_card_dialog_primary_cta),
                        secondaryButtonCta = stringResource(R.string.deck_preview_remove_card_dialog_secondary_cta),
                        onDialogConfirmed = viewModel::onRemoveCardDialogConfirmed,
                        onDialogDismissed = viewModel::onDialogDismissed,
                    )


                viewState.addCardDialogVisible ->
                    ConfirmationDialog(
                        iconRes = R.drawable.ic_add,
                        title = stringResource(R.string.deck_preview_add_card_dialog_title),
                        subtitle = stringResource(R.string.deck_preview_add_card_dialog_message),
                        primaryButtonCta = stringResource(R.string.deck_preview_add_card_dialog_primary_cta),
                        secondaryButtonCta = stringResource(R.string.deck_preview_add_card_dialog_secondary_cta),
                        onDialogConfirmed = viewModel::onAddCardDialogConfirmed,
                        onDialogDismissed = viewModel::onDialogDismissed,
                    )
            }

            if (viewState.areCardsGenerating) {
                var animatedProgress by remember { mutableFloatStateOf(0.05f) }

                LaunchedEffect(viewState.estimatedGenerationDuration) {
                    animate(
                        initialValue = 0.05f,
                        targetValue = 0.9f,
                        animationSpec = tween(
                            durationMillis = viewState.estimatedGenerationDuration.toInt(),
                            easing = LinearEasing
                        )
                    ) { value, _ ->
                        animatedProgress = value
                    }
                }

                LaunchedEffect(viewState.generationProgress) {
                    if (viewState.generationProgress >= 1f) {
                        animatedProgress = 1f
                    }
                }

                LoadingOverlay(
                    text = stringResource(R.string.deck_preview_autofill_loading_label),
                    generationProgress = animatedProgress,
                )
            }

            if (viewState.cardsAddedOverlayVisible && viewState.newCards.isNotEmpty()) {
                AddedCardsOverlay(
                    cardList = viewState.newCards,
                    onConfirmClicked = viewModel::onCardsAddedOverlayConfirmed,
                    modifier = Modifier
                )
            }
        }
    }

    BackHandler(onBack = viewModel::onBackClicked)
}

@OptIn(FlowPreview::class)
@Composable
fun DeckPreviewReadyContent(
    readyState: DeckPreviewState.Ready,
    onBackClicked: () -> Unit,
    onGenerateIconClicked: () -> Unit,
    onDeckPriceIconClicked: () -> Unit,
    onExportIconClicked: () -> Unit,
    onAddCardsToMainDeckClicked: () -> Unit,
    onAddCardsToExtraDeckClicked: () -> Unit,
    onAddCardsToSideDeckClicked: () -> Unit,
    onCardClicked: (DeckCard, Int, DeckType) -> Unit,
    onCardDismissed: () -> Unit,
    onMoveSelectedCardFromSideDeckClicked: () -> Unit,
    onMoveSelectedCardToSideDeckClicked: () -> Unit,
    onRemoveSelectedCardClicked: () -> Unit,
    onAddRecommendedCardClicked: () -> Unit,
    onCheckCardPricesClicked: () -> Unit,
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    LaunchedEffect(Unit) {
        readyState.deck.allCards().forEach { card ->
            card.cardData.cardImages?.first()?.croppedUrl?.let { imageUrl ->
                val request = ImageRequest.Builder(context)
                    .data(imageUrl)
                    .precision(Precision.EXACT)
                    .build()
                context.imageLoader.execute(request)
            }
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .verticalScroll(scrollState)
            .fillMaxSize()
            .padding(8.dp)
            .animateContentSize(
                animationSpec = tween(220, easing = LinearEasing)
            ),
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_left),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.noRippleClickable { onBackClicked() },
            )
            Text(
                text = readyState.deck.name,
                color = Color.White,
                fontSize = 35.sp,
                fontFamily = MatrixBook,
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(15.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (!readyState.deck.isOpponentDeck) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_magic_wand),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier
                            .noRippleClickable { onGenerateIconClicked() }
                            .size(35.dp),
                    )

                    Icon(
                        painter = painterResource(id = R.drawable.ic_dollar),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier
                            .noRippleClickable { onDeckPriceIconClicked() }
                            .size(28.dp),
                    )
                }

                Icon(
                    painter = painterResource(id = R.drawable.ic_export),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .noRippleClickable { onExportIconClicked() }
                        .size(28.dp),
                )
            }
        }

        Spacer(Modifier.height(30.dp))

        DeckSection(
            title = stringResource(R.string.deck_preview_main_deck_label),
            cards = readyState.sortedMainDeck,
            newCardIndices = readyState.newMainDeckCardIndices,
            capacity = 60,
            isOpponentDeck = readyState.deck.isOpponentDeck,
            onCardClicked = { card, index -> onCardClicked(card, index, DeckType.MAIN) },
            onAddCardsClicked = onAddCardsToMainDeckClicked,
            modifier = Modifier
                .clip(RoundedCornerShape(15.dp))
                .background(OverlaysWhiteOp20)
                .padding(horizontal = 10.dp),
        )

        Spacer(Modifier.height(20.dp))

        DeckSection(
            title = stringResource(R.string.deck_preview_extra_deck_label),
            cards = readyState.sortedExtraDeck,
            newCardIndices = readyState.newExtraDeckCardIndices,
            capacity = 15,
            isOpponentDeck = readyState.deck.isOpponentDeck,
            onCardClicked = { card, index -> onCardClicked(card, index, DeckType.EXTRA) },
            onAddCardsClicked = onAddCardsToExtraDeckClicked,
            modifier = Modifier
                .clip(RoundedCornerShape(15.dp))
                .background(OverlaysWhiteOp10)
                .padding(horizontal = 10.dp),
        )

        Spacer(Modifier.height(20.dp))

        DeckSection(
            title = stringResource(R.string.deck_preview_side_deck_label),
            cards = readyState.sortedSideDeck,
            newCardIndices = emptyList(),
            capacity = 15,
            isOpponentDeck = readyState.deck.isOpponentDeck,
            onCardClicked = { card, index -> onCardClicked(card, index, DeckType.SIDE) },
            onAddCardsClicked = onAddCardsToSideDeckClicked,
            modifier = Modifier
                .clip(RoundedCornerShape(15.dp))
                .background(OverlaysWhiteOp5)
                .padding(horizontal = 10.dp),
        )
    }

    readyState.selectedCard?.let { card ->
        FullScreenYugiohCard(
            card = card.cardData,
            onClickOutside = onCardDismissed,
            buttonIconTitleActionTriples =
                if (card.isRecommended && !readyState.deck.isOpponentDeck) {
                    listOf(
                        Triple(
                            R.drawable.ic_customization,
                            stringResource(R.string.deck_preview_check_prices_button_label),
                            onCheckCardPricesClicked
                        ),
                        Triple(
                            R.drawable.ic_add,
                            stringResource(R.string.deck_preview_add_card_button_label),
                            onAddRecommendedCardClicked
                        ),
                        Triple(
                            R.drawable.ico_delete,
                            stringResource(R.string.deck_preview_remove_card_button_label),
                            onRemoveSelectedCardClicked
                        ),
                    )
                } else {
                    listOf(
                        Triple(
                            if (readyState.selectedCardDeckType != DeckType.SIDE) R.drawable.ic_shuffle else R.drawable.ic_add,
                            if (readyState.selectedCardDeckType != DeckType.SIDE) stringResource(R.string.deck_preview_move_to_side_button_label)
                            else if (card.cardData.frameType?.deckType == DeckType.EXTRA) stringResource(R.string.deck_preview_move_to_side_button_label)
                            else stringResource(R.string.deck_preview_move_to_main_button_label),
                            if (readyState.selectedCardDeckType != DeckType.SIDE) onMoveSelectedCardToSideDeckClicked
                            else onMoveSelectedCardFromSideDeckClicked,
                        ),
                        Triple(
                            R.drawable.ico_delete,
                            stringResource(R.string.deck_preview_remove_card_button_label),
                            onRemoveSelectedCardClicked
                        ),
                    )
                },
        )
    }
}

@Composable
private fun PriceOptionsList(
    priceOptions: List<DeckPriceOption>,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.padding(vertical = 5.dp),
    ) {
        priceOptions.forEach { priceOption ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(20.dp))
                    .background(color = NeutralsGray450)
                    .padding(horizontal = 8.dp, vertical = 5.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = painterResource(id = priceOption.iconId),
                        contentDescription = null,
                        modifier = Modifier.size(55.dp),
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = priceOption.title,
                        fontFamily = MatrixBook,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(end = 10.dp),
                ) {
                    Text(
                        text = "$ ",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = priceOption.price,
                        fontFamily = MatrixBook,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 3.dp)
                    )
                }
            }
        }
    }
}
