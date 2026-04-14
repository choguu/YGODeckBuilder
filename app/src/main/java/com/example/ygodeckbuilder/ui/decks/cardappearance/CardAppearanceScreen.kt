package com.example.ygodeckbuilder.ui.decks.cardappearance

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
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
import coil.compose.AsyncImage
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.deckinfo.entities.DeckBasicData
import com.example.ygodeckbuilder.ui.decks.deckpreview.LoadingOverlay
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray100
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray300
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray400
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp10
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun CardAppearanceScreen(viewModel: CardAppearanceViewModel) {

    val viewState = viewModel.vmState

    if (viewState.isLoading) {
        LoadingOverlay(
            text = stringResource(R.string.loading),
            generationProgress = 0.5f,
        )
    } else {
        CardAppearanceScreenContent(
            cardData = viewState.cardData,
            isOpponentTabSelected = viewState.isOpponentTabSelected,
            userDeckCountPairs = viewState.userDeckCountPairs,
            opponentDeckCountPairs = viewState.opponentDeckCountPairs,
            onYourDecksTabClicked = viewModel::onYourDecksTabClicked,
            onOpponentDecksTabClicked = viewModel::onOpponentDecksTabClicked,
            onDeckClicked = viewModel::onDeckClicked,
            onBackClicked = viewModel::onBackClicked,
        )
    }

    BackHandler {
        viewModel.onBackClicked()
    }
}

@Composable
private fun CardAppearanceScreenContent(
    cardData: CardData?,
    isOpponentTabSelected: Boolean,
    userDeckCountPairs: List<Pair<DeckBasicData, Int>>,
    opponentDeckCountPairs: List<Pair<DeckBasicData, Int>>,
    onYourDecksTabClicked: () -> Unit,
    onOpponentDecksTabClicked: () -> Unit,
    onDeckClicked: (Long) -> Unit,
    onBackClicked: () -> Unit,
) {
    val density = LocalDensity.current

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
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
                text = stringResource(R.string.card_appearances_title),
                fontFamily = MatrixBook,
                fontSize = 28.sp,
                color = Color.White,
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_info),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.alpha(0f),
            )
        }

        cardData?.cardImages?.firstOrNull()?.url?.let { imageUrl ->
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .height(320.dp)
                    .padding(vertical = 20.dp),
            )
        }

        Crossfade(targetState = isOpponentTabSelected) { opponentTabSelected ->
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
                        text = stringResource(R.string.card_appearances_user_decks_label),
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
                        text = stringResource(R.string.card_appearances_opponent_decks_label),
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

        val deckCountPairs =
            if (isOpponentTabSelected) opponentDeckCountPairs else userDeckCountPairs

        if (deckCountPairs.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = stringResource(R.string.card_appearances_no_decks),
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
                items(deckCountPairs) { (deck, count) ->
                    DeckBanner(
                        deckName = deck.name,
                        count = count,
                        onDeckCLicked = { onDeckClicked(deck.id) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .padding(horizontal = 20.dp),
                    )
                }

                item {
                    Spacer(Modifier.height(50.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DeckBanner(
    deckName: String,
    count: Int,
    onDeckCLicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onDeckCLicked,
        colors = CardDefaults.cardColors(
            containerColor = OverlaysWhiteOp10
        ),
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(30.dp)
        ) {
            Text(
                text = deckName,
                fontSize = 32.sp,
                fontFamily = MatrixBook,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(end = 20.dp)
            )

            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.End,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .fillMaxHeight()
                    .padding(vertical = 10.dp),
            ) {
                Text(
                    text = stringResource(R.string.card_appearances_count, count),
                    fontSize = 25.sp,
                    fontFamily = MatrixBook,
                )
            }
        }
    }
}
