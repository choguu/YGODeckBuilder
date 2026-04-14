package com.example.ygodeckbuilder.ui.cards.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.imageLoader
import coil.request.ImageRequest
import coil.size.Precision
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.ParsedDescriptions
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.LinkArrow
import com.example.ygodeckbuilder.cardinfo.entities.enums.SpellCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.TrapCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.isPendulum
import com.example.ygodeckbuilder.ui.cards.extensions.toCardFrameDrawableRes
import com.example.ygodeckbuilder.ui.cards.extensions.toCardTextColor
import com.example.ygodeckbuilder.ui.cards.extensions.toIconRes
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook
import com.example.ygodeckbuilder.ui.theme.typography.MatrixII
import com.example.ygodeckbuilder.ui.theme.typography.StoneSeriff

@Composable
fun YugiohCard(
    title: String,
    attribute: CardAttribute?,
    typeLine: List<String>?,
    starLevel: Int?,
    linkLevel: Int?,
    linkArrows: List<LinkArrow>?,
    scale: Int?,
    attackPoints: Int?,
    defensePoints: Int?,
    race: CardRace?,
    croppedImageUrl: String,
    parsedDescriptions: ParsedDescriptions,
    frameType: CardFrameType,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    var heightDp by remember { mutableStateOf(0.dp) }

    Box(
        modifier = modifier
            .heightIn(max = CARD_MAX_HEIGHT_DP.dp)
            .aspectRatio(CARD_ASPECT_RATIO)
            .onGloballyPositioned {
                heightDp = with(density) { it.size.height.toDp() }
            },
    ) {
        val artworkTopPaddingRatio =
            if (frameType.isPendulum()) PENDULUM_CARD_ARTWORK_TOP_PADDING_RATIO
            else CARD_ARTWORK_TOP_PADDING_RATIO

        val artworkRatioHeight = if (frameType.isPendulum()) PENDULUM_CARD_ARTWORK_RATIO_HEIGHT
        else CARD_ARTWORK_RATIO

        val artworkRatioWidth = if (frameType.isPendulum()) PENDULUM_CARD_ARTWORK_RATIO_WIDTH
        else CARD_ARTWORK_RATIO

        AsyncImage(
            model = croppedImageUrl,
            contentDescription = "Card Artwork",
            contentScale = if (frameType.isPendulum()) ContentScale.FillBounds else ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = heightDp * artworkTopPaddingRatio)
                .height(heightDp * (artworkRatioHeight))
                .width(heightDp * (artworkRatioWidth)),
        )
        Image(
            painter = painterResource(id = frameType.toCardFrameDrawableRes()),
            contentDescription = "Card Frame",
            modifier = Modifier.matchParentSize(),
        )
        linkArrows?.let {
            LinkCardArrows(
                heightDp = heightDp,
                linkArrows = it,
            )
        }
        CardHeader(
            heightDp = heightDp * CARD_HEADER_HEIGHT_RATIO,
            widthDp = heightDp * CARD_HEADER_WIDTH_RATIO,
            title = title,
            attribute = attribute,
            frameType = frameType,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = heightDp * CARD_HEADER_TOP_PADDING_RATIO)
        )
        CardSubHeader(
            starLevel = starLevel,
            hasLinkLevel = linkLevel != null,
            race = race,
            frameType = frameType,
            heightDp = heightDp * CARD_SUB_HEADER_HEIGHT_RATIO,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = heightDp * CARD_SUB_HEADER_TOP_PADDING_RATIO)
                .width(heightDp * CARD_SUB_HEADER_WIDTH_RATIO)
        )
        scale?.let {
            PendulumCardBottomContainer(
                heightDp = heightDp * PENDULUM_CARD_BOTTOM_CONTAINER_HEIGHT_RATIO,
                description = parsedDescriptions.pendulumEffect ?: "",
                scale = it,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(bottom = heightDp * (CARD_BOTTOM_CONTAINER_HEIGHT_RATIO + CARD_BOTTOM_CONTAINER_BOTTOM_PADDING_RATIO))
                    .width(heightDp * PENDULUM_CARD_BOTTOM_CONTAINER_WIDTH_RATIO),
            )
        }
        CardBottomContainer(
            heightDp = heightDp * CARD_BOTTOM_CONTAINER_HEIGHT_RATIO,
            typeLine = typeLine,
            description = parsedDescriptions.monsterEffect,
            attackPoints = attackPoints,
            defensePoints = defensePoints,
            linkLevel = linkLevel,
            frameType = frameType,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = heightDp * CARD_BOTTOM_CONTAINER_BOTTOM_PADDING_RATIO)
                .width(heightDp * CARD_BOTTOM_CONTAINER_WIDTH_RATIO),
        )
    }
}

