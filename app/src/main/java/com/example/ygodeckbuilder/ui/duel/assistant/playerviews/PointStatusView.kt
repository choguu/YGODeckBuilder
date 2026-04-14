package com.example.ygodeckbuilder.ui.duel.assistant.playerviews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.assistant.Operation
import com.example.ygodeckbuilder.ui.duel.assistant.components.AnimatedLifePoints
import com.example.ygodeckbuilder.ui.duel.assistant.components.DuelAssistantTextButton

@Composable
internal fun PointStatusView(
    theme: DuelAssistantTheme,
    points: Float,
    onDoublePointsClicked: () -> Unit,
    onHalvePointsClicked: () -> Unit,
    onPointChangeOperationClicked: (Operation) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(horizontal = 25.dp, vertical = 30.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            DuelAssistantTextButton(
                theme = theme,
                text = "x2",
                fontSize = 35.sp,
                strokeWidth = 2.5f,
                backgroundWidth = 100.dp,
                backgroundHeight = 75.dp,
                onClick = onDoublePointsClicked,
            )

            DuelAssistantTextButton(
                theme = theme,
                text = "/2",
                fontSize = 35.sp,
                strokeWidth = 2f,
                backgroundWidth = 100.dp,
                backgroundHeight = 75.dp,
                onClick = onHalvePointsClicked,
            )
        }

        AnimatedLifePoints(
            targetValue = points,
            color = theme.color,
            strokeWidth = 35f,
            fontSize = 130.sp,
            modifier = Modifier.padding(vertical = 10.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            DuelAssistantTextButton(
                theme = theme,
                text = "+",
                textOffset = Offset(x = -1.5f, y = 3f),
                fontSize = 60.sp,
                strokeWidth = 5f,
                backgroundWidth = 100.dp,
                backgroundHeight = 75.dp,
                onClick = { onPointChangeOperationClicked(Operation.PLUS) },
            )

            DuelAssistantTextButton(
                theme = theme,
                text = "-",
                textOffset = Offset(x = 0f, y = -1.5f),
                fontSize = 70.sp,
                strokeWidth = 3.5f,
                backgroundWidth = 100.dp,
                backgroundHeight = 75.dp,
                onClick = { onPointChangeOperationClicked(Operation.MINUS) },
                modifier = Modifier,
            )
        }
    }
}
