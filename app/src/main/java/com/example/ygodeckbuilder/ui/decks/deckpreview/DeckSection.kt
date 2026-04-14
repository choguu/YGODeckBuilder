package com.example.ygodeckbuilder.ui.decks.deckpreview

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.deckinfo.entities.DeckCard
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray200
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp50
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook
import pulsingGlow

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DeckSection(
    title: String,
    cards: List<DeckCard>,
    newCardIndices: List<Int>,
    capacity: Int,
    isOpponentDeck: Boolean,
    onCardClicked: (DeckCard, Int) -> Unit,
    onAddCardsClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val itemKeys = remember(cards) {
        val seen = mutableMapOf<Long, Int>()
        cards.map { dc ->
            val id = dc.cardData.id
            val n = (seen[id] ?: 0) + 1
            seen[id] = n
            "$id#$n"
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
                .padding(start = 5.dp),
        ) {
            Text(
                text = "$title - ${cards.size}/$capacity",
                color = Color.White,
                fontFamily = MatrixBook,
                fontSize = 28.sp,
                fontWeight = FontWeight.W600,
            )

            Icon(
                painter = painterResource(id = R.drawable.ic_add),
                contentDescription = null,
                tint = if (capacity == cards.size) NeutralsGray200 else Color.Black,
                modifier = Modifier
                    .size(35.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(if (capacity == cards.size) OverlaysWhiteOp50 else Color.White)
                    .padding(2.dp)
                    .clickable { onAddCardsClicked() },
            )
        }

        Spacer(Modifier.height(5.dp))

        if (cards.isEmpty()) {
            Text(
                text = stringResource(R.string.deck_section_no_cards_added),
                color = NeutralsGray200,
                textAlign = TextAlign.Center,
                fontFamily = MatrixBook,
                fontWeight = FontWeight.Normal,
                fontSize = 20.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            )
        } else {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(15.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp),
            ) {
                cards.forEachIndexed { index, deckCard ->
                    val card = deckCard.cardData

                    androidx.compose.runtime.key(itemKeys[index]) {
                        card.cardImages?.first()?.smallUrl?.let { url ->
                            AsyncImage(
                                model = url,
                                colorFilter = if (!deckCard.isRecommended || isOpponentDeck) null
                                else ColorFilter.colorMatrix(ColorMatrix().apply {
                                    setToSaturation(
                                        0.1f
                                    )
                                }),
                                contentDescription = "Card Artwork",
                                modifier = Modifier
                                    .width(82.dp)
                                    .clip(RoundedCornerShape(5.dp))
                                    .clickable { onCardClicked(deckCard, index) }
                                    .then(
                                        if (newCardIndices.contains(index)) {
                                            Modifier.pulsingGlow()
                                        } else Modifier
                                    )
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(10.dp))
    }
}
