package com.example.ygodeckbuilder.ui.components

import android.annotation.SuppressLint
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.imageLoader
import coil.request.ImageRequest
import coil.size.Precision
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.ui.cards.components.CARD_ASPECT_RATIO
import com.example.ygodeckbuilder.ui.cards.components.YugiohAnimeCard
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysBlackOp60
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook
import kotlinx.coroutines.flow.first
import kotlin.collections.first

@Composable
fun AddedCardsOverlay(
    cardList: List<CardData>,
    onConfirmClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        cardList.forEach { card ->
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
        modifier = modifier
            .fillMaxSize()
            .background(OverlaysBlackOp60)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(50.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(
                text = pluralStringResource(R.plurals.deck_preview_cards_added_title, cardList.size, cardList.size),
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                fontFamily = MatrixBook,
                modifier = Modifier.width(250.dp),
            )

            CardRowAnimation(
                cardList = cardList,
                cardHeight = 550.dp,
                modifier = Modifier,
            )


            Button(
                onClick = { onConfirmClicked() },
                modifier = Modifier.width(150.dp),
            ) {
                Text(
                    text = stringResource(R.string.deck_preview_cards_added_cta),
                    fontFamily = MatrixBook,
                    fontSize = 25.sp,
                )
            }
        }
    }
}

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
private fun CardRowAnimation(
    cardList: List<CardData>,
    cardHeight: Dp,
    modifier: Modifier = Modifier,
) {
    var isAnimating by remember { mutableStateOf(true) }

    val lazyListState = rememberLazyListState()
    val density = LocalDensity.current
    val configuration = LocalConfiguration.current

    val screenWidth = with(density) { configuration.screenWidthDp.dp.toPx() }
    val cardWidth = with(density) { (cardHeight * CARD_ASPECT_RATIO).toPx() }
    val horizontalPadding = (screenWidth / 2 - cardWidth / 2).coerceAtLeast(0f)

    LaunchedEffect(cardList) {
        // Wait for layout to be measured
        snapshotFlow { lazyListState.layoutInfo.totalItemsCount }
            .first { it == cardList.size }

        val totalScrollDistance = lazyListState.layoutInfo.let { info ->
            info.totalItemsCount * (cardWidth + with(density) { 15.dp.toPx() }) - screenWidth + cardWidth
        }

        lazyListState.animateScrollBy(
            value = totalScrollDistance,
            animationSpec = tween(
                durationMillis = cardList.count() * 500,
                easing = LinearEasing
            )
        )

        isAnimating = false
    }

    LazyRow(
        userScrollEnabled = !isAnimating,
        state = lazyListState,
        horizontalArrangement = Arrangement.spacedBy(15.dp),
        contentPadding = PaddingValues(horizontal = with(density) { horizontalPadding.toDp() }),
        modifier = modifier.fillMaxWidth(),
    ) {
        items(cardList) { card ->
            YugiohAnimeCard(
                card = card,
                modifier = Modifier.height(cardHeight),
            )
        }
    }

//
//    LaunchedEffect(cardList) {
//        val lengthInDp = cardList.size * cardHeight.value * CARD_ASPECT_RATIO + 800
//        val scrollValue = lengthInDp * density
//        val duration = (scrollValue / 2).toInt()
//
//        lazyListState.animateScrollBy(
//            value = scrollValue,
//            animationSpec = tween(
//                durationMillis = duration,
//                easing = LinearEasing
//            )
//        )
//    }

//    LazyRow(
//        userScrollEnabled = false,
//        state = lazyListState,
//        horizontalArrangement = Arrangement.spacedBy(15.dp),
//        modifier = modifier.fillMaxWidth(),
//    ) {
//        item {
//            Box(
//                modifier = Modifier
//                    .height(cardHeight)
//                    .width(800.dp),
//            )
//        }
//        items(cardList) { card ->
//            YugiohAnimeCard(
//                card = card,
//                modifier = Modifier
//                    .height(cardHeight),
//            )
//        }
//        item {
//            Box(
//                modifier = Modifier
//                    .height(cardHeight)
//                    .width(30.dp)
//            )
//        }
//    }
}
