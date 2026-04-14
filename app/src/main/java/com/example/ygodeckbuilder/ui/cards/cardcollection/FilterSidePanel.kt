package com.example.ygodeckbuilder.ui.cards.cardcollection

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
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ygodeckbuilder.R
import com.example.ygodeckbuilder.cardinfo.entities.CardData
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardAttribute
import com.example.ygodeckbuilder.cardinfo.entities.enums.CardFrameType
import com.example.ygodeckbuilder.cardinfo.entities.enums.MonsterCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.SpellCardRace
import com.example.ygodeckbuilder.cardinfo.entities.enums.TrapCardRace
import com.example.ygodeckbuilder.ui.theme.typography.MatrixBook
import kotlin.math.max
import kotlin.math.min

@Composable
fun FilterSidePanel(
    visible: Boolean,
    onApplyClicked: (CardFilters) -> Unit,
    onClose: () -> Unit,
) {
    var appliedFilters by remember { mutableStateOf(CardFilters()) }

    var expandState by remember { mutableStateOf(FilterExpandState()) }

    val attackBounds = 0..5000
    val defenseBounds = 0..5000
    val starLevelBounds = 1..12
    val linkLevelBounds = 1..6
    val scaleBounds = 0..13

    FilterSidePanelContent(
        visible = visible,
        onClose = onClose,

        attackBounds = attackBounds,
        defenseBounds = defenseBounds,
        starLevelBounds = starLevelBounds,
        linkLevelBounds = linkLevelBounds,
        scaleBounds = scaleBounds,

        initial = appliedFilters,

        expandState = expandState,
        onExpandStateChange = { expandState = it },

        onApply = { filters ->
            appliedFilters = filters
            onApplyClicked(filters)
        }
    )
}

