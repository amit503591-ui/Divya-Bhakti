package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FormatColorText
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.DeityCatalog
import com.example.data.local.CustomDevotionalEntity
import com.example.data.preferences.AppLanguage
import com.example.data.preferences.ReadingTextColor
import com.example.data.preferences.SacredPalette
import com.example.data.preferences.UserPreferences
import com.example.data.preferences.VisualMode
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.LocalBhaktiStyle

@Composable
fun SettingsScreen(
    preferences: UserPreferences,
    customDevotionals: List<CustomDevotionalEntity>,
    openAddDialogInitially: Boolean = false,
    onSetLanguage: (AppLanguage) -> Unit,
    onSetVisualMode: (VisualMode) -> Unit,
    onSetPalette: (SacredPalette) -> Unit,
    onSetReadingTextColor: (ReadingTextColor) -> Unit,
    onSetFontScale: (Float) -> Unit,
    onSetSpeechSpeed: (Float) -> Unit,
    onSetTanpuraEnabled: (Boolean) -> Unit,
    onAddCustomDevotional: (
        deityId: String,
        customDeityName: String,
        type: String,
        titleEn: String,
        titleHi: String,
        versesHi: String,
        versesEn: String,
        benefitsEn: String,
        benefitsHi: String
    ) -> Unit,
    onDeleteCustomDevotional: (Long) -> Unit,
    onOpenCustomReader: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val isHindi = preferences.language == AppLanguage.HINDI
    var showAddDialog by rememberSaveable { mutableStateOf(openAddDialogInitially) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = if (isHindi) "कस्टमाइज़ेशन एवं सेटिंग्स" else "Customization & Settings",
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.headlineSmall.fontFamily,
                fontWeight = FontWeight.Bold
            )
        }

        // 1. Language Switch
        item {
            SettingsSectionCard(
                title = if (isHindi) "भाषा (Language)" else "Language (भाषा)",
                icon = Icons.Filled.Language
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AppLanguage.entries.forEach { lang ->
                        val selected = preferences.language == lang
                        FilterChip(
                            selected = selected,
                            onClick = { onSetLanguage(lang) },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .testTag("settings_lang_${lang.code}"),
                            label = {
                                Text(
                                    text = if (isHindi) lang.labelHi else lang.labelEn,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                        )
                    }
                }
            }
        }

        // 2. Light Mode / Multi-Color / Dark Mode Toggle + Sacred Color Palettes
        item {
            SettingsSectionCard(
                title = if (isHindi) "थीम एवं लाइट / मल्टी-कलर मोड" else "Theme: Light / Multi-Color Mode",
                icon = Icons.Filled.Palette
            ) {
                // Dedicated Light Mode vs Multi-Color Quick Switch
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isHindi) "मल्टी-कलर भक्ति थीम" else "Multi-Color Sacred Mode",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHindi) "बंद करने पर शांत लाइट मोड सक्रिय होगा"
                            else "Turn off for clean Minimal Light Mode",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = preferences.visualMode == VisualMode.MULTI_COLOR,
                        onCheckedChange = { isMulti ->
                            onSetVisualMode(if (isMulti) VisualMode.MULTI_COLOR else VisualMode.LIGHT)
                        },
                        modifier = Modifier.testTag("settings_multicolor_switch")
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 3-way visual mode selector (Light | Multi-Color | Sacred Night)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    VisualMode.entries.forEach { mode ->
                        val selected = preferences.visualMode == mode
                        FilterChip(
                            selected = selected,
                            onClick = { onSetVisualMode(mode) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_mode_${mode.name.lowercase()}"),
                            label = {
                                Text(
                                    text = if (isHindi) mode.labelHi else mode.labelEn,
                                    maxLines = 1,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = if (isHindi) "मल्टी-कलर पैलेट चुनें" else "Multi-Color Sacred Palettes",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(SacredPalette.entries) { palette ->
                        val selected = preferences.palette == palette && preferences.visualMode == VisualMode.MULTI_COLOR
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(
                                width = if (selected) 2.5.dp else 1.dp,
                                color = if (selected) Color(palette.previewPrimaryHex) else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                            ),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSetPalette(palette) }
                                .testTag("palette_${palette.name.lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.linearGradient(
                                                listOf(
                                                    Color(palette.previewPrimaryHex),
                                                    Color(palette.previewSecondaryHex)
                                                )
                                            )
                                        )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isHindi) palette.labelHi else palette.labelEn,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }

        // 3. Reading Text Color Customization
        item {
            val isDark = preferences.visualMode == VisualMode.DARK
            SettingsSectionCard(
                title = if (isHindi) "पाठ टेक्स्ट रंग (Text Color)" else "Reading Text Color",
                icon = Icons.Filled.FormatColorText
            ) {
                Text(
                    text = if (isHindi) "चालीसा, आरती, मंत्र, रामायण और सुन्दरकाण्ड पढ़ने हेतु टेक्स्ट का रंग चुनें।"
                    else "Customize verse & mantra text color across all Chalisas, Aartis, Ramayan, and Sundarkand.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(ReadingTextColor.entries) { colorOption ->
                        val selected = preferences.readingTextColor == colorOption
                        val swatchColor = if (colorOption == ReadingTextColor.DEFAULT) {
                            MaterialTheme.colorScheme.onSurface
                        } else if (isDark) {
                            Color(colorOption.darkHex)
                        } else {
                            Color(colorOption.lightHex)
                        }
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(
                                width = if (selected) 2.5.dp else 1.dp,
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                            ),
                            color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f) else MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSetReadingTextColor(colorOption) }
                                .testTag("text_color_${colorOption.name.lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(22.dp)
                                        .clip(CircleShape)
                                        .background(swatchColor)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isHindi) colorOption.labelHi else colorOption.labelEn,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }

        // 4. Font Size Adjustment with Live Bilingual & Text Color Preview
        item {
            SettingsSectionCard(
                title = if (isHindi) "फ़ॉन्ट आकार (Font Size)" else "Font Size Adjustment",
                icon = Icons.Filled.FormatSize
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isHindi) "वर्तमान आकार" else "Current Reading Size",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "${(preferences.fontScale * 100).toInt()}%",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                Slider(
                    value = preferences.fontScale,
                    onValueChange = { onSetFontScale(it) },
                    valueRange = 0.85f..1.50f,
                    steps = 5,
                    modifier = Modifier.testTag("settings_font_slider")
                )

                val presets = listOf(
                    0.85f to (if (isHindi) "छोटा" else "Small"),
                    1.00f to (if (isHindi) "सामान्य" else "Normal"),
                    1.15f to (if (isHindi) "बड़ा" else "Large"),
                    1.35f to (if (isHindi) "अति बड़ा" else "XL"),
                    1.50f to (if (isHindi) "वरिष्ठ" else "Elder")
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(presets) { (scale, label) ->
                        val selected = kotlin.math.abs(preferences.fontScale - scale) < 0.05f
                        FilterChip(
                            selected = selected,
                            onClick = { onSetFontScale(scale) },
                            modifier = Modifier.testTag("font_preset_${(scale * 100).toInt()}"),
                            label = { Text(label) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "जय हनुमान ज्ञान गुन सागर। जय कपीस तिहुँ लोक उजागर॥",
                            fontFamily = DevanagariFontFamily,
                            fontSize = (17f * preferences.fontScale).sp,
                            lineHeight = (25f * preferences.fontScale).sp,
                            fontWeight = FontWeight.SemiBold,
                            color = LocalBhaktiStyle.current.resolvedReadingTextColor
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Jai Hanuman Gyan Gun Sagar. Live text color & size preview.",
                            fontSize = (13.5f * preferences.fontScale).sp,
                            lineHeight = (20f * preferences.fontScale).sp,
                            color = LocalBhaktiStyle.current.resolvedReadingTextColor.copy(alpha = 0.78f)
                        )
                    }
                }
            }
        }

        // 4. Audio & Tanpura Accompaniment Settings
        item {
            SettingsSectionCard(
                title = if (isHindi) "ऑडियो एवं तानपुरा सेटिंग्स" else "Synchronized Audio Settings",
                icon = Icons.Filled.MusicNote
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isHindi) "पृष्ठभूमि तानपुरा स्वर" else "Background Tanpura Drone",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHindi) "पाठ के दौरान शांत सा-पा तानपुरा ध्वनि" else "Soft meditative Sa-Pa drone during chanting",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = preferences.tanpuraEnabled,
                        onCheckedChange = onSetTanpuraEnabled,
                        modifier = Modifier.testTag("settings_tanpura_switch")
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = if (isHindi) "पाठ की गति: ${String.format("%.2f", preferences.speechSpeed)}x"
                    else "Recitation Speed: ${String.format("%.2f", preferences.speechSpeed)}x",
                    style = MaterialTheme.typography.labelLarge
                )
                Slider(
                    value = preferences.speechSpeed,
                    onValueChange = onSetSpeechSpeed,
                    valueRange = 0.70f..1.30f,
                    steps = 5,
                    modifier = Modifier.testTag("settings_speed_slider")
                )
            }
        }

        // 5. Add & Manage Custom Chalisa / Aarti / Mantra
        item {
            SettingsSectionCard(
                title = if (isHindi) "कस्टम चालीसा / आरती जोड़ें" else "Custom Chalisas & Aartis",
                icon = Icons.Filled.MenuBook
            ) {
                Text(
                    text = if (isHindi) "अपनी पारिवारिक या क्षेत्रीय चालीसा, आरती या मंत्र जोड़ें और ऑडियो सिंक के साथ पढ़ें।"
                    else "Add your own family or regional Chalisa, Aarti, or Mantra with full real-time audio sync.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = { showAddDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("settings_add_custom_button")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isHindi) "नई कस्टम चालीसा / आरती जोड़ें" else "Add Custom Chalisa / Aarti")
                }

                if (customDevotionals.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    customDevotionals.forEach { item ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (isHindi) item.titleHi else item.titleEn,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${item.customDeityName} • ${item.devotionalType}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(
                                    onClick = { onOpenCustomReader(item.id) },
                                    modifier = Modifier.size(44.dp).testTag("open_custom_${item.id}")
                                ) {
                                    Icon(
                                        Icons.Filled.PlayArrow,
                                        contentDescription = "Read and play",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(
                                    onClick = { onDeleteCustomDevotional(item.id) },
                                    modifier = Modifier.size(44.dp).testTag("delete_custom_${item.id}")
                                ) {
                                    Icon(
                                        Icons.Filled.Delete,
                                        contentDescription = "Delete custom text",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }

    if (showAddDialog) {
        AddCustomDevotionalDialog(
            isHindi = isHindi,
            onDismiss = { showAddDialog = false },
            onSave = { deityId, deityName, type, titleEn, titleHi, versesHi, versesEn, benefitsEn, benefitsHi ->
                onAddCustomDevotional(deityId, deityName, type, titleEn, titleHi, versesHi, versesEn, benefitsEn, benefitsHi)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun SettingsSectionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun AddCustomDevotionalDialog(
    isHindi: Boolean,
    onDismiss: () -> Unit,
    onSave: (
        deityId: String,
        customDeityName: String,
        type: String,
        titleEn: String,
        titleHi: String,
        versesHi: String,
        versesEn: String,
        benefitsEn: String,
        benefitsHi: String
    ) -> Unit
) {
    var selectedType by rememberSaveable { mutableStateOf("CHALISA") }
    var selectedDeityId by rememberSaveable { mutableStateOf("custom") }
    var customDeityName by rememberSaveable { mutableStateOf("") }
    var titleHi by rememberSaveable { mutableStateOf("") }
    var titleEn by rememberSaveable { mutableStateOf("") }
    var versesHi by rememberSaveable { mutableStateOf("") }
    var versesEn by rememberSaveable { mutableStateOf("") }
    var benefits by rememberSaveable { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (isHindi) "कस्टम चालीसा / आरती जोड़ें" else "Add Custom Chalisa / Aarti",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Type selector
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("CHALISA", "AARTI", "MANTRA").forEach { type ->
                        FilterChip(
                            selected = selectedType == type,
                            onClick = { selectedType = type },
                            label = { Text(type, style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }

                // Optional link to an existing deity
                Text(
                    text = if (isHindi) "संबंधित देवता चुनें (वैकल्पिक)" else "Link to Deity (Optional)",
                    style = MaterialTheme.typography.labelMedium
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item {
                        FilterChip(
                            selected = selectedDeityId == "custom",
                            onClick = { selectedDeityId = "custom" },
                            label = { Text(if (isHindi) "अन्य" else "Custom") }
                        )
                    }
                    items(DeityCatalog.allDeities) { deity ->
                        FilterChip(
                            selected = selectedDeityId == deity.id,
                            onClick = {
                                selectedDeityId = deity.id
                                if (customDeityName.isBlank()) {
                                    customDeityName = if (isHindi) deity.nameHi else deity.nameEn
                                }
                            },
                            label = { Text(if (isHindi) deity.nameHi else deity.nameEn, maxLines = 1) }
                        )
                    }
                }

                OutlinedTextField(
                    value = customDeityName,
                    onValueChange = { customDeityName = it },
                    label = { Text(if (isHindi) "देवता का नाम" else "Deity Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("custom_deity_name_input")
                )
                OutlinedTextField(
                    value = titleHi,
                    onValueChange = { titleHi = it },
                    label = { Text(if (isHindi) "शीर्षक (हिन्दी)" else "Title (Hindi)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("custom_title_hi_input")
                )
                OutlinedTextField(
                    value = titleEn,
                    onValueChange = { titleEn = it },
                    label = { Text(if (isHindi) "शीर्षक (English)" else "Title (English)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("custom_title_en_input")
                )
                OutlinedTextField(
                    value = versesHi,
                    onValueChange = { versesHi = it },
                    label = { Text(if (isHindi) "पंक्तियाँ (हिन्दी - प्रत्येक पद नई लाइन में)" else "Verses in Hindi (one per line)") },
                    minLines = 3,
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth().testTag("custom_verses_hi_input")
                )
                OutlinedTextField(
                    value = versesEn,
                    onValueChange = { versesEn = it },
                    label = { Text(if (isHindi) "पंक्तियाँ (English - वैकल्पिक)" else "Verses in English (one per line)") },
                    minLines = 3,
                    maxLines = 6,
                    modifier = Modifier.fillMaxWidth().testTag("custom_verses_en_input")
                )
                OutlinedTextField(
                    value = benefits,
                    onValueChange = { benefits = it },
                    label = { Text(if (isHindi) "लाभ / प्रभाव (वैकल्पिक)" else "Spiritual Benefits / Effects") },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth().testTag("custom_benefits_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        selectedDeityId,
                        customDeityName.ifBlank { if (isHindi) "मेरा आराध्य" else "My Deity" },
                        selectedType,
                        titleEn,
                        titleHi,
                        versesHi,
                        versesEn,
                        benefits,
                        benefits
                    )
                },
                enabled = (titleHi.isNotBlank() || titleEn.isNotBlank()) &&
                    (versesHi.isNotBlank() || versesEn.isNotBlank()),
                modifier = Modifier.testTag("save_custom_devotional_button")
            ) {
                Text(if (isHindi) "सहेजें" else "Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (isHindi) "रद्द करें" else "Cancel")
            }
        }
    )
}
