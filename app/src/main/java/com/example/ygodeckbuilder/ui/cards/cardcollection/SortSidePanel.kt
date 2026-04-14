package com.example.ygodeckbuilder.ui.cards.cardcollection

import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook

@Composable
fun SortSidePanel(
    visible: Boolean,
    onClose: () -> Unit,
    onApplyClicked: (Set<SortCriterion>, Boolean) -> Unit
) {
    var ascending by rememberSaveable { mutableStateOf(true) }
    val all = remember { SortCriterion.entries.toList() }
    var selected by rememberSaveable { mutableStateOf(all.associateWith { false }) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.CenterEnd
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(150)),
            exit = fadeOut(tween(150)),
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.32f))
                    .clickable(onClick = onClose)
            )
        }

        AnimatedVisibility(
            visible = visible,
            enter = slideInHorizontally(tween(220)) { it } + fadeIn(tween(120)),
            exit = slideOutHorizontally(tween(220)) { it } + fadeOut(tween(120)),
        ) {
            Surface(
                tonalElevation = 3.dp,
                shadowElevation = 8.dp,
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.5f)
            ) {
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.card_collection_sort_panel_title),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = MatrixBook,
                        fontSize = 32.sp,
                    )
                    Spacer(Modifier.height(12.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .padding(vertical = 4.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.card_collection_sort_panel_ascending_label),
                            fontFamily = MatrixBook,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f),
                        )
                        Switch(checked = ascending, onCheckedChange = { ascending = it })
                    }

                    Divider(Modifier.padding(vertical = 4.dp))

                    Column(
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .padding(top = 8.dp)
                    ) {
                        all.forEach { criterion ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable {
                                        selected = selected.toMutableMap()
                                            .apply { this[criterion] = !(this[criterion] ?: false) }
                                    },
                            ) {
                                Checkbox(
                                    checked = selected[criterion] == true,
                                    onCheckedChange = {
                                        selected =
                                            selected.toMutableMap().apply { this[criterion] = it }
                                    }
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = stringResource(criterion.labelId),
                                    fontFamily = MatrixBook,
                                    fontSize = 23.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                        }
                    }

                    // Actions
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = {
                                onApplyClicked(selected.filterValues { it }.keys, ascending)
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = stringResource(R.string.card_collection_sort_panel_apply_cta),
                                fontFamily = MatrixBook,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            }
        }
    }
}

enum class SortCriterion(@StringRes val labelId: Int) {
    NAME(R.string.card_collection_sort_panel_name_label),
    TYPE(R.string.card_collection_sort_panel_type_label),
    ATTACK(R.string.card_collection_sort_panel_attack_label),
    DEFENSE(R.string.card_collection_sort_panel_defense_label),
    STAR_LEVEL(R.string.card_collection_sort_panel_star_level_label),
    LINK_LEVEL(R.string.card_collection_sort_panel_link_level_label),
    SCALE(R.string.card_collection_sort_panel_scale_label),
    ATTRIBUTE(R.string.card_collection_sort_panel_attribute_label)
}