@Composable
fun FilterSidePanelContent(
    visible: Boolean,
    onClose: () -> Unit,
    attackBounds: IntRange = 0..6000,
    defenseBounds: IntRange = 0..6000,
    starLevelBounds: IntRange = 0..12,
    linkLevelBounds: IntRange = 1..6,
    scaleBounds: IntRange = 0..13,
    availableFrames: List<CardFrameType> = CardFrameType.entries.toList(),
    availableAttributes: List<CardAttribute> = CardAttribute.entries.toList(),
    availableMonsterRaces: List<MonsterCardRace> = MonsterCardRace.entries.toList(),
    availableSpellRaces: List<SpellCardRace> = SpellCardRace.entries.toList(),
    availableTrapRaces: List<TrapCardRace> = TrapCardRace.entries.toList(),
    initial: CardFilters = CardFilters(),
    expandState: FilterExpandState,
    onExpandStateChange: (FilterExpandState) -> Unit,
    onApply: (CardFilters) -> Unit
) {
    var selectedFrames by rememberSaveable { mutableStateOf(availableFrames.associateWith { false }) }
    var selectedAttrs by rememberSaveable { mutableStateOf(availableAttributes.associateWith { false }) }
    var selectedMonster by rememberSaveable { mutableStateOf(availableMonsterRaces.associateWith { false }) }
    var selectedSpell by rememberSaveable { mutableStateOf(availableSpellRaces.associateWith { false }) }
    var selectedTrap by rememberSaveable { mutableStateOf(availableTrapRaces.associateWith { false }) }

    var attackMin by rememberSaveable { mutableFloatStateOf(attackBounds.first.toFloat()) }
    var attackMax by rememberSaveable { mutableFloatStateOf(attackBounds.last.toFloat()) }

    var defenseMin by rememberSaveable { mutableFloatStateOf(defenseBounds.first.toFloat()) }
    var defenseMax by rememberSaveable { mutableFloatStateOf(defenseBounds.last.toFloat()) }

    var starMin by rememberSaveable { mutableFloatStateOf(starLevelBounds.first.toFloat()) }
    var starMax by rememberSaveable { mutableFloatStateOf(starLevelBounds.last.toFloat()) }

    var linkMin by rememberSaveable { mutableFloatStateOf(linkLevelBounds.first.toFloat()) }
    var linkMax by rememberSaveable { mutableFloatStateOf(linkLevelBounds.last.toFloat()) }

    var scaleMin by rememberSaveable { mutableFloatStateOf(scaleBounds.first.toFloat()) }
    var scaleMax by rememberSaveable { mutableFloatStateOf(scaleBounds.last.toFloat()) }

    fun toggleTypes() =
        onExpandStateChange(expandState.copy(typesExpanded = !expandState.typesExpanded))

    fun toggleAttrs() =
        onExpandStateChange(expandState.copy(attrsExpanded = !expandState.attrsExpanded))

    fun toggleRaces() =
        onExpandStateChange(expandState.copy(racesExpanded = !expandState.racesExpanded))

    fun toggleNums() =
        onExpandStateChange(expandState.copy(numsExpanded = !expandState.numsExpanded))

    fun toggleMonster() =
        onExpandStateChange(expandState.copy(monsterExpanded = !expandState.monsterExpanded))

    fun toggleSpell() =
        onExpandStateChange(expandState.copy(spellExpanded = !expandState.spellExpanded))

    fun toggleTrap() =
        onExpandStateChange(expandState.copy(trapExpanded = !expandState.trapExpanded))

    LaunchedEffect(
        visible,
        initial,
        attackBounds,
        defenseBounds,
        starLevelBounds,
        linkLevelBounds,
        scaleBounds
    ) {
        if (visible) {
            selectedFrames = availableFrames.associateWith { it in initial.frames }
            selectedAttrs = availableAttributes.associateWith { it in initial.attributes }
            selectedMonster = availableMonsterRaces.associateWith { it in initial.monsterRaces }
            selectedSpell = availableSpellRaces.associateWith { it in initial.spellRaces }
            selectedTrap = availableTrapRaces.associateWith { it in initial.trapRaces }

            fun ClosedFloatingPointRange<Float>.applyOrDefault(
                r: IntRange?,
                bounds: IntRange
            ): ClosedFloatingPointRange<Float> {
                return if (r == null) bounds.first.toFloat()..bounds.last.toFloat()
                else r.first.toFloat()..r.last.toFloat()
            }

            (attackMin to attackMax).let {
                val seeded = (0f..0f).applyOrDefault(initial.attackRange, attackBounds)
                attackMin = seeded.start; attackMax = seeded.endInclusive
            }
            (defenseMin to defenseMax).let {
                val seeded = (0f..0f).applyOrDefault(initial.defenseRange, defenseBounds)
                defenseMin = seeded.start; defenseMax = seeded.endInclusive
            }
            (starMin to starMax).let {
                val seeded = (0f..0f).applyOrDefault(initial.starLevelRange, starLevelBounds)
                starMin = seeded.start; starMax = seeded.endInclusive
            }
            (linkMin to linkMax).let {
                val seeded = (0f..0f).applyOrDefault(initial.linkLevelRange, linkLevelBounds)
                linkMin = seeded.start; linkMax = seeded.endInclusive
            }
            (scaleMin to scaleMax).let {
                val seeded = (0f..0f).applyOrDefault(initial.scaleRange, scaleBounds)
                scaleMin = seeded.start; scaleMax = seeded.endInclusive
            }
        }
    }

    fun resetAll() {
        selectedFrames = availableFrames.associateWith { false }
        selectedAttrs = availableAttributes.associateWith { false }
        selectedMonster = availableMonsterRaces.associateWith { false }
        selectedSpell = availableSpellRaces.associateWith { false }
        selectedTrap = availableTrapRaces.associateWith { false }

        attackMin = attackBounds.first.toFloat()
        attackMax = attackBounds.last.toFloat()
        defenseMin = defenseBounds.first.toFloat()
        defenseMax = defenseBounds.last.toFloat()
        starMin = starLevelBounds.first.toFloat()
        starMax = starLevelBounds.last.toFloat()
        linkMin = linkLevelBounds.first.toFloat()
        linkMax = linkLevelBounds.last.toFloat()
        scaleMin = scaleBounds.first.toFloat()
        scaleMax = scaleBounds.last.toFloat()
    }


    fun isFullRange(values: ClosedFloatingPointRange<Float>, bounds: IntRange): Boolean {
        return values.start.toInt() <= bounds.start && values.endInclusive.toInt() >= bounds.endInclusive
    }

    Box(
        contentAlignment = Alignment.CenterEnd,
        modifier = Modifier.fillMaxSize(),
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
                    .clickable(onClick = onClose),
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
                    // Header
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = stringResource(R.string.card_collection_filter_panel_title),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = MatrixBook,
                            fontSize = 32.sp,
                        )
                    }

                    Divider(Modifier.padding(vertical = 8.dp))

                    // Scrollable content
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                    ) {
                        // Types
                        if (availableFrames.isNotEmpty()) {
                            ExpandableSection(
                                title = stringResource(R.string.card_collection_filter_panel_types_label),
                                expanded = expandState.typesExpanded,
                                onToggle = ::toggleTypes
                            ) {
                                CheckboxGrid(
                                    items = availableFrames,
                                    isChecked = { selectedFrames[it] == true },
                                    onToggle = { t ->
                                        selectedFrames = selectedFrames.toMutableMap()
                                            .apply { this[t] = !(this[t] ?: false) }
                                    },
                                    label = { it.value.replace("_", " ") },
                                )
                            }
                        }

                        // Attributes
                        if (availableAttributes.isNotEmpty()) {
                            ExpandableSection(
                                title = stringResource(R.string.card_collection_filter_panel_attributes_label),
                                expanded = expandState.attrsExpanded,
                                onToggle = ::toggleAttrs
                            ) {
                                CheckboxGrid(
                                    items = availableAttributes,
                                    isChecked = { selectedAttrs[it] == true },
                                    onToggle = { a ->
                                        selectedAttrs = selectedAttrs.toMutableMap()
                                            .apply { this[a] = !(this[a] ?: false) }
                                    },
                                    label = { it.value.uppercase() },
                                )
                            }
                        }

                        // Races (render only if at least one group exists)
                        val hasRaces = availableMonsterRaces.isNotEmpty() ||
                                availableSpellRaces.isNotEmpty() ||
                                availableTrapRaces.isNotEmpty()

                        if (hasRaces) {
                            ExpandableSection(
                                title = stringResource(R.string.card_collection_filter_panel_races_label),
                                expanded = expandState.racesExpanded,
                                onToggle = ::toggleRaces
                            ) {
                                if (availableMonsterRaces.isNotEmpty()) {
                                    ExpandableSubSection(
                                        title = stringResource(R.string.card_collection_filter_panel_monster_label),
                                        expanded = expandState.monsterExpanded,
                                        onToggle = ::toggleMonster
                                    ) {
                                        CheckboxGrid(
                                            items = availableMonsterRaces,
                                            isChecked = { selectedMonster[it] == true },
                                            onToggle = { r ->
                                                selectedMonster = selectedMonster.toMutableMap()
                                                    .apply { this[r] = !(this[r] ?: false) }
                                            },
                                            label = { it.value },
                                        )
                                    }
                                }
                                if (availableSpellRaces.isNotEmpty()) {
                                    ExpandableSubSection(
                                        title = stringResource(R.string.card_collection_filter_panel_spell_label),
                                        expanded = expandState.spellExpanded,
                                        onToggle = ::toggleSpell
                                    ) {
                                        CheckboxGrid(
                                            items = availableSpellRaces,
                                            isChecked = { selectedSpell[it] == true },
                                            onToggle = { r ->
                                                selectedSpell = selectedSpell.toMutableMap()
                                                    .apply { this[r] = !(this[r] ?: false) }
                                            },
                                            label = { it.value },
                                        )
                                    }
                                }
                                if (availableTrapRaces.isNotEmpty()) {
                                    ExpandableSubSection(
                                        title = stringResource(R.string.card_collection_filter_panel_trap_label),
                                        expanded = expandState.trapExpanded,
                                        onToggle = ::toggleTrap
                                    ) {
                                        CheckboxGrid(
                                            items = availableTrapRaces,
                                            isChecked = { selectedTrap[it] == true },
                                            onToggle = { r ->
                                                selectedTrap = selectedTrap.toMutableMap()
                                                    .apply { this[r] = !(this[r] ?: false) }
                                            },
                                            label = { it.value },
                                        )
                                    }
                                }
                            }
                        }

                        // Numeric ranges
                        ExpandableSection(
                            title = stringResource(R.string.card_collection_filter_panel_stats_levels_label),
                            expanded = expandState.numsExpanded,
                            onToggle = ::toggleNums
                        ) {
                            RangeRow(
                                title = stringResource(R.string.card_collection_filter_panel_attack_label),
                                values = attackMin..attackMax,
                                bounds = attackBounds,
                                onChange = { r -> attackMin = r.start; attackMax = r.endInclusive }
                            )
                            RangeRow(
                                title = stringResource(R.string.card_collection_filter_panel_defense_label),
                                values = defenseMin..defenseMax,
                                bounds = defenseBounds,
                                onChange = { r ->
                                    defenseMin = r.start; defenseMax = r.endInclusive
                                }
                            )
                            RangeRow(
                                title = stringResource(R.string.card_collection_filter_panel_star_level_label),
                                values = starMin..starMax,
                                bounds = starLevelBounds,
                                onChange = { r -> starMin = r.start; starMax = r.endInclusive },
                                step = 1f
                            )
                            RangeRow(
                                title = stringResource(R.string.card_collection_filter_panel_link_level_label),
                                values = linkMin..linkMax,
                                bounds = linkLevelBounds,
                                onChange = { r -> linkMin = r.start; linkMax = r.endInclusive },
                                step = 1f
                            )
                            RangeRow(
                                title = stringResource(R.string.card_collection_filter_panel_scale_label),
                                values = scaleMin..scaleMax,
                                bounds = scaleBounds,
                                onChange = { r -> scaleMin = r.start; scaleMax = r.endInclusive },
                                step = 1f
                            )

                        }
                    }

                    // Actions
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedButton(
                            onClick = {
                                resetAll()
                                val filters = CardFilters(
                                    frames = selectedFrames.filterValues { it }.keys,
                                    attributes = selectedAttrs.filterValues { it }.keys,
                                    monsterRaces = selectedMonster.filterValues { it }.keys,
                                    spellRaces = selectedSpell.filterValues { it }.keys,
                                    trapRaces = selectedTrap.filterValues { it }.keys,
                                    attackRange = if (isFullRange(
                                            attackMin..attackMax,
                                            attackBounds
                                        )
                                    ) null else (attackMin..attackMax).toIntRange(),
                                    defenseRange = if (isFullRange(
                                            defenseMin..defenseMax,
                                            defenseBounds
                                        )
                                    ) null else (defenseMin..defenseMax).toIntRange(),
                                    starLevelRange = if (isFullRange(
                                            starMin..starMax,
                                            starLevelBounds
                                        )
                                    ) null else (starMin..starMax).toIntRange(),
                                    linkLevelRange = if (isFullRange(
                                            linkMin..linkMax,
                                            linkLevelBounds
                                        )
                                    ) null else (linkMin..linkMax).toIntRange(),
                                    scaleRange = if (isFullRange(
                                            scaleMin..scaleMax,
                                            scaleBounds
                                        )
                                    ) null else (scaleMin..scaleMax).toIntRange(),
                                )
                                onApply(filters)
                            },
                            modifier = Modifier
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_redo),
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(20.dp),
                            )
                        }

                        Button(
                            onClick = {
                                val filters = CardFilters(
                                    frames = selectedFrames.filterValues { it }.keys,
                                    attributes = selectedAttrs.filterValues { it }.keys,
                                    monsterRaces = selectedMonster.filterValues { it }.keys,
                                    spellRaces = selectedSpell.filterValues { it }.keys,
                                    trapRaces = selectedTrap.filterValues { it }.keys,
                                    attackRange = if (isFullRange(
                                            attackMin..attackMax,
                                            attackBounds
                                        )
                                    ) null else (attackMin..attackMax).toIntRange(),
                                    defenseRange = if (isFullRange(
                                            defenseMin..defenseMax,
                                            defenseBounds
                                        )
                                    ) null else (defenseMin..defenseMax).toIntRange(),
                                    starLevelRange = if (isFullRange(
                                            starMin..starMax,
                                            starLevelBounds
                                        )
                                    ) null else (starMin..starMax).toIntRange(),
                                    linkLevelRange = if (isFullRange(
                                            linkMin..linkMax,
                                            linkLevelBounds
                                        )
                                    ) null else (linkMin..linkMax).toIntRange(),
                                    scaleRange = if (isFullRange(
                                            scaleMin..scaleMax,
                                            scaleBounds
                                        )
                                    ) null else (scaleMin..scaleMax).toIntRange(),
                                )
                                onApply(filters)
                                onClose()
                            },
                            modifier = Modifier.defaultMinSize(120.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.card_collection_filter_panel_apply_cta),
                                maxLines = 1,
                                softWrap = false,
                                fontFamily = MatrixBook,
                                fontSize = 20.sp,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExpandableSection(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .clickable { onToggle() }
                .padding(vertical = 8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                fontFamily = MatrixBook,
                fontSize = 24.sp,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onToggle) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_down),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .rotate(degrees = if (expanded) 0f else 180f)
                        .size(25.dp),
                )
            }
        }
        AnimatedVisibility(visible = expanded) {
            Column(Modifier.fillMaxWidth()) {
                content()
                Spacer(Modifier.height(8.dp))
                Divider()
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun ExpandableSubSection(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(start = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .clickable { onToggle() }
                .padding(vertical = 6.dp)
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Medium,
                fontFamily = MatrixBook,
                fontSize = 22.sp,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onToggle) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_down),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .rotate(degrees = if (expanded) 0f else 180f)
                        .size(25.dp),
                )
            }
        }
        AnimatedVisibility(visible = expanded) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp)
            ) {
                content()
            }
        }
    }
}

