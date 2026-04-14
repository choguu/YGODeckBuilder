package com.example.ygodeckbuilder.ui.decks.deckcollection

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray550
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp15
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun CreateDeckDialog(
    importMode: Boolean,
    onDialogDismissed: () -> Unit,
    onDialogConfirmed: (String, String?) -> Unit,
) {
    var deckNameValue by remember {
        mutableStateOf("")
    }

    var deckCodeValue by remember {
        mutableStateOf("")
    }

    Dialog(onDismissRequest = onDialogDismissed) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(NeutralsGray550)
                .padding(vertical = 20.dp, horizontal = 20.dp),
        ) {
            Text(
                text = stringResource(R.string.deck_create_deck_name_label),
                color = Color.White,
                fontFamily = MatrixBook,
                fontWeight = FontWeight.SemiBold,
                fontSize = 30.sp,
                textAlign = TextAlign.Center,
            )

            TextField(
                textStyle = TextStyle(
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.Normal,
                    fontSize = 28.sp,
                ),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = OverlaysWhiteOp15,
                    unfocusedContainerColor = OverlaysWhiteOp15,
                ),
                maxLines = 1,
                value = deckNameValue,
                onValueChange = { deckNameValue = it },
            )

            if (importMode) {
                Spacer(Modifier.height(5.dp))

                Text(
                    text = stringResource(R.string.deck_create_deck_code_label),
                    color = Color.White,
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center,
                )

                TextField(
                    textStyle = TextStyle(
                        fontFamily = MatrixBook,
                        fontWeight = FontWeight.Normal,
                        fontSize = 28.sp,
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = OverlaysWhiteOp15,
                        unfocusedContainerColor = OverlaysWhiteOp15,
                    ),
                    maxLines = 1,
                    value = deckCodeValue,
                    onValueChange = { deckCodeValue = it },
                )
            }

            Button(
                onClick = {
                    onDialogConfirmed(deckNameValue, deckCodeValue.takeIf { it.isNotBlank() })
                },
                enabled = deckNameValue.isNotBlank() &&
                        (importMode && deckCodeValue.isNotBlank() || !importMode),
                modifier = Modifier.padding(top = 5.dp),
            ) {
                Text(
                    text = stringResource(R.string.deck_create_primary_cta),
                    fontFamily = MatrixBook,
                    fontSize = 25.sp,
                )
            }
        }
    }
}

@Preview
@Composable
private fun CreateDeckDialogPreview() {
    CreateDeckDialog(
        importMode = true,
        onDialogDismissed = {},
        onDialogConfirmed = { _, _ -> }
    )
}