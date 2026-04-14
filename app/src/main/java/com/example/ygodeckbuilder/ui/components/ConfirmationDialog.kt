package com.example.ygodeckbuilder.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray550
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun ConfirmationDialog(
    @DrawableRes iconRes: Int,
    title: String,
    subtitle: String?,
    primaryButtonCta: String,
    secondaryButtonCta: String?,
    onDialogDismissed: () -> Unit,
    onDialogConfirmed: () -> Unit,
    middleContent: @Composable () -> Unit = {},
) {
    Dialog(onDismissRequest = onDialogDismissed) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(NeutralsGray550)
                .padding(vertical = 20.dp, horizontal = 20.dp),
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(40.dp)
            )

            Text(
                text = title,
                fontFamily = MatrixBook,
                fontWeight = FontWeight.SemiBold,
                fontSize = 30.sp,
                textAlign = TextAlign.Center,
            )

            subtitle?.let {
                Text(
                    text = it,
                    fontFamily = MatrixBook,
                    fontSize = 22.sp,
                    textAlign = TextAlign.Center,
                )
            }

            middleContent()

            Button(
                onClick = { onDialogConfirmed() },
                modifier = Modifier.padding(top = 10.dp).width(150.dp)
            ) {
                Text(
                    text = primaryButtonCta,
                    fontFamily = MatrixBook,
                    fontSize = 25.sp,
                )
            }

            secondaryButtonCta?.let {
                OutlinedButton(
                    onClick = { onDialogDismissed() },
                    modifier = Modifier.width(150.dp)
                ) {
                    Text(
                        text = it,
                        fontFamily = MatrixBook,
                        fontSize = 25.sp,
                        color = Color.White,
                    )
                }
            }
        }
    }
}