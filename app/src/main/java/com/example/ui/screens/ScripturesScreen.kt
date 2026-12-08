package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Rule
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.RamayanData
import com.example.data.content.RamayanPlanOption
import com.example.data.content.RamayanScheduleUnit
import com.example.data.content.SundarkandData
import com.example.data.model.VerseLine
import com.example.domain.audio.ChantPlaybackState
import com.example.ui.components.VirtualPujaToolbar
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.LocalBhaktiStyle
import com.example.ui.theme.ShubhGreen

@Composable
fun ScripturesScreen(
    initialTab: Int = 0, // 0 = Ramayan, 1 = Sundarkand
    isHindi: Boolean,
    fontScale: Float,
    tanpuraEnabled: Boolean,
    ramayanPlanDays: Int,
    completedRamayanUnits: Set<String>,
    playbackState: ChantPlaybackState,
    isAartiActive: Boolean,
    onSelectRamayanPlan: (Int) -> Unit,
    onToggleRamayanUnit: (String) -> Unit,
    onResetRamayanProgress: (Int) -> Unit,
    onPlayOrToggle: (String, List<VerseLine>, Int?) -> Unit,
    onStopAudio: () -> Unit,
    onPreviousVerse: () -> Unit,
    onNextVerse: () -> Unit,
    onCycleSpeed: () -> Unit,
    onToggleTanpura: () -> Unit,
    onToggleAarti: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    var topTab by rememberSaveable(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 1)) }
    var activeRamayanUnitKey by rememberSaveable { mutableStateOf<String?>(null) }

    val selectedPlan = remember(ramayanPlanDays) {
        RamayanPlanOption.entries.find { it.days == ramayanPlanDays } ?: RamayanPlanOption.NINE_DAYS
    }
    val planSchedule = remember(selectedPlan) { RamayanData.getSchedule(selectedPlan) }
    val activeUnit = remember(activeRamayanUnitKey, planSchedule) {
        planSchedule.find { it.unitKey == activeRamayanUnitKey }
    }

    if (activeUnit != null) {
        BackHandler { activeRamayanUnitKey = null }
        RamayanUnitReaderScreen(
            unit = activeUnit,
            isCompleted = completedRamayanUnits.contains(activeUnit.unitKey),
            isHindi = isHindi,
            fontScale = fontScale,
            tanpuraEnabled = tanpuraEnabled,
            playbackState = playbackState,
            isAartiActive = isAartiActive,
            onBack = { activeRamayanUnitKey = null },
            onToggleComplete = { onToggleRamayanUnit(activeUnit.unitKey) },
            onPlayOrToggle = onPlayOrToggle,
            onStopAudio = onStopAudio,
            onPreviousVerse = onPreviousVerse,
            onNextVerse = onNextVerse,
            onCycleSpeed = onCycleSpeed,
            onToggleTanpura = onToggleTanpura,
            onToggleAarti = onToggleAarti,
            onRingBell = onRingBell,
            onOfferFlowers = onOfferFlowers,
            onBlowShankh = onBlowShankh,
            modifier = modifier
        )
        return
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Primary Scripture Switcher: Ramayan (1/9/30 Days) | Sundarkand (Puja & Path)
        TabRow(
            selectedTabIndex = topTab,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Tab(
                selected = topTab == 0,
                onClick = { topTab = 0 },
                modifier = Modifier.testTag("scripture_tab_ramayan"),
                text = {
                    Text(
                        text = if (isHindi) "श्री रामायण (1/9/30 दिन)" else "Ramayan (1/9/30 Days)",
                        fontWeight = if (topTab == 0) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            )
            Tab(
                selected = topTab == 1,
                onClick = { topTab = 1 },
                modifier = Modifier.testTag("scripture_tab_sundarkand"),
                text = {
                    Text(
                        text = if (isHindi) "श्री सुन्दरकाण्ड एवं विधि" else "Sundarkand & Puja",
                        fontWeight = if (topTab == 1) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            )
        }

        if (topTab == 0) {
            RamayanPlanTab(
                selectedPlan = selectedPlan,
                schedule = planSchedule,
                completedUnits = completedRamayanUnits,
                isHindi = isHindi,
                onSelectPlan = onSelectRamayanPlan,
                onToggleUnit = onToggleRamayanUnit,
                onResetProgress = { onResetRamayanProgress(selectedPlan.days) },
                onOpenUnit = { activeRamayanUnitKey = it.unitKey }
            )
        } else {
            SundarkandTab(
                isHindi = isHindi,
                fontScale = fontScale,
                tanpuraEnabled = tanpuraEnabled,
                playbackState = playbackState,
                isAartiActive = isAartiActive,
                onPlayOrToggle = onPlayOrToggle,
                onStopAudio = onStopAudio,
                onPreviousVerse = onPreviousVerse,
                onNextVerse = onNextVerse,
                onCycleSpeed = onCycleSpeed,
                onToggleTanpura = onToggleTanpura,
                onToggleAarti = onToggleAarti,
                onRingBell = onRingBell,
                onOfferFlowers = onOfferFlowers,
                onBlowShankh = onBlowShankh
            )
        }
    }
}

@Composable
private fun RamayanPlanTab(
    selectedPlan: RamayanPlanOption,
    schedule: List<RamayanScheduleUnit>,
    completedUnits: Set<String>,
    isHindi: Boolean,
    onSelectPlan: (Int) -> Unit,
    onToggleUnit: (String) -> Unit,
    onResetProgress: () -> Unit,
    onOpenUnit: (RamayanScheduleUnit) -> Unit
) {
    val completedCount = schedule.count { completedUnits.contains(it.unitKey) }
    val progress = if (schedule.isNotEmpty()) completedCount.toFloat() / schedule.size.toFloat() else 0f

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header + 1 Day / 9 Days / 30 Days Selector
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isHindi) "श्रीरामचरितमानस पारायण योजना" else "Shri Ramcharitmanas Reading Plans",
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isHindi) "अपनी सुविधानुसार १ दिन (अखंड), ९ दिन (नवाह्न) या ३० दिन (मास पारायण) चुनें।"
                        else "Choose your sacred completion cadence: 1-Day Akhand, 9-Day Navahn, or 30-Day Mas Parayan.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RamayanPlanOption.entries.forEach { option ->
                            val selected = option == selectedPlan
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectPlan(option.days) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .testTag("ramayan_plan_${option.days}d"),
                                label = {
                                    Text(
                                        text = when (option) {
                                            RamayanPlanOption.ONE_DAY -> if (isHindi) "१ दिन" else "1 Day"
                                            RamayanPlanOption.NINE_DAYS -> if (isHindi) "९ दिन" else "9 Days"
                                            RamayanPlanOption.THIRTY_DAYS -> if (isHindi) "३० दिन" else "30 Days"
                                        },
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = if (isHindi) selectedPlan.titleHi else selectedPlan.titleEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isHindi) selectedPlan.paceNoteHi else selectedPlan.paceNoteEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isHindi) "पूर्ण प्रगति: $completedCount / ${schedule.size}"
                                    else "Progress: $completedCount / ${schedule.size} sessions",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = ShubhGreen
                                )
                                if (completedCount > 0) {
                                    TextButton(
                                        onClick = onResetProgress,
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                                        modifier = Modifier.height(28.dp).testTag("ramayan_reset_progress")
                                    ) {
                                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(if (isHindi) "रीसेट" else "Reset", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = ShubhGreen,
                                trackColor = ShubhGreen.copy(alpha = 0.16f)
                            )
                        }
                    }
                }
            }
        }

        // Schedule Units List
        items(schedule, key = { it.unitKey }) { unit ->
            val isDone = completedUnits.contains(unit.unitKey)
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isDone) ShubhGreen.copy(alpha = 0.09f)
                    else MaterialTheme.colorScheme.surfaceContainerLow
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isDone) ShubhGreen.copy(alpha = 0.35f)
                    else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenUnit(unit) }
                    .testTag("ramayan_unit_${unit.unitKey}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { onToggleUnit(unit.unitKey) },
                        modifier = Modifier
                            .size(44.dp)
                            .testTag("ramayan_check_${unit.unitKey}")
                    ) {
                        Icon(
                            imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                            contentDescription = if (isDone) "Completed" else "Mark completed",
                            tint = if (isDone) ShubhGreen else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isHindi) unit.labelHi else unit.labelEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = if (isHindi) unit.kandNameHi else unit.kandNameEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = if (isHindi) unit.vishramHi else unit.vishramEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${unit.dohaRange} • ~${unit.estimatedMinutes} ${if (isHindi) "मिनट" else "min"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = if (isHindi) "पढ़ें और सुनें" else "Read and listen",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun RamayanUnitReaderScreen(
    unit: RamayanScheduleUnit,
    isCompleted: Boolean,
    isHindi: Boolean,
    fontScale: Float,
    tanpuraEnabled: Boolean,
    playbackState: ChantPlaybackState,
    isAartiActive: Boolean,
    onBack: () -> Unit,
    onToggleComplete: () -> Unit,
    onPlayOrToggle: (String, List<VerseLine>, Int?) -> Unit,
    onStopAudio: () -> Unit,
    onPreviousVerse: () -> Unit,
    onNextVerse: () -> Unit,
    onCycleSpeed: () -> Unit,
    onToggleTanpura: () -> Unit,
    onToggleAarti: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sacredText = remember(unit) { unit.toSacredText() }
    Column(modifier = modifier.fillMaxSize()) {
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindi) unit.labelHi else unit.labelEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isHindi) "${unit.kandNameHi} • ${unit.dohaRange}" else "${unit.kandNameEn} • ${unit.dohaRange}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Button(
                    onClick = onToggleComplete,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier.height(40.dp).testTag("ramayan_reader_complete_button")
                ) {
                    Icon(
                        imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isCompleted) (if (isHindi) "पूर्ण" else "Done") else (if (isHindi) "पूर्ण करें" else "Complete"),
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }

        VirtualPujaToolbar(
            isHindi = isHindi,
            isAartiActive = isAartiActive,
            onToggleAarti = onToggleAarti,
            onRingBell = onRingBell,
            onOfferFlowers = onOfferFlowers,
            onBlowShankh = onBlowShankh,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )

        SyncedSacredTextReader(
            sacredText = sacredText,
            isHindi = isHindi,
            fontScale = fontScale,
            tanpuraEnabled = tanpuraEnabled,
            playbackState = playbackState,
            accentColor = MaterialTheme.colorScheme.primary,
            onPlayOrToggle = onPlayOrToggle,
            onStopAudio = onStopAudio,
            onPreviousVerse = onPreviousVerse,
            onNextVerse = onNextVerse,
            onCycleSpeed = onCycleSpeed,
            onToggleTanpura = onToggleTanpura
        )
    }
}

