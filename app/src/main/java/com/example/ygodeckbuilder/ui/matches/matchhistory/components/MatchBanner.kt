package com.example.ygodeckbuilder.ui.matches.matchhistory.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.ui.cards.components.CARD_ASPECT_RATIO
import com.example.ygodeckbuilder.ui.duel.assistant.components.EdgyText
import com.example.ygodeckbuilder.ui.matches.matchhistory.MatchBannerData
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray550
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
internal fun MatchBanner(
    matchBannerData: MatchBannerData,
    onUserDeckClicked: () -> Unit,
    onOpponentDeckClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(NeutralsGray550)
            .padding(horizontal = 10.dp, vertical = 15.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            DeckThumbnail(
                deckName = matchBannerData.userDeckName,
                cardThumbnail = matchBannerData.userThumbnailCard,
                onCardClicked = onUserDeckClicked,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier.padding(15.dp),
            ) {
                EdgyText(
                    text = "${matchBannerData.userScore}",
                    color = if (matchBannerData.userScore < matchBannerData.opponentScore)
                        Color.White.copy(alpha = 0.6f) else Color.White,
                    strokeWidth = 20f,
                    fontSize = 50.sp,
                )
                Text(
                    text = ":",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = MatrixBook,
                )
                EdgyText(
                    text = "${matchBannerData.opponentScore}",
                    color = if (matchBannerData.opponentScore < matchBannerData.userScore)
                        Color.White.copy(alpha = 0.6f) else Color.White,
                    strokeWidth = 20f,
                    fontSize = 50.sp,
                )
            }

            DeckThumbnail(
                deckName = matchBannerData.opponentDeckName,
                cardThumbnail = matchBannerData.opponentThumbnailCard,
                onCardClicked = onOpponentDeckClicked,
            )
        }

        Text(
            text = matchBannerData.dateText,
            color = Color.White,
            fontStyle = FontStyle.Italic,
            fontSize = 16.sp,
            modifier = Modifier
                .padding(top = 5.dp)
                .alpha(0.4f),
        )
    }
}

@Composable
private fun DeckThumbnail(
    deckName: String,
    cardThumbnail: CardData?,
    onCardClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .height(160.dp)
                .width(160.dp * CARD_ASPECT_RATIO)
                .clickable(enabled = true, onClick = onCardClicked),
        ) {
            cardThumbnail?.cardImages?.firstOrNull()?.url?.let { imageUrl ->
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    placeholder = painterResource(R.drawable.ic_loading),
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }

        Text(
            text = deckName,
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = MatrixBook,
            modifier = Modifier.padding(top = 10.dp),
        )
    }
}
