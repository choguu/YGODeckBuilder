package com.example.ygodeckbuilder.ui.decks.addcards

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.CardImage
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardType
import com.example.ygodeckbuilder.cardinfo.entities.enums.MonsterCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.TrapCardRace
import com.example.ygodeckbuilder.ui.cards.extensions.toBrush
import com.example.ygodeckbuilder.ui.cards.extensions.toCardFrameDrawableRes
import com.example.ygodeckbuilder.ui.cards.extensions.toCardTextColor
import com.example.ygodeckbuilder.ui.cards.extensions.toIconRes
import com.example.ygodeckbuilder.ui.cards.extensions.toInverseCardTextColor
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.CardArtworkBorder
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp15
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CardRow(
    isVisible: Boolean,
    counter: Int,
    card: CardData,
    maxCards: Int,
    isInfoModeEnabled: Boolean,
    onAddCardClicked: () -> Unit,
    onRemoveCardClicked: () -> Unit,
    onCardInfoClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val frameType: CardFrameType = card.frameType ?: CardFrameType.TOKEN

    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .alpha(if (isVisible) 1f else 0f)
            .then(if (!isVisible) Modifier.height(0.dp) else Modifier)
            .clip(RoundedCornerShape(15.dp))
            .border(
                if (counter > 0) 4.dp else 2.dp,
                color = if (counter > 0) Color.White else OverlaysWhiteOp15,
                shape = RoundedCornerShape(15.dp)
            )
            .background(brush = frameType.toBrush())
            .padding(horizontal = 10.dp)
            .noRippleClickable(enabled = isVisible) {
                if (isInfoModeEnabled) {
                    onAddCardClicked()
                } else {
                    onCardInfoClicked()
                }
            }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 2.dp)
                .padding(start = 7.dp, end = 10.dp)
        ) {
            card.cardImages?.first()?.croppedUrl?.let { croppedImageUrl ->
                AsyncImage(
                    model = croppedImageUrl,
                    contentDescription = "Card Artwork",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(vertical = 8.dp)
                        .size(50.dp)
                        .border(
                            2.5.dp,
                            color = CardArtworkBorder,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clip(RoundedCornerShape(10.dp)),
                )

                Spacer(Modifier.width(10.dp))
            }

            val iconRes =
                card.attribute?.toIconRes() ?: if (frameType == CardFrameType.SPELL) {
                    R.drawable.attribute_spell
                } else {
                    R.drawable.attribute_trap
                }

            val isXyzFrame =
                frameType == CardFrameType.XYZ || frameType == CardFrameType.XYZ_PENDULUM

            Column(
                modifier = Modifier.padding(top = 7.dp, bottom = 3.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(
                            end = card.race?.toCardFrameDrawableRes()?.let { 2.dp } ?: 0.dp
                        )
                    ) {
                        Image(
                            painter = painterResource(id = iconRes),
                            contentDescription = "Attribute Image",
                            modifier = Modifier
                                .size(25.dp)
                                .padding(bottom = 5.dp)
                                .padding(end = 5.dp)
                        )

                        card.race?.toCardFrameDrawableRes()?.let {
                            Image(
                                painter = painterResource(id = it),
                                contentDescription = "Attribute Image",
                                modifier = Modifier
                                    .size(25.dp)
                                    .padding(bottom = 5.dp)
                                    .padding(end = 5.dp)
                            )
                        }
                    }

                    Text(
                        text = card.name,
                        fontFamily = MatrixBook,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.W600,
                        color = frameType.toCardTextColor(),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.basicMarquee()
                    )

                    Spacer(Modifier.width(10.dp))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    card.starLevel?.let { starLevel ->
                        Text(
                            text = "$starLevel",
                            fontFamily = MatrixBook,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.W600,
                            color = frameType.toCardTextColor(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .basicMarquee()
                                .padding(end = 2.dp)
                        )

                        Image(
                            painter = painterResource(
                                id = if (isXyzFrame) R.drawable.xyz_star_level else R.drawable.star_level
                            ),
                            contentDescription = "Star icon",
                            modifier = Modifier
                                .size(23.dp)
                                .padding(all = 1.dp)
                                .padding(bottom = 5.dp)
                        )

                        Spacer(modifier = Modifier.width(4.dp))
                    }

                    card.scale?.let { starLevel ->
                        Image(
                            painter = painterResource(
                                id = R.drawable.pendulum_left_arrow
                            ),
                            contentDescription = "Star icon",
                            modifier = Modifier
                                .padding(all = 1.dp)
                                .padding(bottom = 5.dp)
                                .size(17.dp),
                        )

                        Text(
                            text = "$starLevel",
                            fontFamily = MatrixBook,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.W600,
                            color = frameType.toCardTextColor(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .basicMarquee()
                                .padding(end = 2.dp)
                        )

                        Image(
                            painter = painterResource(
                                id = R.drawable.pendulum_right_arrow
                            ),
                            contentDescription = "Star icon",
                            modifier = Modifier
                                .padding(all = 1.dp)
                                .padding(bottom = 5.dp)
                                .size(17.dp),
                        )

                        Spacer(modifier = Modifier.width(4.dp))
                    }

                    card.attackPoints?.let {
                        Text(
                            text = stringResource(id = R.string.attack_label, it),
                            fontFamily = MatrixBook,
                            fontWeight = FontWeight.W800,
                            fontSize = 18.sp,
                            color = frameType.toCardTextColor(),
                            textAlign = TextAlign.Center,
                        )

                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    card.defensePoints?.let {
                        Text(
                            text = stringResource(id = R.string.defense_label, it),
                            fontFamily = MatrixBook,
                            fontWeight = FontWeight.W800,
                            fontSize = 18.sp,
                            color = frameType.toCardTextColor(),
                            textAlign = TextAlign.Center,
                        )

                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    card.linkLevel?.let {
                        Text(
                            text = stringResource(id = R.string.link_label, it),
                            fontFamily = MatrixBook,
                            fontWeight = FontWeight.W800,
                            fontSize = 23.sp,
                            color = frameType.toCardTextColor(),
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }

        if (isInfoModeEnabled) {
            Icon(
                painter = painterResource(id = R.drawable.ic_info),
                contentDescription = null,
                tint = frameType.toCardTextColor(),
                modifier = Modifier
                    .clip(CircleShape)
                    .noRippleClickable(onClick = onCardInfoClicked)
                    .size(42.dp)
                    .padding(vertical = 5.dp, horizontal = 5.dp),
            )
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_remove),
                    contentDescription = null,
                    tint = frameType.toInverseCardTextColor(),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable(enabled = counter > 0) {
                            onRemoveCardClicked()
                        }
                        .background(
                            frameType.toCardTextColor()
                                .copy(alpha = if (counter > 0) 1f else 0.4f)
                        )
                        .size(28.dp)
                        .padding(4.dp),
                )
                Text(
                    text = "$counter",
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.W800,
                    fontSize = 32.sp,
                    color = frameType.toCardTextColor(),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 5.dp),
                )

                Icon(
                    painter = painterResource(id = R.drawable.ic_add),
                    contentDescription = null,
                    tint = frameType.toInverseCardTextColor(),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable(enabled = counter < maxCards) {
                            onAddCardClicked()
                        }
                        .background(
                            frameType.toCardTextColor()
                                .copy(alpha = if (counter < maxCards) 1f else 0.4f)
                        )
                        .size(28.dp)
                        .padding(vertical = 5.dp, horizontal = 5.dp),
                )
            }
        }
    }
}

@Preview
@Composable
private fun CardRowPreview() {
    CardRow(
        isVisible = true,
        counter = 1,
        card = CardData(
            id = 0,
            name = "Blazing Inpachi",
            typeline = emptyList(),
            type = CardType.NORMAL_MONSTER,
            humanReadableCardType = "",
            frameType = CardFrameType.NORMAL,
            description = "",
            race = MonsterCardRace.PYRO,
            attackPoints = 1850,
            defensePoints = 100,
            starLevel = 4,
            linkLevel = null,
            linkArrows = null,
            scale = null,
            attribute = CardAttribute.FIRE,
            archetype = null,
            ygoprodeckUrl = "",
            cardSets = null,
            cardImages = listOf(CardImage(0, "", "", "")),
            cardPrices = null,
        ),
        maxCards = 3,
        isInfoModeEnabled = false,
        onAddCardClicked = {},
        onRemoveCardClicked = {},
        onCardInfoClicked = {},
        modifier = Modifier.width(600.dp),
    )
}

@Preview
@Composable
private fun PendulumCardRowPreview() {
    CardRow(
        isVisible = true,
        counter = 3,
        card = CardData(
            id = 0,
            name = "Odd-Eyes Pendulum Dragon",
            typeline = emptyList(),
            type = CardType.PENDULUM_EFFECT_MONSTER,
            humanReadableCardType = "",
            frameType = CardFrameType.EFFECT_PENDULUM,
            description = "",
            race = MonsterCardRace.DRAGON,
            attackPoints = 1850,
            defensePoints = 100,
            starLevel = null,
            linkLevel = null,
            linkArrows = null,
            scale = 8,
            attribute = CardAttribute.DARK,
            archetype = null,
            ygoprodeckUrl = "",
            cardSets = null,
            cardImages = listOf(CardImage(0, "", "", "")),
            cardPrices = null,
        ),
        maxCards = 3,
        isInfoModeEnabled = false,
        onAddCardClicked = {},
        onRemoveCardClicked = {},
        onCardInfoClicked = {},
        modifier = Modifier.width(600.dp),
    )
}

@Preview
@Composable
private fun TrapCardRowPreview() {
    CardRow(
        isVisible = true,
        counter = 0,
        card = CardData(
            id = 0,
            name = "Call of the Haunted",
            typeline = emptyList(),
            type = CardType.TRAP_CARD,
            humanReadableCardType = "",
            frameType = CardFrameType.TRAP,
            description = "",
            race = TrapCardRace.CONTINUOUS,
            attackPoints = null,
            defensePoints = null,
            starLevel = null,
            linkLevel = null,
            linkArrows = null,
            scale = null,
            attribute = null,
            archetype = null,
            ygoprodeckUrl = "",
            cardSets = null,
            cardImages = listOf(CardImage(0, "", "", "")),
            cardPrices = null,
        ),
        maxCards = 3,
        isInfoModeEnabled = false,
        onAddCardClicked = {},
        onRemoveCardClicked = {},
        onCardInfoClicked = {},
        modifier = Modifier.width(600.dp),
    )
}
