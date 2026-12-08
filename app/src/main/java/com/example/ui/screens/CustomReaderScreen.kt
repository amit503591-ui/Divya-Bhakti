package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.CustomDevotionalEntity
import com.example.data.model.VerseLine
import com.example.domain.audio.ChantPlaybackState
import com.example.ui.components.VirtualPujaToolbar

@Composable
fun CustomReaderScreen(
    customEntity: CustomDevotionalEntity,
    isHindi: Boolean,
    fontScale: Float,
    tanpuraEnabled: Boolean,
    playbackState: ChantPlaybackState,
    isAartiActive: Boolean,
    onBack: () -> Unit,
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
    BackHandler { onBack() }

    val sacredText = remember(customEntity) { customEntity.toSacredText() }

    Column(modifier = modifier.fillMaxSize()) {
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isHindi) customEntity.titleHi else customEntity.titleEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${customEntity.customDeityName} • ${customEntity.devotionalType}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
