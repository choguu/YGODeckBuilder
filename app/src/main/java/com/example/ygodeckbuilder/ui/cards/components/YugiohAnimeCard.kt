package com.example.ygodeckbuilder.ui.cards.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.LinkArrow
import com.example.ygodeckbuilder.ui.cards.extensions.toAnimeCardFrameDrawableRes
import com.example.ygodeckbuilder.ui.cards.extensions.toIconRes
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp30
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun YugiohAnimeCard(
    card: CardData,
    modifier: Modifier = Modifier,
) {
    card.cardImages?.first()?.croppedUrl?.let { imageUrl ->
        card.frameType?.let { frameType ->
            YugiohAnimeCardContent(
                attribute = card.attribute,
                starLevel = card.starLevel,
                linkLevel = card.linkLevel,
                linkArrows = card.linkArrows,
                scale = card.scale,
                attackPoints = card.attackPoints,
                defensePoints = card.defensePoints,
                croppedImageUrl = imageUrl,
                frameType = frameType,
                modifier = modifier,
            )
        }
    }
}

@Composable
private fun YugiohAnimeCardContent(
    attribute: CardAttribute?,
    starLevel: Int?,
    linkLevel: Int?,
    linkArrows: List<LinkArrow>?,
    scale: Int?,
    attackPoints: Int?,
    defensePoints: Int?,
    croppedImageUrl: String,
    frameType: CardFrameType,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    var heightDp by remember { mutableStateOf(0.dp) }
    val fontSize = (heightDp.value * BOTTOM_CONTAINER_POINTS_FONT_SIZE).sp

    Box(
        modifier = modifier
            .heightIn(max = CARD_MAX_HEIGHT_DP.dp)
            .aspectRatio(CARD_ASPECT_RATIO)
            .onGloballyPositioned {
                heightDp = with(density) { it.size.height.toDp() }
            },
    ) {

        Image(
            painter = painterResource(id = frameType.toAnimeCardFrameDrawableRes()),
            contentDescription = "Card Frame",
            modifier = Modifier.matchParentSize(),
        )
        AsyncImage(
            model = croppedImageUrl,
            contentDescription = "Card Artwork",
            contentScale = ContentScale.FillHeight,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = heightDp * CARD_ARTWORK_TOP_PADDING)
                .padding(horizontal = heightDp * CARD_ARTWORK_TOP_PADDING)
                .height(heightDp * CARD_ARTWORK_HEIGHT),
        )
        linkArrows?.let {
            LinkCardEmptyArrows(
                heightDp = heightDp,
                linkArrows = it,
            )
            LinkCardArrows(
                heightDp = heightDp,
                linkArrows = it,
            )
        }

        scale?.let {
            PendulumScaleBoxes(
                scale = it,
                fontSize = fontSize,
                heightDp = heightDp,
            )
        }


        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .height(heightDp * BOTTOM_CONTAINER_HEIGHT)
                .fillMaxWidth()
                .padding(horizontal = heightDp * BOTTOM_CONTAINER_HORIZONTAL_PADDING)
                .padding(vertical = heightDp * BOTTOM_CONTAINER_VERTICAL_PADDING)
        ) {
            IconsRow(
                starLevel = starLevel,
                linkLevel = linkLevel,
                isXyzFrame =
                    frameType == CardFrameType.XYZ || frameType == CardFrameType.XYZ_PENDULUM,
                heightDp = heightDp,
                attribute = attribute,
            )

            PointsText(
                attackPoints = attackPoints,
                defensePoints = defensePoints,
                linkLevel = linkLevel,
                fontSize = fontSize,
                heightDp = heightDp,
            )
        }

    }
}

private const val CARD_ARTWORK_HEIGHT = 0.712f
private const val CARD_ARTWORK_TOP_PADDING = 0.02f

private const val BOTTOM_CONTAINER_HEIGHT = 0.249f
private const val BOTTOM_CONTAINER_VERTICAL_PADDING = 0.012f
private const val BOTTOM_CONTAINER_HORIZONTAL_PADDING = 0.015f
private const val BOTTOM_CONTAINER_POINTS_FONT_SIZE = 0.08f

@Composable
private fun BoxScope.PendulumScaleBoxes(
    scale: Int,
    fontSize: TextUnit,
    heightDp: Dp
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .padding(bottom = heightDp * PENDULUM_SCALES_ROW_BOTTOM_PADDING)
            .padding(horizontal = heightDp * PENDULUM_SCALES_ROW_HORIZONTAL_PADDING)
    ) {
        PendulumScaleBox(
            imageRes = R.drawable.pendulum_left_arrow,
            scale = scale,
            fontSize = fontSize,
            heightDp = heightDp,
        )

        PendulumScaleBox(
            imageRes = R.drawable.pendulum_right_arrow,
            scale = scale,
            fontSize = fontSize,
            heightDp = heightDp,
        )
    }
}

