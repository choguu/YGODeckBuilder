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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.duel.assistant.Amount
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme
import com.example.ygodeckbuilder.ui.duel.assistant.Operation
import com.example.ygodeckbuilder.ui.duel.assistant.components.DuelAssistantIconButton
import com.example.ygodeckbuilder.ui.duel.assistant.components.DuelAssistantTextButton
import com.example.ygodeckbuilder.ui.duel.assistant.components.EdgyText


@Composable
internal fun PointChangeView(
    theme: DuelAssistantTheme,
    tally: Int,
    operation: Operation,
    onPointAmountButtonClicked: (Amount) -> Unit,
    onCustomAmountClicked: () -> Unit,
    onPointChangeDismissed: () -> Unit,
    onPointChangeConfirmed: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(vertical = 15.dp),
    ) {
        EdgyText(
            text = if (operation == Operation.PLUS) "Add points" else "Subtract points",
            color = theme.color,
            strokeWidth = 10f,
            fontSize = 45.sp,
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 5.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                listOf(Amount.FIFTY, Amount.ONE_HUNDRED, Amount.TWO_HUNDRED).forEach { amount ->
                    DuelAssistantTextButton(
                        theme = theme,
                        text = "${amount.value}",
                        fontSize = 40.sp,
                        strokeWidth = 3f,
                        backgroundWidth = 100.dp,
                        backgroundHeight = 65.dp,
                        onClick = { onPointAmountButtonClicked(amount) },
                    )
                }
            }

            EdgyText(
                text = "$tally",
                color = theme.color,
                strokeWidth = 30f,
                fontSize = 80.sp,
            )

//            AnimatedLifePoints( TODO(DOGU): consider this as a better option?
//                targetValue = tally.toFloat(),
//                color = theme.color,
//                strokeWidth = 30f,
//                fontSize = 80.sp,
//            )

            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                listOf(
                    Amount.FIVE_HUNDRED,
                    Amount.ONE_THOUSAND,
                    Amount.TWO_THOUSAND
                ).forEach { amount ->
                    DuelAssistantTextButton(
                        theme = theme,
                        text = "${amount.value}",
                        fontSize = if (amount.value > 999) 35.sp else 40.sp,
                        strokeWidth = 3f,
                        backgroundWidth = 100.dp,
                        backgroundHeight = 65.dp,
                        onClick = { onPointAmountButtonClicked(amount) },
                    )
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                space = 40.dp,
                alignment = Alignment.CenterHorizontally,
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            DuelAssistantIconButton(
                theme = theme,
                iconRes = R.drawable.ic_cancel_drawn,
                iconSize = 24.dp,
                iconTint = Color.Black,
                backgroundWidth = 60.dp,
                backgroundHeight = 50.dp,
                onClick = onPointChangeDismissed,
            )
            DuelAssistantIconButton(
                theme = theme,
                iconRes = R.drawable.ic_abacus,
                iconSize = 30.dp,
                iconTint = Color.Black,
                backgroundWidth = 80.dp,
                backgroundHeight = 60.dp,
                onClick = onCustomAmountClicked,
            )
            DuelAssistantIconButton(
                theme = theme,
                iconRes = R.drawable.ic_check_drawn,
                iconSize = 24.dp,
                iconTint = Color.Black,
                backgroundWidth = 60.dp,
                backgroundHeight = 50.dp,
                onClick = onPointChangeConfirmed,
            )
        }
    }
}