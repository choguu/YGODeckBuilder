package com.example.ygodeckbuilder.ui.decks.deckcollection

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.ui.components.ConfirmationDialog
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray100
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray300
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray400
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray500
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp10
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun DeckCollectionScreen(viewModel: DeckCollectionViewModel) {
    val viewState = viewModel.vmState

    DeckCollectionScreenContent(
        viewState = viewState,
        onDeckBannerClicked = viewModel::onDeckBannerClicked,
        onDeleteDeckClicked = viewModel::onDeleteDeckClicked,
        onImportDeckClicked = viewModel::onImportDeckClicked,
        onCreateDeckClicked = viewModel::onCreateDeckClicked,
        onYourDecksTabClicked = viewModel::onYourDecksTabClicked,
        onOpponentDecksTabClicked = viewModel::onOpponentDecksTabClicked,
    )

    when {
        viewState.isCreateDeckDialogVisible -> {
            CreateDeckDialog(
                importMode = false,
                onDialogDismissed = viewModel::onCreateDeckDialogDismissed,
                onDialogConfirmed = viewModel::onCreateDeckDialogConfirmed,
            )
        }

        viewState.isImportDeckDialogVisible -> {
            CreateDeckDialog(
                importMode = true,
                onDialogDismissed = viewModel::onCreateDeckDialogDismissed,
                onDialogConfirmed = viewModel::onCreateDeckDialogConfirmed,
            )
        }

        viewState.isImportErrorDialogVisible -> {
            ConfirmationDialog(
                iconRes = R.drawable.ic_import,
                title = stringResource(R.string.deck_import_error_title),
                subtitle = stringResource(R.string.deck_import_error_message),
                primaryButtonCta = stringResource(R.string.deck_import_error_primary_cta),
                secondaryButtonCta = null,
                onDialogConfirmed = viewModel::onImportErrorDialogDismissed,
                onDialogDismissed = viewModel::onImportErrorDialogDismissed,
            )
        }

        viewState.isDeleteDeckDialogVisible -> {
            ConfirmationDialog(
                iconRes = R.drawable.ico_delete,
                title = stringResource(R.string.deck_delete_confirm_title),
                subtitle = stringResource(R.string.deck_delete_confirm_message),
                primaryButtonCta = stringResource(R.string.deck_delete_confirm_primary_cta),
                secondaryButtonCta = stringResource(R.string.deck_delete_confirm_secondary_cta),
                onDialogConfirmed = viewModel::onDeleteDeckDialogConfirmed,
                onDialogDismissed = viewModel::onDeleteDeckDialogDismissed,
            )
        }
    }

    BackHandler(onBack = viewModel::onBackClicked)
}

