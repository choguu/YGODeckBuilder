package com.example.ygodeckbuilder.ui.duel.assistant.playerviews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.assistant.components.DuelAssistantIconButton
import com.example.ygodeckbuilder.ui.duel.assistant.components.DuelAssistantTextButton
import com.example.ygodeckbuilder.ui.duel.assistant.components.EdgyText

@Composable
internal fun CustomAmountView(
    theme: DuelAssistantTheme,
    tally: Int,
    onCustomAmountUIDigitClicked: (Int) -> Unit,
    onCustomAmountUIBackspaceClicked: () -> Unit,
    onPointChangeConfirmed: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 25.dp, vertical = 15.dp)
    ) {
        EdgyText(
            text = stringResource(R.string.duel_assistant_custom_amount_title),
            color = theme.color,
            strokeWidth = 10f,
            fontSize = 40.sp,
        )

        EdgyText(
            text = "$tally",
            color = theme.color,
            strokeWidth = 24f,
            fontSize = 52.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        listOf(listOf(1, 2, 3), listOf(4, 5, 6), listOf(7, 8, 9)).forEach { row ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                modifier = Modifier.padding(vertical = 2.dp)
            ) {
                row.forEach { digit ->
                    DuelAssistantTextButton(
                        theme = theme,
                        text = "$digit",
                        fontSize = 33.sp,
                        strokeWidth = 2.5f,
                        backgroundWidth = 100.dp,
                        backgroundHeight = 50.dp,
                        onClick = { onCustomAmountUIDigitClicked(digit) },
                    )
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(top = 2.dp)
        ) {
            DuelAssistantIconButton(
                theme = theme,
                iconRes = if (tally > 0) R.drawable.ic_backspace else R.drawable.ic_cancel_drawn,
                iconSize = if (tally > 0) 26.dp else 18.dp,
                iconTint = Color.Black,
                backgroundWidth = 70.dp,
                backgroundHeight = 45.dp,
                onClick = onCustomAmountUIBackspaceClicked,
            )
            DuelAssistantTextButton(
                theme = theme,
                text = "0",
                fontSize = 28.sp,
                strokeWidth = 2f,
                backgroundWidth = 100.dp,
                backgroundHeight = 50.dp,
                onClick = { onCustomAmountUIDigitClicked(0) },
            )
            DuelAssistantIconButton(
                theme = theme,
                iconRes = R.drawable.ic_check_drawn,
                iconSize = 20.dp,
                iconTint = Color.Black,
                backgroundWidth = 70.dp,
                backgroundHeight = 45.dp,
                onClick = onPointChangeConfirmed,
            )
        }
    }
}