private const val PENDULUM_SCALES_ROW_BOTTOM_PADDING = 0.266f
private const val PENDULUM_SCALES_ROW_HORIZONTAL_PADDING = 0.016f

@Composable
private fun PendulumScaleBox(
    @DrawableRes imageRes: Int,
    scale: Int,
    fontSize: TextUnit,
    heightDp: Dp,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(OverlaysWhiteOp30)
            .border(3.5.dp, Color.Gray)
            .padding(horizontal = heightDp * PENDULUM_SCALE_BOX_HORIZONTAL_PADDING)
            .padding(top = heightDp * PENDULUM_SCALE_BOX_TOP_PADDING)
    ) {
        Spacer(
            modifier = Modifier
                .height(heightDp * PENDULUM_SCALE_BOX_TOP_SPACER_HEIGHT)
                .width(heightDp * PENDULUM_SCALE_BOX_TOP_SPACER_WIDTH)
        )

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Pendulum arrow",
            modifier = Modifier.size(heightDp * PENDULUM_SCALE_ARROW_ICON_SIZE)
        )

        Text(
            text = "$scale",
            fontFamily = MatrixBook,
            fontWeight = FontWeight.W600,
            fontSize = fontSize,
            color = Color.Black,
            textAlign = TextAlign.Center,
        )
    }
}

private const val PENDULUM_SCALE_BOX_HORIZONTAL_PADDING = 0.025f
private const val PENDULUM_SCALE_BOX_TOP_PADDING = 0.001f
private const val PENDULUM_SCALE_BOX_TOP_SPACER_HEIGHT = 0.007f
private const val PENDULUM_SCALE_BOX_TOP_SPACER_WIDTH = 0.05f
private const val PENDULUM_SCALE_ARROW_ICON_SIZE = 0.05f

@Composable
private fun IconsRow(
    isXyzFrame: Boolean,
    linkLevel: Int?,
    starLevel: Int?,
    heightDp: Dp,
    attribute: CardAttribute?,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = heightDp * ICONS_ROW_HORIZONTAL_PADDING)
            .padding(top = heightDp * ICONS_ROW_TOP_PADDING)
    ) {
        Row(
            horizontalArrangement = if (isXyzFrame) Arrangement.Start else Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .weight(1f)
                .padding(end = heightDp * STAR_ROW_END_PADDING)
        ) {
            if (linkLevel == null) {
                starLevel?.let {
                    for (i in 0..<it) {
                        Spacer(modifier = Modifier.width(1.dp))
                        Image(
                            painter = painterResource(
                                id = if (isXyzFrame) R.drawable.xyz_star_level
                                else R.drawable.star_level
                            ),
                            contentDescription = "Attribute Image $i",
                            modifier = Modifier
                                .size(heightDp * STAR_ICON_HEIGHT)
                        )
                    }

                }
            }
        }
        attribute?.toIconRes()?.let { iconRes ->
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = "Attribute Image",
                modifier = Modifier
                    .size(heightDp * ATTRIBUTE_ICON_HEIGHT)
            )
        }
    }
}

private const val ICONS_ROW_TOP_PADDING = 0.01f
private const val ICONS_ROW_HORIZONTAL_PADDING = 0.045f
private const val STAR_ROW_END_PADDING = 0.035f
private const val STAR_ICON_HEIGHT = 0.045f
private const val ATTRIBUTE_ICON_HEIGHT = 0.065f

@Composable
private fun PointsText(
    attackPoints: Int?,
    defensePoints: Int?,
    linkLevel: Int?,
    fontSize: TextUnit,
    heightDp: Dp
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = heightDp * POINTS_ROW_HORIZONTAL_PADDING)
            .padding(top = heightDp * POINTS_ROW_TOP_PADDING)
    ) {
        attackPoints?.let {
            Text(
                text = "$it",
                fontFamily = MatrixBook,
                fontWeight = FontWeight.W600,
                fontSize = fontSize,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(start = heightDp * POINTS_TEXT_SIDE_PADDING)
                    .width(heightDp * POINTS_TEXT_WIDTH)
            )
        }

        linkLevel?.let {
            Text(
                text = "$it",
                fontFamily = MatrixBook,
                fontWeight = FontWeight.W600,
                fontSize = fontSize,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(heightDp * POINTS_TEXT_WIDTH)
            )
        }
        defensePoints?.let {
            Text(
                text = "$it",
                fontFamily = MatrixBook,
                fontWeight = FontWeight.W600,
                fontSize = fontSize,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(end = heightDp * POINTS_TEXT_SIDE_PADDING)
                    .width(heightDp * POINTS_TEXT_WIDTH)
            )
        }
    }
}