const val CARD_MAX_HEIGHT_DP = 450
const val CARD_ASPECT_RATIO = 0.686f // 813/1185

private const val CARD_HEADER_TOP_PADDING_RATIO = 0.0464f
private const val CARD_HEADER_HEIGHT_RATIO = 0.064f
private const val CARD_HEADER_WIDTH_RATIO = 0.595f

private const val CARD_SUB_HEADER_TOP_PADDING_RATIO = 0.122f
private const val CARD_SUB_HEADER_WIDTH_RATIO = 0.546f
private const val CARD_SUB_HEADER_HEIGHT_RATIO = 0.0465f

private const val CARD_ARTWORK_TOP_PADDING_RATIO = 0.185f
private const val PENDULUM_CARD_ARTWORK_TOP_PADDING_RATIO = 0.182f
private const val CARD_ARTWORK_RATIO = 0.519f
private const val PENDULUM_CARD_ARTWORK_RATIO_HEIGHT = 0.8f
private const val PENDULUM_CARD_ARTWORK_RATIO_WIDTH = 0.6f

private const val PENDULUM_CARD_BOTTOM_CONTAINER_HEIGHT_RATIO = 0.109f
private const val PENDULUM_CARD_BOTTOM_CONTAINER_WIDTH_RATIO = 0.65f

private const val CARD_BOTTOM_CONTAINER_HEIGHT_RATIO = 0.199f
private const val CARD_BOTTOM_CONTAINER_WIDTH_RATIO = 0.583f
private const val CARD_BOTTOM_CONTAINER_BOTTOM_PADDING_RATIO = 0.057f

