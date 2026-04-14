package com.example.ygodeckbuilder.ui.matches.matchhistory

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.matches.matchhistory.components.MatchBanner
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray300
import com.example.ygodeckbuilder.ui.theme.colors.NeutralsGray500
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun MatchHistoryScreen(viewModel: MatchHistoryViewModel) {
    val viewState = viewModel.vmState

    MatchHistoryContent(
        isLoading = viewState.isLoading,
        matchBannerDataList = viewState.matchBannerDataList,
        onDeckClicked = viewModel::onDeckClicked,
        onCreateMatchClicked = viewModel::onCreateMatchClicked,
    )

    BackHandler {
        viewModel.onBackButtonClicked()
    }
}

@Composable
private fun MatchHistoryContent(
    isLoading: Boolean,
    matchBannerDataList: List<MatchBannerData>,
    onDeckClicked: (Long) -> Unit,
    onCreateMatchClicked: () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.match_history_title),
                    fontFamily = MatrixBook,
                    fontWeight = FontWeight.Bold,
                    fontSize = 40.sp,
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (matchBannerDataList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = stringResource(
                            if (isLoading) R.string.loading
                            else R.string.match_history_no_matches
                        ),
                        fontFamily = MatrixBook,
                        fontWeight = FontWeight.Normal,
                        fontSize = 25.sp,
                        color = NeutralsGray300,
                        modifier = Modifier.align(Alignment.Center),
                    )
                }
            } else {
                LazyColumn(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(25.dp),
                    modifier = Modifier,
                ) {
                    items(matchBannerDataList) { matchBannerData ->
                        MatchBanner(
                            matchBannerData = matchBannerData,
                            onUserDeckClicked = {
                                onDeckClicked(matchBannerData.userDeckId)
                            },
                            onOpponentDeckClicked = {
                                onDeckClicked(matchBannerData.opponentDeckId)
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }

                    item {
                        Spacer(Modifier.height(50.dp))
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onCreateMatchClicked,
            containerColor = NeutralsGray500,
            modifier = Modifier
                .clip(shape = RoundedCornerShape(12.dp))
                .size(130.dp)
                .padding(30.dp)
                .align(Alignment.BottomEnd),
        ) {
            Icon(painter = painterResource(id = R.drawable.ic_add), contentDescription = null)
        }
    }
}
