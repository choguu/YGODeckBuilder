package com.example.ygodeckbuilder.ui.cards.cardprices

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowColumn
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.ui.ObserveActions
import com.example.ygodeckbuilder.ui.components.ConfirmationDialog
import com.example.ygodeckbuilder.ui.decks.deckpreview.LoadingOverlay
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray300
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray600
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun CardPricesScreen(viewModel: CardPricesViewModel) {
    when (val viewState = viewModel.vmState) {
        CardPricesState.Loading -> LoadingOverlay(
            text = stringResource(R.string.loading),
            generationProgress = 0.5f,
        )

        is CardPricesState.Ready -> CardPricesScreenContent(
            card = viewState.card,
            buyingOptions = viewState.buyingOptions,
            onBackClicked = viewModel::onBackClicked,
            onMoreInfoClicked = viewModel::onMoreInfoClicked,
            onBuyingOptionClicked = viewModel::onBuyingOptionClicked,
        )
    }

    if (viewModel.vmState.asReadyState()?.isInfoDialogVisible == true) {
        ConfirmationDialog(
            iconRes = R.drawable.ic_info,
            title = stringResource(R.string.card_price_info_dialog_title),
            subtitle = stringResource(R.string.card_price_info_dialog_message),
            primaryButtonCta = stringResource(R.string.card_price_info_dialog_primary_cta),
            secondaryButtonCta = null,
            onDialogConfirmed = viewModel::onMoreInfoDialogDismissed,
            onDialogDismissed = viewModel::onMoreInfoDialogDismissed
        )
    }

    BackHandler {
        viewModel.onBackClicked()
    }

    val uriHandler = LocalUriHandler.current

    viewModel.ObserveActions { action ->
        when (action) {
            is CardPricesAction.OpenBrowserWithUrl -> {
                uriHandler.openUri(action.url)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CardPricesScreenContent(
    card: CardData,
    buyingOptions: List<BuyingOption>,
    onBackClicked: () -> Unit,
    onMoreInfoClicked: () -> Unit,
    onBuyingOptionClicked: (Int) -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .fillMaxSize()
            .padding(8.dp)
            .padding(bottom = 30.dp),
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
                text = stringResource(R.string.card_price_title),
                fontFamily = MatrixBook,
                fontSize = 28.sp,
                color = Color.White,
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_info),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.noRippleClickable { onMoreInfoClicked() },
            )
        }

        card.cardImages?.firstOrNull()?.url?.let { imageUrl ->
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .width(300.dp)
                    .height(438.dp)
                    .padding(vertical = 20.dp),
            )
        }

        FlowColumn(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalArrangement = Arrangement.spacedBy(15.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
        ) {
            buyingOptions.forEachIndexed { idx, buyingOption ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = { onBuyingOptionClicked(idx) })
                        .clip(shape = RoundedCornerShape(20.dp))
                        .background(color = NeutralsGray600)
                        .padding(horizontal = 10.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            painter = painterResource(id = buyingOption.iconId),
                            contentDescription = null,
                            modifier = Modifier.size(75.dp),
                        )
                        Spacer(Modifier.width(5.dp))
                        Text(
                            text = buyingOption.title,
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
                            text = buyingOption.price,
                            fontFamily = MatrixBook,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 3.dp)
                        )

                        Spacer(Modifier.width(20.dp))

                        Icon(
                            painter = painterResource(id = R.drawable.ic_external),
                            tint = NeutralsGray300,
                            contentDescription = null,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            }
        }
    }
}