@Composable
private fun SundarkandTab(
    isHindi: Boolean,
    fontScale: Float,
    tanpuraEnabled: Boolean,
    playbackState: ChantPlaybackState,
    isAartiActive: Boolean,
    onPlayOrToggle: (String, List<VerseLine>, Int?) -> Unit,
    onStopAudio: () -> Unit,
    onPreviousVerse: () -> Unit,
    onNextVerse: () -> Unit,
    onCycleSpeed: () -> Unit,
    onToggleTanpura: () -> Unit,
    onToggleAarti: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onBlowShankh: () -> Unit
) {
    var subTab by rememberSaveable { mutableIntStateOf(0) }
    val samagriChecked = remember { mutableStateMapOf<Int, Boolean>() }
    val readingInk = LocalBhaktiStyle.current.resolvedReadingTextColor

    Column(modifier = Modifier.fillMaxSize()) {
        // Sundarkand Sub-Navigation Chips: Read Path | Puja Method | How to Read
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val labels = listOf(
                Triple(0, if (isHindi) "सुन्दरकाण्ड पाठ" else "Read Path", Icons.AutoMirrored.Filled.MenuBook),
                Triple(1, if (isHindi) "पूजा विधि" else "Puja Method", Icons.Filled.LocalFireDepartment),
                Triple(2, if (isHindi) "कैसे पढ़ें" else "How to Read", Icons.Filled.Rule)
            )
            labels.forEach { (idx, label, icon) ->
                val selected = subTab == idx
                FilterChip(
                    selected = selected,
                    onClick = { subTab = idx },
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp)
                        .testTag("sundarkand_subtab_$idx"),
                    leadingIcon = {
                        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    label = {
                        Text(
                            text = label,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFFD84315),
                        selectedLabelColor = Color.White,
                        selectedLeadingIconColor = Color.White
                    )
                )
            }
        }

        when (subTab) {
            0 -> {
                VirtualPujaToolbar(
                    isHindi = isHindi,
                    isAartiActive = isAartiActive,
                    onToggleAarti = onToggleAarti,
                    onRingBell = onRingBell,
                    onOfferFlowers = onOfferFlowers,
                    onBlowShankh = onBlowShankh,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)
                )
                SyncedSacredTextReader(
                    sacredText = SundarkandData.sundarkandText,
                    isHindi = isHindi,
                    fontScale = fontScale,
                    tanpuraEnabled = tanpuraEnabled,
                    playbackState = playbackState,
                    accentColor = Color(0xFFD84315),
                    onPlayOrToggle = onPlayOrToggle,
                    onStopAudio = onStopAudio,
                    onPreviousVerse = onPreviousVerse,
                    onNextVerse = onNextVerse,
                    onCycleSpeed = onCycleSpeed,
                    onToggleTanpura = onToggleTanpura
                )
            }
            1 -> {
                // Complete Puja Samagri Checklist + Step-by-Step Puja Vidhi
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Checklist, contentDescription = null, tint = Color(0xFFD84315))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isHindi) "सुन्दरकाण्ड पूजा सामग्री" else "Sundarkand Puja Samagri Checklist",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                val samagri = if (isHindi) SundarkandData.pujaSamagriHi else SundarkandData.pujaSamagriEn
                                samagri.forEachIndexed { idx, itemText ->
                                    val checked = samagriChecked[idx] ?: false
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { samagriChecked[idx] = !checked }
                                            .padding(vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Checkbox(
                                            checked = checked,
                                            onCheckedChange = { samagriChecked[idx] = it }
                                        )
                                        Text(
                                            text = itemText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = readingInk
                                        )
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            text = if (isHindi) "क्रमबद्ध पूजा विधि (Step-by-Step Vidhi)" else "Step-by-Step Puja Method",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    items(SundarkandData.pujaSteps, key = { it.stepNumber }) { step ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            border = BorderStroke(1.dp, Color(0xFFD84315).copy(alpha = 0.22f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFD84315)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = step.stepNumber.toString(),
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isHindi) step.titleHi else step.titleEn,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFD84315)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (isHindi) step.detailHi else step.detailEn,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = readingInk
                                    )
                                }
                            }
                        }
                    }

                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }
            else -> {
                // How to Read: Guidelines, Direction, Timing, Rules & Benefits
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = ShubhGreen.copy(alpha = 0.11f)),
                            border = BorderStroke(1.dp, ShubhGreen.copy(alpha = 0.3f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = ShubhGreen)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isHindi) "सुन्दरकाण्ड पाठ के दिव्य लाभ (फलश्रुति)" else "Spiritual Benefits of Sundarkand Path",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = ShubhGreen,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (isHindi) SundarkandData.sundarkandText.benefitsHi else SundarkandData.sundarkandText.benefitsEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = readingInk
                                )
                            }
                        }
                    }

                    items(SundarkandData.readingRules) { rule ->
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = if (isHindi) rule.titleHi else rule.titleEn,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (isHindi) rule.detailHi else rule.detailEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = readingInk
                                )
                            }
                        }
                    }

                    item {
                        Button(
                            onClick = { subTab = 0 },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("sundarkand_start_reading_button")
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (isHindi) "सुन्दरकाण्ड पाठ प्रारंभ करें" else "Start Reading Sundarkand Now")
                        }
                    }

                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }
        }
    }
}
