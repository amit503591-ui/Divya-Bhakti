package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.CustomDevotionalEntity
import com.example.data.local.JapaProgressEntity
import com.example.data.model.DailyMantra
import com.example.data.model.Deity
import com.example.data.model.SacredText
import com.example.data.model.VerseLine
import com.example.domain.audio.ChantPlaybackState
import com.example.ui.components.VirtualPujaToolbar
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.LocalBhaktiStyle
import com.example.ui.theme.ShubhGreen

@Composable
fun DeityDetailScreen(
    deity: Deity,
    isHindi: Boolean,
    fontScale: Float,
    tanpuraEnabled: Boolean,
    playbackState: ChantPlaybackState,
    japaMap: Map<String, JapaProgressEntity>,
    customForDeity: List<CustomDevotionalEntity>,
    isAartiActive: Boolean,
    onBack: () -> Unit,
    onPlayOrToggle: (String, List<VerseLine>, Int?) -> Unit,
    onStopAudio: () -> Unit,
    onPreviousVerse: () -> Unit,
    onNextVerse: () -> Unit,
    onCycleSpeed: () -> Unit,
    onToggleTanpura: () -> Unit,
    onIncrementJapa: (String) -> Unit,
    onResetJapa: (String) -> Unit,
    onToggleAarti: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var selectedTab by rememberSaveable(deity.id) { mutableIntStateOf(0) }
    val accentPrimary = Color(deity.primaryColorHex)
    val accentSecondary = Color(deity.secondaryColorHex)
    val bhaktiStyle = LocalBhaktiStyle.current

    val tabs = buildList {
        add(if (isHindi) "चालीसा" else "Chalisa")
        add(if (isHindi) "आरती" else "Aarti")
        add(if (isHindi) "मंत्र व प्रभाव" else "Mantras")
        if (customForDeity.isNotEmpty()) {
            add(if (isHindi) "कस्टम (${customForDeity.size})" else "Custom (${customForDeity.size})")
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Deity Banner Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (bhaktiStyle.isMultiColor) {
                        Brush.horizontalGradient(listOf(accentPrimary, accentSecondary))
                    } else {
                        Brush.horizontalGradient(
                            listOf(
                                MaterialTheme.colorScheme.surfaceContainerHigh,
                                MaterialTheme.colorScheme.surfaceContainerLow
                            )
                        )
                    }
                )
                .padding(horizontal = 8.dp, vertical = 10.dp)
        ) {
            val contentColor = if (bhaktiStyle.isMultiColor) Color.White else MaterialTheme.colorScheme.onSurface
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("deity_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = contentColor
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindi) deity.nameHi else deity.nameEn,
                        style = MaterialTheme.typography.titleLarge,
                        fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.titleLarge.fontFamily,
                        fontWeight = FontWeight.Bold,
                        color = contentColor
                    )
                    Text(
                        text = if (isHindi) "${deity.regionHi} • ${deity.sacredDayHi}" else "${deity.regionEn} • ${deity.sacredDayEn}",
                        style = MaterialTheme.typography.labelSmall,
                        color = contentColor.copy(alpha = 0.85f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Box(
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(contentColor.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = deity.symbolGlyph,
                        color = if (bhaktiStyle.isMultiColor) GoldGlow else MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.titleSmall,
                        fontFamily = DevanagariFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Virtual Puja Action Strip right inside the Deity Sanctuary
        VirtualPujaToolbar(
            isHindi = isHindi,
            isAartiActive = isAartiActive,
            onToggleAarti = onToggleAarti,
            onRingBell = onRingBell,
            onOfferFlowers = onOfferFlowers,
            onBlowShankh = onBlowShankh,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )

        // Tabs: Chalisa | Aarti | Mantras & Effects | Custom
        TabRow(
            selectedTabIndex = selectedTab.coerceIn(0, tabs.lastIndex),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    modifier = Modifier.testTag("deity_tab_$index"),
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> SyncedSacredTextReader(
                sacredText = deity.chalisa,
                isHindi = isHindi,
                fontScale = fontScale,
                tanpuraEnabled = tanpuraEnabled,
                playbackState = playbackState,
                accentColor = accentPrimary,
                onPlayOrToggle = onPlayOrToggle,
                onStopAudio = onStopAudio,
                onPreviousVerse = onPreviousVerse,
                onNextVerse = onNextVerse,
                onCycleSpeed = onCycleSpeed,
                onToggleTanpura = onToggleTanpura
            )
            1 -> SyncedSacredTextReader(
                sacredText = deity.aarti,
                isHindi = isHindi,
                fontScale = fontScale,
                tanpuraEnabled = tanpuraEnabled,
                playbackState = playbackState,
                accentColor = accentPrimary,
                onPlayOrToggle = onPlayOrToggle,
                onStopAudio = onStopAudio,
                onPreviousVerse = onPreviousVerse,
                onNextVerse = onNextVerse,
                onCycleSpeed = onCycleSpeed,
                onToggleTanpura = onToggleTanpura
            )
            2 -> DailyMantrasTab(
                mantras = deity.mantras,
                isHindi = isHindi,
                fontScale = fontScale,
                playbackState = playbackState,
                japaMap = japaMap,
                accentColor = accentPrimary,
                onPlayMantra = { mantra ->
                    val verse = VerseLine(hindi = mantra.mantraHi, english = mantra.mantraEn)
                    onPlayOrToggle("mantra_${mantra.id}", listOf(verse), 0)
                },
                onIncrementJapa = onIncrementJapa,
                onResetJapa = onResetJapa
            )
            else -> CustomDeityTextsTab(
                customList = customForDeity,
                isHindi = isHindi,
                fontScale = fontScale,
                tanpuraEnabled = tanpuraEnabled,
                playbackState = playbackState,
                accentColor = accentPrimary,
                onPlayOrToggle = onPlayOrToggle,
                onStopAudio = onStopAudio,
                onPreviousVerse = onPreviousVerse,
                onNextVerse = onNextVerse,
                onCycleSpeed = onCycleSpeed,
                onToggleTanpura = onToggleTanpura
            )
        }
    }
}

@Composable
fun SyncedSacredTextReader(
    sacredText: SacredText,
    isHindi: Boolean,
    fontScale: Float,
    tanpuraEnabled: Boolean,
    playbackState: ChantPlaybackState,
    accentColor: Color,
    onPlayOrToggle: (String, List<VerseLine>, Int?) -> Unit,
    onStopAudio: () -> Unit,
    onPreviousVerse: () -> Unit,
    onNextVerse: () -> Unit,
    onCycleSpeed: () -> Unit,
    onToggleTanpura: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isThisActive = playbackState.activeTextId == sacredText.id
    val isPlaying = isThisActive && playbackState.isPlaying
    val activeVerseIndex = if (isThisActive) playbackState.currentVerseIndex else -1
    val listState = rememberLazyListState()

    // Real-time auto-scroll to keep the currently spoken/highlighted verse centered
    LaunchedEffect(activeVerseIndex, isPlaying) {
        if (isPlaying && activeVerseIndex >= 0) {
            listState.animateScrollToItem((activeVerseIndex + 1).coerceAtLeast(0))
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Real-Time Synchronized Audio Player Dock
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            tonalElevation = 3.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.GraphicEq,
                                contentDescription = null,
                                tint = accentColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isPlaying) {
                                    if (isHindi) "लाइव ऑडियो-टेक्स्ट सिंक • पद ${activeVerseIndex + 1}/${sacredText.verses.size}"
                                    else "Live Sync Playing • Verse ${activeVerseIndex + 1}/${sacredText.verses.size}"
                                } else {
                                    if (isHindi) "ऑडियो व टेक्स्ट सिंक प्लेयर" else "Real-Time Synced Audio Player"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = accentColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Text(
                            text = if (isHindi) "किसी भी पद पर टैप कर वहाँ से सुनें" else "Tap any verse to jump & sync playback",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Speed & Tanpura controls
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable(onClick = onCycleSpeed)
                                .testTag("audio_speed_button")
                        ) {
                            Text(
                                text = "${String.format("%.2f", playbackState.speed)}x",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (tanpuraEnabled) accentColor.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable(onClick = onToggleTanpura)
                                .testTag("audio_tanpura_toggle")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.MusicNote,
                                    contentDescription = null,
                                    tint = if (tanpuraEnabled) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = if (isHindi) "तानपुरा" else "Drone",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (tanpuraEnabled) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Transport buttons & Real-Time Progress Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onPreviousVerse,
                        enabled = isThisActive && activeVerseIndex > 0,
                        modifier = Modifier.size(44.dp).testTag("audio_prev_button")
                    ) {
                        Icon(Icons.Filled.SkipPrevious, contentDescription = "Previous verse")
                    }

                    FilledIconButton(
                        onClick = { onPlayOrToggle(sacredText.id, sacredText.verses, null) },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("audio_play_pause_button"),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = accentColor,
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                            contentDescription = stringResource(R.string.cd_play_pause)
                        )
                    }

                    IconButton(
                        onClick = onNextVerse,
                        enabled = isThisActive && activeVerseIndex < sacredText.verses.lastIndex,
                        modifier = Modifier.size(44.dp).testTag("audio_next_button")
                    ) {
                        Icon(Icons.Filled.SkipNext, contentDescription = "Next verse")
                    }

                    if (isThisActive) {
                        IconButton(
                            onClick = onStopAudio,
                            modifier = Modifier.size(44.dp).testTag("audio_stop_button")
                        ) {
                            Icon(Icons.Filled.Stop, contentDescription = "Stop chanting")
                        }
                    }

                    val overallProgress = if (isThisActive && sacredText.verses.isNotEmpty()) {
                        ((activeVerseIndex.coerceAtLeast(0) + playbackState.verseProgress) / sacredText.verses.size.toFloat())
                            .coerceIn(0f, 1f)
                    } else 0f

                    LinearProgressIndicator(
                        progress = { overallProgress },
                        modifier = Modifier
                            .weight(1f)
                            .height(7.dp)
                            .clip(RoundedCornerShape(50)),
                        color = accentColor,
                        trackColor = accentColor.copy(alpha = 0.16f)
                    )
                }
            }
        }

        // Scrollable Synchronized Verses
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Header & Effects Card
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = accentColor.copy(alpha = 0.09f)),
                    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (isHindi) sacredText.titleHi else sacredText.titleEn,
                            style = MaterialTheme.typography.titleLarge,
                            fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.titleLarge.fontFamily,
                            fontWeight = FontWeight.Bold,
                            color = accentColor
                        )
                        Text(
                            text = if (isHindi) sacredText.subtitleHi else sacredText.subtitleEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (sacredText.benefitsEn.isNotBlank() || sacredText.benefitsHi.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (isHindi) "फलश्रुति / लाभ: ${sacredText.benefitsHi}" else "Spiritual Benefits: ${sacredText.benefitsEn}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            itemsIndexed(sacredText.verses) { index, verse ->
                val isHighlighted = isThisActive && index == activeVerseIndex
                val cardBg by animateColorAsState(
                    targetValue = if (isHighlighted) {
                        accentColor.copy(alpha = 0.16f)
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerLow
                    },
                    label = "verse_highlight"
                )

                Column(modifier = Modifier.fillMaxWidth()) {
                    if (verse.sectionTag != null) {
                        Text(
                            text = verse.sectionTag,
                            style = MaterialTheme.typography.labelMedium,
                            color = accentColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 6.dp, bottom = 4.dp, top = 4.dp)
                        )
                    }

                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        border = BorderStroke(
                            width = if (isHighlighted) 2.dp else 1.dp,
                            color = if (isHighlighted) accentColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onPlayOrToggle(sacredText.id, sacredText.verses, index) }
                            .testTag("verse_card_$index")
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "#${index + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isHighlighted) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold
                                )
                                if (isHighlighted) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = accentColor
                                    ) {
                                        Text(
                                            text = if (isHindi) "पाठ जारी" else "Chanting Now",
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            // Primary language verse
                            Text(
                                text = if (isHindi) verse.hindi else verse.english,
                                fontSize = (18f * fontScale).sp,
                                lineHeight = (28f * fontScale).sp,
                                fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.bodyLarge.fontFamily,
                                fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Medium,
                                color = LocalBhaktiStyle.current.resolvedReadingTextColor
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // Secondary bilingual script for easy reading & pronunciation
                            Text(
                                text = if (isHindi) verse.english else verse.hindi,
                                fontSize = (13.5f * fontScale).sp,
                                lineHeight = (20f * fontScale).sp,
                                fontFamily = if (isHindi) MaterialTheme.typography.bodyMedium.fontFamily else DevanagariFontFamily,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (isHighlighted && isPlaying) {
                                Spacer(modifier = Modifier.height(8.dp))
                                LinearProgressIndicator(
                                    progress = { playbackState.verseProgress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(4.dp)
                                        .clip(RoundedCornerShape(50)),
                                    color = accentColor,
                                    trackColor = accentColor.copy(alpha = 0.2f)
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun DailyMantrasTab(
    mantras: List<DailyMantra>,
    isHindi: Boolean,
    fontScale: Float,
    playbackState: ChantPlaybackState,
    japaMap: Map<String, JapaProgressEntity>,
    accentColor: Color,
    onPlayMantra: (DailyMantra) -> Unit,
    onIncrementJapa: (String) -> Unit,
    onResetJapa: (String) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        itemsIndexed(mantras) { _, mantra ->
            val japa = japaMap[mantra.id]
            val count = japa?.count ?: 0
            val malas = japa?.totalMalas ?: 0
            val isPlayingThis = playbackState.activeTextId == "mantra_${mantra.id}" && playbackState.isPlaying

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                border = BorderStroke(1.dp, accentColor.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isHindi) mantra.titleHi else mantra.titleEn,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = accentColor,
                            modifier = Modifier.weight(1f)
                        )
                        FilledTonalButton(
                            onClick = { onPlayMantra(mantra) },
                            modifier = Modifier.height(40.dp).testTag("play_mantra_${mantra.id}"),
                            contentPadding = PaddingValues(horizontal = 12.dp)
                        ) {
                            Icon(
                                imageVector = if (isPlayingThis) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (isPlayingThis) (if (isHindi) "रोकें" else "Pause") else (if (isHindi) "सुनें" else "Chant"),
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Sacred Mantra Box
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = accentColor.copy(alpha = 0.1f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = mantra.mantraHi,
                                fontSize = (19f * fontScale).sp,
                                lineHeight = (29f * fontScale).sp,
                                fontFamily = DevanagariFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = LocalBhaktiStyle.current.resolvedReadingTextColor
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = mantra.mantraEn,
                                fontSize = (14.5f * fontScale).sp,
                                lineHeight = (22f * fontScale).sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (isHindi) "अर्थ: ${mantra.meaningHi}" else "Meaning: ${mantra.meaningEn}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    // Effects / Benefits Section
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Spa,
                            contentDescription = null,
                            tint = ShubhGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHindi) "दैनिक जप के प्रभाव एवं लाभ" else "Daily Chanting Effects & Benefits",
                            style = MaterialTheme.typography.titleSmall,
                            color = ShubhGreen,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    val effects = if (isHindi) mantra.effectsHi else mantra.effectsEn
                    effects.forEach { effect ->
                        Row(
                            modifier = Modifier.padding(vertical = 3.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = ShubhGreen,
                                modifier = Modifier.padding(top = 2.dp).size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = effect,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isHindi) "उत्तम समय: ${mantra.bestTimeHi} • अनुशंसित जप: ${mantra.recommendedCount} बार"
                        else "Best Time: ${mantra.bestTimeEn} • Recommended: ${mantra.recommendedCount} times",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Interactive 108 Japa Mala Counter
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = if (isHindi) "जप माला काउंटर: $count / 108" else "Japa Mala Counter: $count / 108",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isHindi) "पूर्ण मालाएँ: $malas" else "Completed Malas: $malas",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                IconButton(
                                    onClick = { onResetJapa(mantra.id) },
                                    modifier = Modifier.size(40.dp).testTag("reset_japa_${mantra.id}")
                                ) {
                                    Icon(Icons.Filled.Refresh, contentDescription = "Reset counter")
                                }
                                Button(
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onIncrementJapa(mantra.id)
                                    },
                                    modifier = Modifier.height(44.dp).testTag("tap_japa_${mantra.id}")
                                ) {
                                    Text(if (isHindi) "+1 जप" else "+1 Bead")
                                }
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
private fun CustomDeityTextsTab(
    customList: List<CustomDevotionalEntity>,
    isHindi: Boolean,
    fontScale: Float,
    tanpuraEnabled: Boolean,
    playbackState: ChantPlaybackState,
    accentColor: Color,
    onPlayOrToggle: (String, List<VerseLine>, Int?) -> Unit,
    onStopAudio: () -> Unit,
    onPreviousVerse: () -> Unit,
    onNextVerse: () -> Unit,
    onCycleSpeed: () -> Unit,
    onToggleTanpura: () -> Unit
) {
    var selectedIdx by rememberSaveable { mutableIntStateOf(0) }
    val item = customList.getOrNull(selectedIdx) ?: customList.firstOrNull() ?: return
    val sacredText = item.toSacredText()
    SyncedSacredTextReader(
        sacredText = sacredText,
        isHindi = isHindi,
        fontScale = fontScale,
        tanpuraEnabled = tanpuraEnabled,
        playbackState = playbackState,
        accentColor = accentColor,
        onPlayOrToggle = onPlayOrToggle,
        onStopAudio = onStopAudio,
        onPreviousVerse = onPreviousVerse,
        onNextVerse = onNextVerse,
        onCycleSpeed = onCycleSpeed,
        onToggleTanpura = onToggleTanpura
    )
}

fun CustomDevotionalEntity.toSacredText(): SacredText {
    val hiLines = versesHi.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
    val enLines = versesEn.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
    val maxLen = maxOf(hiLines.size, enLines.size, 1)
    val verses = (0 until maxLen).map { i ->
        val hi = hiLines.getOrElse(i) { enLines.getOrElse(i) { "" } }
        val en = enLines.getOrElse(i) { hiLines.getOrElse(i) { "" } }
        VerseLine(hindi = hi, english = en)
    }
    return SacredText(
        id = "custom_$id",
        titleHi = titleHi,
        titleEn = titleEn,
        subtitleHi = "$customDeityName • $devotionalType",
        subtitleEn = "$customDeityName • $devotionalType",
        verses = verses,
        benefitsHi = benefitsHi,
        benefitsEn = benefitsEn,
        estimatedMinutes = (verses.size / 6).coerceAtLeast(1)
    )
}
