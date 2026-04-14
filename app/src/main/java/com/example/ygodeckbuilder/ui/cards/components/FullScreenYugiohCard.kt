package com.example.ygodeckbuilder.ui.cards.components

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.parseCardDescriptions
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray200
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray500
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysBlackOp50
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FullScreenYugiohCard(
    card: CardData,
    onClickOutside: () -> Unit,
    buttonIconTitleActionTriples: List<Triple<Int, String, () -> Unit>>,
    modifier: Modifier = Modifier,
) {
    card.cardImages?.first()?.croppedUrl?.let { imageUrl ->
        card.frameType?.let { frameType ->
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .fillMaxSize()
                    .background(OverlaysBlackOp50)
                    .noRippleClickable {
                        onClickOutside()
                    },
            ) {
                YugiohCard(
                    title = card.name,
                    attribute = card.attribute,
                    typeLine = card.typeline,
                    starLevel = card.starLevel,
                    linkLevel = card.linkLevel,
                    linkArrows = card.linkArrows,
                    scale = card.scale,
                    attackPoints = card.attackPoints,
                    defensePoints = card.defensePoints,
                    race = card.race,
                    croppedImageUrl = imageUrl,
                    parsedDescriptions = card.parseCardDescriptions(),
                    frameType = frameType,
                    modifier = Modifier
                        .height(CARD_MAX_HEIGHT_DP.dp)
                        .noRippleClickable { },
                )

                Spacer(Modifier.height(20.dp))

                FlowColumn(
                    modifier = Modifier
                        .width((CARD_MAX_HEIGHT_DP * CARD_ASPECT_RATIO).dp)
                        .padding(horizontal = 35.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    buttonIconTitleActionTriples.forEach { (icon, title, action) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .clickable(onClick = { action() })
                                .clip(RoundedCornerShape(18.dp))
                                .background(color = NeutralsGray500)
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 15.dp),
                        ) {
                            Icon(
                                painter = painterResource(id = icon),
                                contentDescription = null,
                                tint = NeutralsGray200,
                                modifier = Modifier.size(25.dp),
                            )
                            Text(
                                text = title,
                                fontFamily = MatrixBook,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}