@Composable
private fun DeckCollectionScreenContent(
    viewState: DeckCollectionState,
    onDeckBannerClicked: (Long) -> Unit,
    onDeleteDeckClicked: (Long) -> Unit,
    onImportDeckClicked: () -> Unit,
    onCreateDeckClicked: () -> Unit,
    onYourDecksTabClicked: () -> Unit,
    onOpponentDecksTabClicked: () -> Unit,
) {
    val density = LocalDensity.current

    Box(
        modifier = Modifier.fillMaxSize(),
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
        ) {
            Text(
                text = stringResource(R.string.deck_collection_title),
                fontFamily = MatrixBook,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp,
                color = Color.White,
            )

            Crossfade(targetState = viewState.isOpponentTabSelected) { opponentTabSelected ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 20.dp),
                ) {
                    Box {
                        var widthDp by remember { mutableStateOf(0.dp) }

                        Text(
                            text = stringResource(R.string.deck_collection_your_decks),
                            fontFamily = MatrixBook,
                            fontWeight = FontWeight.Normal,
                            fontSize = 25.sp,
                            color =
                                if (opponentTabSelected) NeutralsGray400 else NeutralsGray100,
                            modifier = Modifier
                                .noRippleClickable(onClick = onYourDecksTabClicked)
                                .padding(bottom = 5.dp)
                                .onGloballyPositioned {
                                    widthDp = with(density) { it.size.width.toDp() }
                                },
                        )

                        Spacer(
                            modifier = Modifier
                                .alpha(if (opponentTabSelected) 0f else 1f)
                                .height(2.dp)
                                .width(widthDp)
                                .align(Alignment.BottomCenter)
                                .background(NeutralsGray100)
                        )
                    }

                    Box {
                        var widthDp by remember { mutableStateOf(0.dp) }

                        Text(
                            text = stringResource(R.string.deck_collection_opponent_decks),
                            fontFamily = MatrixBook,
                            fontWeight = FontWeight.Normal,
                            fontSize = 25.sp,
                            color =
                                if (opponentTabSelected) NeutralsGray100 else NeutralsGray400,
                            modifier = Modifier
                                .noRippleClickable(onClick = onOpponentDecksTabClicked)
                                .padding(bottom = 5.dp)
                                .onGloballyPositioned {
                                    widthDp = with(density) { it.size.width.toDp() }
                                },
                        )

                        Spacer(
                            modifier = Modifier
                                .alpha(if (opponentTabSelected) 1f else 0f)
                                .height(2.dp)
                                .width(widthDp)
                                .align(Alignment.BottomCenter)
                                .background(NeutralsGray100)
                        )
                    }
                }
            }

            if (viewState.decks.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = stringResource(
                            if (viewState.isLoading) R.string.loading
                            else R.string.deck_collection_no_decks
                        ),
                        fontFamily = MatrixBook,
                        fontWeight = FontWeight.Normal,
                        fontSize = 25.sp,
                        color = NeutralsGray300,
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
            } else {
                LazyColumn(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier,
                ) {
                    items(viewState.decks) { deck ->
                        DeckBanner(
                            deck = deck,
                            onDeckCLicked = { onDeckBannerClicked(deck.id) },
                            onDeleteClicked = { onDeleteDeckClicked(deck.id) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp),
                        )
                    }

                    item {
                        Spacer(Modifier.height(50.dp))
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onImportDeckClicked,
            containerColor = NeutralsGray500,
            modifier = Modifier
                .size(130.dp)
                .padding(30.dp)
                .align(Alignment.BottomStart),
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_import),
                contentDescription = null,
                tint = Color.White,
            )
        }

        FloatingActionButton(
            onClick = onCreateDeckClicked,
            containerColor = NeutralsGray500,
            modifier = Modifier
                .size(130.dp)
                .padding(30.dp)
                .align(Alignment.BottomEnd),
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_add),
                contentDescription = null,
                tint = Color.White,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DeckBanner(
    deck: DeckBasicData,
    onDeckCLicked: () -> Unit,
    onDeleteClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onDeckCLicked,
        colors = CardDefaults.cardColors(
            containerColor = OverlaysWhiteOp10
        ),
        modifier = modifier,
    ) {
//        AsyncImage(
//            model = deck.coverImage,
//            contentDescription = "Card Artwork",
//            contentScale = ContentScale.Crop,
//            modifier = Modifier.fillMaxSize(),
//        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = deck.name,
                fontSize = 32.sp,
                fontFamily = MatrixBook,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(end = 20.dp)
            )

            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.End,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .fillMaxHeight()
                    .padding(vertical = 10.dp)
                    .padding(end = 45.dp),
            ) {
                Text(
                    text = stringResource(R.string.deck_banner_main_deck_slots, deck.mainDeckSize),
                    fontSize = 20.sp,
                    fontFamily = MatrixBook,
                )
                Text(
                    text = stringResource(R.string.deck_banner_extra_deck_slots, deck.extraDeckSize),
                    fontSize = 20.sp,
                    fontFamily = MatrixBook,
                )
                Text(
                    text = stringResource(R.string.deck_banner_side_deck_slots, deck.sideDeckSize),
                    fontSize = 20.sp,
                    fontFamily = MatrixBook,
                )
            }

            Icon(
                painter = painterResource(id = R.drawable.ico_delete),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(30.dp)
                    .clickable(onClick = onDeleteClicked),
            )
        }
    }
}