private const val POINTS_ROW_HORIZONTAL_PADDING = 0.03f
private const val POINTS_ROW_TOP_PADDING = 0.114f
private const val POINTS_TEXT_SIDE_PADDING = 0.065f
private const val POINTS_TEXT_WIDTH = 0.15f

@Composable
private fun BoxScope.LinkCardEmptyArrows(
    heightDp: Dp,
    linkArrows: List<LinkArrow>,
) {
    Image(
        painter = painterResource(id = R.drawable.empty_link_arrow_top_left),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopStart)
            .size((heightDp.value * 0.095).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP_LEFT)) 0f else 1f),
    )
    Image(
        painter = painterResource(id = R.drawable.empty_link_arrow_top),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopCenter)
            .size((heightDp.value * 0.18).dp)
            .offset(y = (heightDp.value * -0.066).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP)) 0f else 1f),
    )
    Image(
        painter = painterResource(id = R.drawable.empty_link_arrow_top_right),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopEnd)
            .offset(
                x = (heightDp.value * 0.003).dp,
                y = (heightDp.value * -0.004).dp,
            )
            .size((heightDp.value * 0.095).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP_RIGHT)) 0f else 1f),
    )
    Image(
        painter = painterResource(id = R.drawable.empty_link_arrow_left),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.CenterStart)
            .offset(
                x = (heightDp.value * -0.065).dp,
                y = (heightDp.value * -0.12).dp,
            )
            .size((heightDp.value * 0.165).dp)
            .alpha(if (linkArrows.contains(LinkArrow.LEFT)) 0f else 1f),
    )
    Image(
        painter = painterResource(id = R.drawable.empty_link_arrow_right),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .offset(
                x = (heightDp.value * 0.058).dp,
                y = (heightDp.value * -0.13).dp,
            )
            .size((heightDp.value * 0.16).dp)
            .alpha(if (linkArrows.contains(LinkArrow.RIGHT)) 0f else 1f),
    )
    Image(
        painter = painterResource(id = R.drawable.empty_link_studio_bottom_left),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(
                bottom = (heightDp.value * 0.24).dp,
            )
            .size((heightDp.value * 0.085).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM_LEFT)) 0f else 1f),
    )
    Image(
        painter = painterResource(id = R.drawable.empty_link_arrow_bottom),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .padding(bottom = (heightDp.value * 0.19).dp)
            .size((heightDp.value * 0.16).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM)) 0f else 1f),
    )
    Image(
        painter = painterResource(id = R.drawable.empty_link_arrow_bottom_right),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(
                bottom = (heightDp.value * 0.253).dp,
            )
            .size((heightDp.value * 0.075).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM_RIGHT)) 0f else 1f),
    )
}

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
            .offset(
                x = (heightDp.value * -0.012).dp,
                y = (heightDp.value * -0.012).dp,
            )
            .size((heightDp.value * 0.12).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP_LEFT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_top_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopCenter)
            .size((heightDp.value * 0.18).dp)
            .offset(y = (heightDp.value * -0.074).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_top_right_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.TopEnd)
            .offset(
                x = (heightDp.value * 0.003).dp,
                y = (heightDp.value * -0.004).dp,
            )
            .size((heightDp.value * 0.075).dp)
            .alpha(if (linkArrows.contains(LinkArrow.TOP_RIGHT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_left_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.CenterStart)
            .offset(
                x = (heightDp.value * -0.055).dp,
                y = (heightDp.value * -0.12).dp,
            )
            .size((heightDp.value * 0.165).dp)
            .alpha(if (linkArrows.contains(LinkArrow.LEFT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_right_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.CenterEnd)
            .offset(
                x = (heightDp.value * 0.058).dp,
                y = (heightDp.value * -0.13).dp,
            )
            .size((heightDp.value * 0.16).dp)
            .alpha(if (linkArrows.contains(LinkArrow.RIGHT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_bottom_left_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomStart)
            .padding(
                bottom = (heightDp.value * 0.23).dp,
            )
            .size((heightDp.value * 0.105).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM_LEFT)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_bottom_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .padding(bottom = (heightDp.value * 0.19).dp)
            .size((heightDp.value * 0.16).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM)) 1f else 0f),
    )
    Image(
        painter = painterResource(id = R.drawable.link_bottom_right_arrow),
        contentDescription = "Card Frame",
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(bottom = (heightDp.value * 0.25).dp)
            .size((heightDp.value * 0.09).dp)
            .alpha(if (linkArrows.contains(LinkArrow.BOTTOM_RIGHT)) 1f else 0f),
    )
}

@Preview
@Composable
private fun NormalMonsterCard() {
    YugiohAnimeCardContent(
        attribute = CardAttribute.LIGHT,
        starLevel = 4,
        linkLevel = null,
        linkArrows = null,
        scale = 3,
        attackPoints = 2000,
        defensePoints = 100,
        croppedImageUrl = "",
        frameType = CardFrameType.NORMAL,
    )
}