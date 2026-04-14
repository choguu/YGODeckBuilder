package com.example.ygodeckbuilder.ui.duel.assistant.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.duel.DuelAssistantTheme

@Composable
internal fun GameOverDialog(
    theme: DuelAssistantTheme,
    onDialogDismissed: () -> Unit,
    onDialogConfirmed: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 20.dp,
            alignment = Alignment.CenterVertically
        ),
        modifier = modifier
            .clip(shape = CutCornerShape(size = 30.dp))
            .background(color = Color.Black)
            .background(color = theme.color.copy(alpha = 0.8f))
            .border(
                border = BorderStroke(width = 8.dp, color = Color.Black),
                shape = CutCornerShape(size = 30.dp),
            )
            .padding(all = 20.dp)
    ) {

        EdgyText(
            text = stringResource(R.string.duel_assistant_end_duel_dialog_title),
            color = theme.color,
            strokeWidth = 14f,
            fontSize = 48.sp,
            modifier = Modifier,
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(60.dp),
            modifier = Modifier
                .padding(horizontal = 5.dp)
        ) {
            DuelAssistantIconButton(
                theme = theme,
                iconRes = R.drawable.ic_cancel_drawn,
                iconSize = 24.dp,
                iconTint = Color.Black,
                backgroundWidth = 60.dp,
                backgroundHeight = 50.dp,
                onClick = onDialogDismissed,
            )

            DuelAssistantIconButton(
                theme = theme,
                iconRes = R.drawable.ic_check_drawn,
                iconSize = 24.dp,
                iconTint = Color.Black,
                backgroundWidth = 60.dp,
                backgroundHeight = 50.dp,
                onClick = onDialogConfirmed,
            )
        }
    }
}

@Preview
@Composable
private fun GameOverDialogPreview() {
    GameOverDialog(
        theme = DuelAssistantTheme.SLIFER,
        onDialogDismissed = {},
        onDialogConfirmed = {},
        modifier = Modifier.height(200.dp).width(300.dp)
    )
}