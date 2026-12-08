package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.DeityCatalog
import com.example.data.local.CustomDevotionalEntity
import com.example.data.model.Deity
import com.example.data.model.DeityCategory
import com.example.ui.components.VirtualPujaToolbar
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.LocalBhaktiStyle

private enum class DeityFilter(val labelEn: String, val labelHi: String) {
    ALL("All Deities", "सभी देवता"),
    MAJOR("Indian Deities", "प्रमुख देवता"),
    REGIONAL("Regional Deities", "क्षेत्रीय देवता"),
    CUSTOM("My Custom", "मेरी रचनाएँ")
}

@Composable
fun HomeDeitiesScreen(
    isHindi: Boolean,
    isAartiActive: Boolean,
    customDevotionals: List<CustomDevotionalEntity>,
    onSelectDeity: (String) -> Unit,
    onOpenRamayan: () -> Unit,
    onOpenSundarkand: () -> Unit,
    onOpenCustomReader: (Long) -> Unit,
    onOpenAddCustom: () -> Unit,
    onToggleAarti: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedFilter by rememberSaveable { mutableStateOf(DeityFilter.ALL) }
    val bhaktiStyle = LocalBhaktiStyle.current

    val filteredDeities = remember(searchQuery, selectedFilter) {
        val base = when (selectedFilter) {
            DeityFilter.ALL -> DeityCatalog.allDeities
            DeityFilter.MAJOR -> DeityCatalog.majorDeities
            DeityFilter.REGIONAL -> DeityCatalog.regionalDeities
            DeityFilter.CUSTOM -> emptyList()
        }
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) base
        else base.filter {
            it.nameEn.lowercase().contains(q) ||
                it.nameHi.contains(q) ||
                it.regionEn.lowercase().contains(q) ||
                it.regionHi.contains(q) ||
                it.epithetEn.lowercase().contains(q) ||
                it.chalisa.titleEn.lowercase().contains(q)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Sacred Hero Banner with Generated Temple Courtyard Artwork
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(168.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_temple_hero_1796735745265),
                        contentDescription = if (isHindi) "दिव्य मंदिर प्रांगण" else "Sacred Indian temple courtyard",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Black.copy(alpha = 0.12f),
                                        Color(0xFF2B0E06).copy(alpha = 0.84f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = GoldGlow.copy(alpha = 0.25f)
                        ) {
                            Text(
                                text = if (isHindi) "दैनिक भक्ति साधना" else "DAILY DEVOTIONAL SANCTUARY",
                                style = MaterialTheme.typography.labelSmall,
                                color = GoldGlow,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (isHindi) "सम्पूर्ण चालीसा, आरती और प्रभावशाली मंत्र" else "Full Chalisas, Aartis & Sacred Mantras",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHindi) "प्रत्येक देवी-देवता के लिए रीयल-टाइम ऑडियो सिंक के साथ" else "Pan-Indian & Regional Deities with real-time synced audio",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.88f)
                        )
                    }
                }
            }
        }

        // 2. Quick Virtual Puja Action Strip (Aarti, Bell, Flowers, Shankh)
        item {
            VirtualPujaToolbar(
                isHindi = isHindi,
                isAartiActive = isAartiActive,
                onToggleAarti = onToggleAarti,
                onRingBell = onRingBell,
                onOfferFlowers = onOfferFlowers,
                onBlowShankh = onBlowShankh
            )
        }

        // 2B. Featured Sacred Scriptures: Shri Ramayan (1/9/30 Days) & Shri Sundarkand
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FeaturedScriptureCard(
                    title = if (isHindi) "श्री रामायण पाठ" else "Shri Ramayan",
                    subtitle = if (isHindi) "1 / 9 / 30 दिन पारायण" else "1 / 9 / 30-Day Plans",
                    icon = Icons.Filled.AutoStories,
                    startColor = Color(0xFFB72B0D),
                    endColor = Color(0xFFE68A1E),
                    isMultiColor = bhaktiStyle.isMultiColor,
                    testTag = "home_open_ramayan",
                    modifier = Modifier.weight(1f),
                    onClick = onOpenRamayan
                )
                FeaturedScriptureCard(
                    title = if (isHindi) "श्री सुन्दरकाण्ड" else "Sundarkand",
                    subtitle = if (isHindi) "पूजा विधि • कैसे पढ़ें" else "Puja Method & Guide",
                    icon = Icons.Filled.LocalFireDepartment,
                    startColor = Color(0xFFAD1457),
                    endColor = Color(0xFFD84315),
                    isMultiColor = bhaktiStyle.isMultiColor,
                    testTag = "home_open_sundarkand",
                    modifier = Modifier.weight(1f),
                    onClick = onOpenSundarkand
                )
            }
        }

        // 3. Search Field
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("deity_search_input"),
                placeholder = {
                    Text(
                        text = if (isHindi) "देवता, चालीसा, आरती या राज्य खोजें..." else "Search deities, regional shrines, Chalisa...",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            )
        }

        // 4. Category Filter Chips
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(DeityFilter.entries) { filter ->
                    val countLabel = when (filter) {
                        DeityFilter.ALL -> "(${DeityCatalog.allDeities.size})"
                        DeityFilter.MAJOR -> "(${DeityCatalog.majorDeities.size})"
                        DeityFilter.REGIONAL -> "(${DeityCatalog.regionalDeities.size})"
                        DeityFilter.CUSTOM -> "(${customDevotionals.size})"
                    }
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter },
                        modifier = Modifier.testTag("filter_chip_${filter.name.lowercase()}"),
                        label = {
                            Text(
                                text = "${if (isHindi) filter.labelHi else filter.labelEn} $countLabel",
                                fontWeight = if (selectedFilter == filter) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
        }

        // 5. Custom Devotionals View if CUSTOM filter selected
        if (selectedFilter == DeityFilter.CUSTOM) {
            if (customDevotionals.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Filled.MenuBook,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (isHindi) "अभी कोई कस्टम चालीसा या आरती नहीं जोड़ी गई है" else "No custom Chalisas or Aartis yet",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHindi) "अपनी क्षेत्रीय या पारिवारिक आरती, चालीसा या मंत्र जोड़ें।" else "Add your own family or regional Chalisa, Aarti, or Mantra with audio sync.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .clickable(onClick = onOpenAddCustom)
                                    .testTag("home_add_custom_button")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Filled.Add, contentDescription = null, tint = Color.White)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isHindi) "कस्टम चालीसा / आरती जोड़ें" else "Add Custom Chalisa / Aarti",
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                items(customDevotionals, key = { it.id }) { custom ->
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenCustomReader(custom.id) }
                            .testTag("custom_devotional_card_${custom.id}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.MenuBook,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isHindi) custom.titleHi else custom.titleEn,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${custom.customDeityName} • ${custom.devotionalType}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.Filled.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        } else {
            // 6. Deities List
            items(filteredDeities, key = { it.id }) { deity ->
                DeityCard(
                    deity = deity,
                    isHindi = isHindi,
                    isMultiColor = bhaktiStyle.isMultiColor,
                    onClick = { onSelectDeity(deity.id) }
                )
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun DeityCard(
    deity: Deity,
    isHindi: Boolean,
    isMultiColor: Boolean,
    onClick: () -> Unit
) {
    val primary = Color(deity.primaryColorHex)
    val secondary = Color(deity.secondaryColorHex)

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isMultiColor) {
                primary.copy(alpha = 0.08f)
            } else {
                MaterialTheme.colorScheme.surfaceContainerLow
            }
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (isMultiColor) primary.copy(alpha = 0.28f) else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("deity_card_${deity.id}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Sacred Emblem Badge
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (isMultiColor) {
                            Brush.linearGradient(listOf(primary, secondary))
                        } else {
                            Brush.linearGradient(
                                listOf(
                                    MaterialTheme.colorScheme.primaryContainer,
                                    MaterialTheme.colorScheme.secondaryContainer
                                )
                            )
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = deity.symbolGlyph,
                    color = if (isMultiColor) Color.White else MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleMedium,
                    fontFamily = DevanagariFontFamily,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isHindi) deity.nameHi else deity.nameEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (deity.category == DeityCategory.REGIONAL_INDIAN) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = (if (isMultiColor) primary else MaterialTheme.colorScheme.secondary).copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = if (isHindi) "क्षेत्रीय" else "Regional",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isMultiColor) primary else MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isHindi) deity.epithetHi else deity.epithetEn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SmallBadge(
                        text = if (isHindi) deity.regionHi else deity.regionEn,
                        tint = if (isMultiColor) primary else MaterialTheme.colorScheme.primary
                    )
                    SmallBadge(
                        text = if (isHindi) "चालीसा • आरती • ${deity.mantras.size} मंत्र" else "Chalisa • Aarti • ${deity.mantras.size} Mantras",
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FeaturedScriptureCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    startColor: Color,
    endColor: Color,
    isMultiColor: Boolean,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        border = if (isMultiColor) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (isMultiColor) Brush.linearGradient(listOf(startColor, endColor))
                    else Brush.linearGradient(
                        listOf(
                            MaterialTheme.colorScheme.surfaceContainerLow,
                            MaterialTheme.colorScheme.surfaceContainerHigh
                        )
                    )
                )
                .padding(14.dp)
        ) {
            val contentTint = if (isMultiColor) Color.White else MaterialTheme.colorScheme.primary
            val subTint = if (isMultiColor) Color.White.copy(alpha = 0.88f) else MaterialTheme.colorScheme.onSurfaceVariant
            Column {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isMultiColor) GoldGlow else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = contentTint,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = subTint,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun SmallBadge(text: String, tint: Color) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = tint.copy(alpha = 0.11f)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = tint,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}