@Composable
private fun BoxScope.LinkCardArrows(
    heightDp: Dp,
    linkArrows: List<LinkArrow>,
) {
    Image(
        painter = painterResource(id = R.drawable.link_top_left_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopStart)
            .padding(
                top = (heightDp.value * 0.145).dp,
                start = (heightDp.value * 0.045).dp
            )
            .size((heightDp.value * 0.09).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP_LEFT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_top_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopCenter)
            .padding(top = (heightDp.value * 0.09).dp)
            .size((heightDp.value * 0.15).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_top_right_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopEnd)
            .padding(
                top = (heightDp.value * 0.151).dp,
                end = (heightDp.value * 0.051).dp
            )
            .size((heightDp.value * 0.075).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP_RIGHT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_left_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.CenterStart)
            .padding(bottom = (heightDp.value * 0.11).dp)
            .size((heightDp.value * 0.14).dp)
            .alpha(if (linkArrows.contains(LinkArrow.LEFT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_right_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .padding(bottom = (heightDp.value * 0.12).dp)
            .size((heightDp.value * 0.13).dp)
            .alpha(if (linkArrows.contains(LinkArrow.RIGHT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_bottom_left_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(
                bottom = (heightDp.value * 0.26).dp,
                start = (heightDp.value * 0.051).dp
            )
            .size((heightDp.value * 0.085).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM_LEFT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_bottom_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .padding(bottom = (heightDp.value * 0.216).dp)
            .size((heightDp.value * 0.13).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_bottom_right_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(
                bottom = (heightDp.value * 0.263).dp,
                end = (heightDp.value * 0.052).dp
            )
            .size((heightDp.value * 0.075).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM_RIGHT)) 1f else 0f),
    )
}

@Composable
private fun CardHeader(
    heightDp: Dp,
    widthDp: Dp,
    title: String,
    attribute: CardAttribute?,
    frameType: CardFrameType,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
        modifier = modifier
            .height(heightDp)
            .width(widthDp)
            .padding(horizontal = 4.dp),
    ) {
        Box(
            modifier = Modifier
                .weight(1f) // Ensures the text takes up remaining space
                .padding(end = 8.dp) // Adds space between the text and image
        ) {
            Text(
                text = title,
                fontFamily = MatrixBook,
                fontSize = (heightDp.value * CARD_HEADER_TEXT_RATIO).sp,
                color = frameType.toCardTextColor(),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.basicMarquee()
            )
        }

        val iconRes =
            attribute?.toIconRes() ?: if (frameType == CardFrameType.SPELL) {
                R.drawable.attribute_spell
            } else {
                R.drawable.attribute_trap
            }

        Image(
            painter = painterResource(id = iconRes),
            contentDescription = "Attribute Image",
            modifier = Modifier.size(heightDp)
        )
    }
}


private const val CARD_HEADER_TEXT_RATIO = 1.05f


@Composable
private fun CardSubHeader(
    starLevel: Int?,
    hasLinkLevel: Boolean,
    race: CardRace?,
    frameType: CardFrameType,
    heightDp: Dp,
    modifier: Modifier = Modifier,
) {
    val isXyzFrame = frameType == CardFrameType.XYZ || frameType == CardFrameType.XYZ_PENDULUM
    Row(
        horizontalArrangement = if (isXyzFrame) Arrangement.Start else Arrangement.End,
        modifier = modifier.height(heightDp),
    ) {
        if (!hasLinkLevel) {

            starLevel?.let {
                for (i in 0..<it) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Image(
                        painter = painterResource(
                            id = if (isXyzFrame) R.drawable.xyz_star_level else R.drawable.star_level
                        ),
                        contentDescription = "Star icon $i",
                        modifier = Modifier.fillMaxHeight()
                    )
                }

            } ?: race?.toCardFrameDrawableRes().let { iconRes ->
                val fontSize = (heightDp.value * CARD_SUB_HEADER_TEXT_RATIO).sp
                Row(
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Text(
                        text = "[",
                        fontSize = fontSize,
                        fontFamily = StoneSeriff,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                    )
                    Text(
                        text = stringResource(
                            if (race is TrapCardRace) R.string.trap_card_label
                            else R.string.spell_card_label
                        ),
                        fontFamily = StoneSeriff,
                        fontSize = fontSize,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                    )
                    iconRes?.let {
                        Spacer(modifier = Modifier.width(4.dp))
                        Image(
                            painter = painterResource(id = it),
                            contentDescription = "Card Race Icon",
                            modifier = Modifier
                                .height(heightDp * CARD_SUB_HEADER_ICON_RATIO)
                                .padding(bottom = 2.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                    }
                    Text(
                        text = "]",
                        fontFamily = StoneSeriff,
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                    )
                }
            }
        }
    }
}

private const val CARD_SUB_HEADER_TEXT_RATIO = 0.7f
private const val CARD_SUB_HEADER_ICON_RATIO = 0.8f

@Composable
private fun PendulumCardBottomContainer(
    heightDp: Dp,
    description: String,
    scale: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.height(heightDp),
    ) {
        val scaleFontSize = (heightDp.value * PENDULUM_CARD_SCALE_POINTS_FONT_SIZE_RATIO).sp

        Text(
            text = "$scale",
            fontFamily = MatrixBook,
            fontWeight = FontWeight.W800,
            fontSize = scaleFontSize,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(
                top = (heightDp.value * 0.35).dp,
                start = (heightDp.value * 0.57).dp,
                end = (heightDp.value * 0.25).dp,
            )
        )

        var descFontSize by remember(heightDp) {
            mutableFloatStateOf(
                heightDp.value * CARD_BOTTOM_CONTAINER_DESCRIPTION_FONT_SIZE_INITIAL_RATIO
            )
        }
        var isOverflowing by remember { mutableStateOf(false) }

        LaunchedEffect(isOverflowing, heightDp) {
            while (isOverflowing) {
                descFontSize *= 0.9f
                isOverflowing = false
            }
        }

        Text(
            text = description,
            fontSize = descFontSize.sp,
            lineHeight = descFontSize.sp,
            textAlign = TextAlign.Start,
            fontFamily = MatrixII,
            color = Color.Black.copy(alpha = 0.75f),
            onTextLayout = { textLayoutResult ->
                if (textLayoutResult.didOverflowHeight) {
                    isOverflowing = true
                }
            },
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 3.dp)
                .weight(1f),
        )

        Text(
            text = "$scale",
            fontFamily = MatrixBook,
            fontWeight = FontWeight.W800,
            fontSize = scaleFontSize,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(
                top = (heightDp.value * 0.35).dp,
                start = (heightDp.value * 0.36).dp,
                end = (heightDp.value * 0.28).dp,
            )
        )
    }
}

private const val PENDULUM_CARD_SCALE_POINTS_FONT_SIZE_RATIO = 0.45f

@Composable
private fun CardBottomContainer(
    heightDp: Dp,
    typeLine: List<String>?,
    description: String,
    attackPoints: Int?,
    defensePoints: Int?,
    linkLevel: Int?,
    frameType: CardFrameType,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.height(heightDp)
    ) {
        typeLine?.let { types ->
            Row(
                verticalAlignment = Alignment.Top
            ) {
                val fontSize = (heightDp.value * CARD_BOTTOM_CONTAINER_TYPE_LINE_FONT_SIZE_RATIO).sp
                Text(
                    text = "[",
                    fontSize = fontSize,
                    fontFamily = StoneSeriff,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                )
                types.forEach { type ->
                    if (types.last() != type || type == "Effect") {
                        if (types.first() != type) {
                            Text(
                                text = "/",
                                fontFamily = StoneSeriff,
                                fontSize = fontSize,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                            )
                        }
                        Text(
                            text = type,
                            fontFamily = StoneSeriff,
                            fontSize = fontSize,
                            color = Color.Black,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
                Text(
                    text = "]",
                    fontFamily = StoneSeriff,
                    fontSize = fontSize,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                )
            }
        } ?: run {
            Spacer(modifier = Modifier.height(6.dp))
        }

        var descFontSize by remember(heightDp) {
            mutableFloatStateOf(
                heightDp.value * CARD_BOTTOM_CONTAINER_DESCRIPTION_FONT_SIZE_INITIAL_RATIO
            )
        }
        var isOverflowing by remember { mutableStateOf(false) }

        LaunchedEffect(isOverflowing, heightDp) {
            while (isOverflowing) {
                descFontSize *= 0.95f
                isOverflowing = false
            }
        }

        Text(
            text = description,
            fontSize = descFontSize.sp,
            lineHeight = descFontSize.sp,
            textAlign = TextAlign.Start,
            fontFamily = MatrixII,
            fontStyle = if (frameType === CardFrameType.NORMAL) FontStyle.Italic else null,
            color = Color.Black.copy(alpha = 0.75f),
            onTextLayout = { textLayoutResult ->
                if (textLayoutResult.didOverflowHeight) {
                    isOverflowing = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 3.dp),
        )

        Row(
            horizontalArrangement = Arrangement.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 2.dp)
                .drawBehind {
                    drawLine(
                        color = Color.Black,
                        start = Offset(0f, 0f),
                        end = Offset(size.width, 0f),
                        strokeWidth = 4f,
                    )
                },
        ) {
            val fontSize = (heightDp.value * CARD_BOTTOM_CONTAINER_POINTS_FONT_SIZE_RATIO).sp
            attackPoints?.let {
                Text(
                    text = stringResource(id = R.string.attack_label, it),
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.W800,
                    fontSize = fontSize,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            defensePoints?.let {
                Text(
                    text = stringResource(id = R.string.defense_label, it),
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.Bold,
                    fontSize = fontSize,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                )
            } ?: linkLevel?.let {
                Text(
                    text = stringResource(id = R.string.link_label, it),
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.Bold,
                    fontSize = fontSize,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

private const val CARD_BOTTOM_CONTAINER_TYPE_LINE_FONT_SIZE_RATIO = 0.14f
private const val CARD_BOTTOM_CONTAINER_DESCRIPTION_FONT_SIZE_INITIAL_RATIO = 0.14f
private const val CARD_BOTTOM_CONTAINER_POINTS_FONT_SIZE_RATIO = 0.19f

@Preview
@Composable
private fun NormalMonsterCard() {
    YugiohCard(
        title = "Alexandrite Dragon",
        attribute = CardAttribute.LIGHT,
        starLevel = 4,
        linkLevel = null,
        linkArrows = null,
        scale = null,
        typeLine = listOf("Dragon", "Normal"),
        race = null,
        attackPoints = 2000,
        defensePoints = 100,
        parsedDescriptions = ParsedDescriptions(
            null,
            "Many of the czars' lost jewels can be found in the scales of this " +
                "priceless dragon. Its creator remains a mystery, along with how they acquired " +
                "the imperial treasures. But whosoever finds this dragon has hit the jackpot... " +
                "whether they know it or not.",
            ),
        croppedImageUrl = "",
        frameType = CardFrameType.NORMAL,
    )
}

@Preview
@Composable
private fun PendulumMonsterCard() {
    YugiohCard(
        title = "Odd-Eyes Pendulum Dragon",
        attribute = CardAttribute.DARK,
        starLevel = 7,
        linkLevel = null,
        linkArrows = null,
        scale = 4,
        typeLine = listOf("Dragon", "Pendulum", "Effect"),
        race = null,
        attackPoints = 2500,
        defensePoints = 2000,
        parsedDescriptions = ParsedDescriptions(
            "You can reduce the battle damage you take from an attack involving " +
                    "a Pendulum Monster you control to 0. During your End Phase: You can destroy " +
                    "this card, and if you do, add 1 Pendulum Monster with 1500 or less ATK from " +
                    "your Deck to your hand. You can only use each Pendulum Effect of " +
                    "\\\"Odd-Eyes Pendulum Dragon\\\" once per turn.",
            "If this card battles an opponent's monster, any battle damage this " +
                    "card inflicts to your opponent is " +
                    "doubled.\",\"race\":\"Dragon\",\"pend_desc\":\"You can reduce the battle " +
                    "damage you take from an attack involving a Pendulum Monster you control to " +
                    "0. During your End Phase: You can destroy this card, and if you do, add 1 " +
                    "Pendulum Monster with 1500 or less ATK from your Deck to your hand. You can " +
                    "only use each Pendulum Effect of \\\"Odd-Eyes Pendulum Dragon\\\" once per " +
                    "turn.\",\"monster_desc\":\"If this card battles an opponent's monster, any " +
                    "battle damage this card inflicts to your opponent is doubled.",
        ),
        croppedImageUrl = "",
        frameType = CardFrameType.EFFECT_PENDULUM,
    )
}

@Preview
@Composable
private fun LinkMonsterCard() {
    YugiohCard(
        title = "Decode Talker",
        attribute = CardAttribute.DARK,
        starLevel = 7,
        linkLevel = 3,
        linkArrows = listOf(LinkArrow.TOP, LinkArrow.BOTTOM_LEFT, LinkArrow.BOTTOM_RIGHT),
        scale = null,
        typeLine = listOf("Cyberse", "Link", "Effect"),
        race = null,
        attackPoints = 2300,
        defensePoints = null,
        parsedDescriptions = ParsedDescriptions(
            null,
            "2+ Effect Monsters\nGains 500 ATK for each monster it points to. " +
                    "When your opponent activates a card or effect that targets a card(s) you " +
                    "control (Quick Effect): You can Tribute 1 monster this card points to; " +
                    "negate the activation, and if you do, destroy that card."
        ),
        croppedImageUrl = "",
        frameType = CardFrameType.LINK,
    )
}

@Preview
@Composable
private fun FieldSpellCard() {
    YugiohCard(
        title = "Molten Destruction",
        attribute = null,
        starLevel = null,
        linkLevel = null,
        linkArrows = null,
        scale = null,
        typeLine = null,
        attackPoints = null,
        defensePoints = null,
        race = SpellCardRace.FIELD,
        parsedDescriptions = ParsedDescriptions(
            null,
            "Target 1 monster in either GY; Special Summon it.",
        ),
        croppedImageUrl = "",
        frameType = CardFrameType.SPELL,
    )
}

@Preview
@Composable
private fun NormalTrapCard() {
    YugiohCard(
        title = "Compulsory Evacuation Device",
        attribute = null,
        starLevel = null,
        linkLevel = null,
        linkArrows = null,
        scale = null,
        typeLine = null,
        attackPoints = null,
        defensePoints = null,
        race = TrapCardRace.NORMAL,
        parsedDescriptions = ParsedDescriptions(
            null,
            "Activate this card by targeting 1 monster in your GY; Special Summon " +
                    "that target in Attack Position. When this card leaves the field, destroy that " +
                    "monster. When that monster is destroyed, destroy this card.",
        ),
        croppedImageUrl = "",
        frameType = CardFrameType.TRAP,
    )
}