@Composable
private fun <T> CheckboxGrid(
    items: List<T>,
    isChecked: (T) -> Boolean,
    onToggle: (T) -> Unit,
    label: (T) -> String,
) {
    val rows = items.chunked(1)
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        rows.forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                row.forEach { item ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onToggle(item) }
                            .padding(4.dp)
                    ) {
                        Checkbox(checked = isChecked(item), onCheckedChange = { onToggle(item) })
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = label(item),
                            fontFamily = MatrixBook,
                            fontSize = 20.sp,
                        )
                    }
                }
                repeat(1 - row.size) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun RangeRow(
    title: String,
    values: ClosedFloatingPointRange<Float>,
    bounds: IntRange,
    onChange: (ClosedFloatingPointRange<Float>) -> Unit,
    step: Float = 1f.takeIf { bounds.last - bounds.first <= 2000 } ?: 10f
) {
    val (bMin, bMax) = normalizedBounds(bounds)       // guarantees bMin <= bMax

    // Clamp & sort current values before giving them to the slider
    val s = values.start.coerceIn(bMin, bMax)
    val e = values.endInclusive.coerceIn(bMin, bMax)
    val vStart = min(s, e)
    val vEnd = max(s, e)
    val safeValues = vStart..vEnd
    val safeRange = bMin..bMax

    Column(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                fontFamily = MatrixBook,
                fontSize = 20.sp,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${safeValues.start.toInt()} – ${safeValues.endInclusive.toInt()}",
                fontFamily = MatrixBook,
                fontSize = 20.sp,
            )
        }
        RangeSlider(
            value = safeValues,
            onValueChange = { lowHigh ->
                // clamp + snap + sort on user changes
                val lo = lowHigh.start.coerceIn(bMin, bMax).roundToStep(step)
                val hi = lowHigh.endInclusive.coerceIn(bMin, bMax).roundToStep(step)
                val sortedLo = min(lo, hi)
                val sortedHi = max(lo, hi)
                onChange(sortedLo..sortedHi)
            },
            valueRange = safeRange
        )
    }
}


