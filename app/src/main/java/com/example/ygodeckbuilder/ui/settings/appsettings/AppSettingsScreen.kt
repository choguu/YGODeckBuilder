package com.example.ygodeckbuilder.ui.settings.appsettings

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.decks.deckpreview.LoadingOverlay
import com.example.ygodeckbuilder.ui.duel.assistant.components.EdgyText
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray425
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray550
import com.example.ygodeckbuilder.ui.theme.colors.OverlaysWhiteOp15
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun AppSettingsScreen(viewModel: AppSettingsViewModel) {
    val viewState = viewModel.vmState

    if (viewState.isLoading) {
        LoadingOverlay(
            text = stringResource(R.string.loading),
            generationProgress = 0.5f,
        )
    } else {
        AppSettingsScreenContent(
            username = viewState.username,
            actualLanguage = viewState.language,
            languageSelected = viewState.languageSelected,
            onBackClicked = viewModel::onBackClicked,
            onLanguageOptionClicked = viewModel::onLanguageOptionClicked,
            onConfirmButtonClicked = viewModel::onConfirmButtonClicked,
        )
    }

    BackHandler {
        viewModel.onBackClicked()
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AppSettingsScreenContent(
    username: String,
    actualLanguage: SettingsLanguageOption,
    languageSelected: SettingsLanguageOption,
    onBackClicked: () -> Unit,
    onLanguageOptionClicked: (SettingsLanguageOption) -> Unit,
    onConfirmButtonClicked: (String) -> Unit,
) {
    var changedUsername by rememberSaveable { mutableStateOf(username) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .padding(bottom = 30.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth(),
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_left),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.noRippleClickable { onBackClicked() },
            )
            Text(
                text = stringResource(R.string.app_settings_title),
                fontFamily = MatrixBook,
                fontSize = 28.sp,
                color = Color.White,
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_left),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.alpha(0f),
            )
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = stringResource(R.string.app_settings_username_label),
                color = Color.White,
                fontFamily = MatrixBook,
                fontWeight = FontWeight.SemiBold,
                fontSize = 30.sp,
                textAlign = TextAlign.Center,
            )

            Box(modifier = Modifier.height(15.dp))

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
                value = changedUsername,
                onValueChange = { changedUsername = it },
            )

            Box(modifier = Modifier.height(15.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = stringResource(R.string.app_settings_language_label),
                    fontFamily = MatrixBook,
                    fontSize = 32.sp,
                    textAlign = TextAlign.Center,
                )

                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .clickable(onClick = { onLanguageOptionClicked(SettingsLanguageOption.ENGLISH) })
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (languageSelected == SettingsLanguageOption.ENGLISH) NeutralsGray425 else NeutralsGray550)
                            .padding(22.dp)
                    ) {
                        EdgyText(
                            text = "ENG",
                            color = Color.White,
                            strokeWidth = 6f,
                            fontSize = 38.sp,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .alpha(if (languageSelected == SettingsLanguageOption.ENGLISH) 1f else 0.6f),
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clickable(onClick = { onLanguageOptionClicked(SettingsLanguageOption.SERBIAN) })
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (languageSelected == SettingsLanguageOption.SERBIAN) NeutralsGray425 else NeutralsGray550)
                            .padding(22.dp)
                    ) {
                        EdgyText(
                            text = "SRB",
                            color = Color.White,
                            strokeWidth = 6f,
                            fontSize = 38.sp,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .alpha(if (languageSelected == SettingsLanguageOption.SERBIAN) 1f else 0.6f),
                        )
                    }
                }
            }

            Box(modifier = Modifier.height(15.dp))

            Button(
                onClick = { onConfirmButtonClicked(changedUsername) },
                enabled = (changedUsername != username && changedUsername.isNotBlank())
                        || languageSelected != actualLanguage,
                modifier = Modifier.padding(top = 5.dp),
            ) {
                Text(
                    text = stringResource(R.string.app_settings_confirm_cta),
                    fontFamily = MatrixBook,
                    fontSize = 25.sp,
                )
            }

            Box(modifier = Modifier.height(30.dp))
        }
    }
}