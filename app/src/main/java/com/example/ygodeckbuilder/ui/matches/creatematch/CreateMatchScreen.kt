package com.example.ygodeckbuilder.ui.matches.creatematch

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.deckinfo.entities.DeckData
import com.example.ygodeckbuilder.ui.extensions.noRippleClickable
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun CreateMatchScreen(viewModel: CreateMatchViewModel) {
    CreateMatchScreenContent(
        decks = viewModel.vmState.decks,
        userDeck = viewModel.vmState.userDeck,
        opponentDeck = viewModel.vmState.opponentDeck,
        userScore = viewModel.vmState.userScore,
        opponentScore = viewModel.vmState.opponentScore,
        onUserDeckSelected = viewModel::onUserDeckSelected,
        onOpponentDeckSelected = viewModel::onOpponentDeckSelected,
        onUserScoreChanged = viewModel::onUserScoreChanged,
        onOpponentScoreChanged = viewModel::onOpponentScoreChanged,
        onCreateMatchClicked = viewModel::onCreateMatchClicked,
        onBackButtonClicked = viewModel::onBackButtonClicked,
    )

    BackHandler {
        viewModel.onBackButtonClicked()
    }
}

@Composable
private fun CreateMatchScreenContent(
    decks: List<DeckData>,
    userDeck: DeckData?,
    opponentDeck: DeckData?,
    userScore: Int,
    opponentScore: Int,
    onUserDeckSelected: (DeckData) -> Unit,
    onOpponentDeckSelected: (DeckData) -> Unit,
    onUserScoreChanged: (Int) -> Unit,
    onOpponentScoreChanged: (Int) -> Unit,
    onCreateMatchClicked: () -> Unit,
    onBackButtonClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp),
        modifier = modifier
            .verticalScroll(rememberScrollState())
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
                modifier = Modifier.noRippleClickable { onBackButtonClicked() },
            )
            Text(
                text = stringResource(R.string.create_match_title),
                fontFamily = MatrixBook,
                fontSize = 28.sp,
                color = Color.White,
            )
            Icon(
                painter = painterResource(id = R.drawable.ic_info),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .noRippleClickable { }
                    .alpha(0f),
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(5.dp),
        ) {
            Text(
                text = stringResource(R.string.create_match_user_deck_label),
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = MatrixBook,
                textAlign = TextAlign.End,
                modifier = Modifier.width(120.dp),
            )
            DeckSelection(
                decks = decks,
                onDeckSelected = onUserDeckSelected,
                modifier = Modifier.width(200.dp),
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(5.dp),
        ) {
            Text(
                text = stringResource(R.string.create_match_opponent_deck_label),
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = MatrixBook,
                textAlign = TextAlign.End,
                modifier = Modifier.width(120.dp),
            )
            DeckSelection(
                decks = decks,
                onDeckSelected = onOpponentDeckSelected,
                modifier = Modifier.width(200.dp),
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(5.dp),
        ) {
            Text(
                text = stringResource(R.string.create_match_score_label),
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = MatrixBook,
                textAlign = TextAlign.End,
                modifier = Modifier.width(120.dp),
            )
            ScoreSelection(
                userScore = userScore,
                opponentScore = opponentScore,
                onUserScoreChanged = onUserScoreChanged,
                onOpponentScoreChanged = onOpponentScoreChanged,
                modifier = Modifier.width(200.dp),
            )
        }

        Button(
            onClick = onCreateMatchClicked,
            enabled = userDeck != null && opponentDeck != null
                    && (userScore > 0 || opponentScore > 0),
            modifier = Modifier.padding(top = 15.dp),
        ) {
            Text(
                text = stringResource(R.string.app_settings_confirm_cta),
                fontFamily = MatrixBook,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(10.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DeckSelection(
    decks: List<DeckData>,
    onDeckSelected: (DeckData) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(decks.firstOrNull()) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = selected?.name ?: "-",
            onValueChange = {},
            readOnly = true,
            trailingIcon = @Composable {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_down),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .rotate(degrees = if (expanded) 180f else 0f)
                        .size(25.dp),
                )
            },
            modifier = Modifier.menuAnchor()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            decks.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.name) },
                    onClick = {
                        onDeckSelected(option)
                        selected = option
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun ScoreSelection(
    userScore: Int,
    opponentScore: Int,
    onUserScoreChanged: (Int) -> Unit,
    onOpponentScoreChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ScoreDigit(
            score = userScore,
            onScoreChanged = onUserScoreChanged,
        )

        Text(
            text = ":",
            modifier = Modifier.padding(horizontal = 16.dp),
        )

        ScoreDigit(
            score = opponentScore,
            onScoreChanged = onOpponentScoreChanged,
        )
    }
}

@Composable
private fun ScoreDigit(
    score: Int,
    onScoreChanged: (Int) -> Unit,
) {
    val focusManager = LocalFocusManager.current
    var isFocused by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        BasicTextField(
            value = if (score == 0) "" else score.toString(),
            onValueChange = { input ->
                val digit = input.filter { it.isDigit() }.takeLast(1)
                val newScore = digit.toIntOrNull() ?: 0
                onScoreChanged(newScore)
            },
            modifier = Modifier
                .size(80.dp)
                .onFocusChanged { isFocused = it.isFocused },
            textStyle = TextStyle(
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color.White,
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = { focusManager.clearFocus() },
            ),
            singleLine = true,
            cursorBrush = SolidColor(Color.White),
            decorationBox = { innerTextField ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize(),
                ) {
                    if (score == 0) {
                        Text(
                            text = "0",
                            fontSize = 40.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                            textAlign = TextAlign.Center,
                        )
                    }
                    innerTextField()
                }
            },
        )
    }
}