data class CardFilters(
    val frames: Set<CardFrameType> = emptySet(),
    val attributes: Set<CardAttribute> = emptySet(),
    val monsterRaces: Set<MonsterCardRace> = emptySet(),
    val spellRaces: Set<SpellCardRace> = emptySet(),
    val trapRaces: Set<TrapCardRace> = emptySet(),
    val attackRange: IntRange? = null,
    val defenseRange: IntRange? = null,
    val starLevelRange: IntRange? = null,
    val linkLevelRange: IntRange? = null,
    val scaleRange: IntRange? = null,
    val nameQuery: String = "",
)

private fun Float.roundToStep(step: Float): Float {
    if (step <= 0f) return this
    val k = (this / step).toInt()
    val lower = k * step
    val upper = (k + 1) * step
    return if (this - lower < upper - this) lower else upper
}


private fun ClosedFloatingPointRange<Float>.toIntRange(): IntRange {
    return start.toInt()..endInclusive.toInt()
}

private fun normalizedBounds(bounds: IntRange): Pair<Float, Float> {
    val lo = min(bounds.first, bounds.last).toFloat()
    val hi = max(bounds.first, bounds.last).toFloat()
    return lo to hi
}

data class FilterExpandState(
    val typesExpanded: Boolean = false,
    val attrsExpanded: Boolean = false,
    val racesExpanded: Boolean = false,
    val numsExpanded: Boolean = false,
    val monsterExpanded: Boolean = false,
    val spellExpanded: Boolean = false,
    val trapExpanded: Boolean = false,
)
