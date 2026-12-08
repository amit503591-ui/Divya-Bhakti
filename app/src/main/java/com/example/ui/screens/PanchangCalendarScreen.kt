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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.panchang.CalendarDate
import com.example.domain.panchang.DailyPanchang
import com.example.domain.panchang.HinduPanchangEngine
import com.example.domain.panchang.MuhuratSlot
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.RahuAmber
import com.example.ui.theme.ShubhGreen

@Composable
fun PanchangCalendarScreen(
    selectedDate: CalendarDate,
    selectedPanchang: DailyPanchang,
    isHindi: Boolean,
    onSelectDate: (CalendarDate) -> Unit,
    modifier: Modifier = Modifier
) {
    var displayYear by rememberSaveable { mutableIntStateOf(selectedDate.year) }
    var displayMonth by rememberSaveable { mutableIntStateOf(selectedDate.month) }

    val monthDays = remember(displayYear, displayMonth) {
        HinduPanchangEngine.getMonthCalendar(displayYear, displayMonth)
    }
    val startOffset = remember(displayYear, displayMonth) {
        HinduPanchangEngine.firstDayOfWeekOffset(displayYear, displayMonth)
    }
    val today = remember { CalendarDate.today() }

    val weekDays = if (isHindi) {
        listOf("रवि", "सोम", "मंगल", "बुध", "गुरु", "शुक्र", "शनि")
    } else {
        listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Celestial Banner Card
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_panchang_celestial_1796735748210),
                        contentDescription = if (isHindi) "वैदिक हिन्दू पंचांग" else "Vedic Hindu Panchang celestial artwork",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFF0E1330).copy(alpha = 0.25f),
                                        Color(0xFF0E1330).copy(alpha = 0.88f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = if (isHindi) "हिन्दू पंचांग कैलेंडर • विक्रम संवत ${selectedPanchang.vikramSamvat}"
                            else "Hindu Panchang Calendar • Vikram Samvat ${selectedPanchang.vikramSamvat}",
                            style = MaterialTheme.typography.labelMedium,
                            color = GoldGlow,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHindi) {
                                "${selectedPanchang.masaHi} • ${selectedPanchang.pakshaHi} ${selectedPanchang.tithiHi}"
                            } else {
                                "${selectedPanchang.masaEn} • ${selectedPanchang.pakshaEn} ${selectedPanchang.tithiEn}"
                            },
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.WbSunny, contentDescription = null, tint = GoldGlow, modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${if (isHindi) "सूर्योदय" else "Sunrise"} ${selectedPanchang.sunrise}",
                                    color = Color.White.copy(alpha = 0.9f),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.NightsStay, contentDescription = null, tint = Color(0xFFB3E5FC), modifier = Modifier.size(15.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${if (isHindi) "सूर्यास्त" else "Sunset"} ${selectedPanchang.sunset}",
                                    color = Color.White.copy(alpha = 0.9f),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    }
                }
            }
        }

        // 2. Interactive Monthly Hindu Panchang Calendar Grid
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = {
                                if (displayMonth == 1) {
                                    displayMonth = 12
                                    displayYear -= 1
                                } else {
                                    displayMonth -= 1
                                }
                            },
                            modifier = Modifier.size(48.dp).testTag("calendar_prev_month")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Previous month")
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${HinduPanchangEngine.monthName(displayMonth, isHindi)} $displayYear",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            TextButton(
                                onClick = {
                                    displayYear = today.year
                                    displayMonth = today.month
                                    onSelectDate(today)
                                },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                                modifier = Modifier.height(26.dp).testTag("calendar_today_button")
                            ) {
                                Text(
                                    text = if (isHindi) "आज पर जाएँ" else "Jump to Today",
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                if (displayMonth == 12) {
                                    displayMonth = 1
                                    displayYear += 1
                                } else {
                                    displayMonth += 1
                                }
                            },
                            modifier = Modifier.size(48.dp).testTag("calendar_next_month")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Next month")
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Weekday headers
                    Row(modifier = Modifier.fillMaxWidth()) {
                        weekDays.forEach { wd ->
                            Text(
                                text = wd,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Calendar cells (rows of 7)
                    val totalCells = startOffset + monthDays.size
                    val rowCount = (totalCells + 6) / 7
                    for (r in 0 until rowCount) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                        ) {
                            for (c in 0 until 7) {
                                val cellIndex = r * 7 + c
                                val dayIdx = cellIndex - startOffset
                                if (dayIdx in monthDays.indices) {
                                    val dayPanchang = monthDays[dayIdx]
                                    val isSelected = dayPanchang.date == selectedDate
                                    val isToday = dayPanchang.date == today
                                    val isSacredTithi = dayPanchang.tithiNumber in listOf(11, 13, 15)

                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .padding(2.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(
                                                when {
                                                    isSelected -> MaterialTheme.colorScheme.primary
                                                    isToday -> MaterialTheme.colorScheme.primaryContainer
                                                    else -> Color.Transparent
                                                }
                                            )
                                            .clickable { onSelectDate(dayPanchang.date) }
                                            .testTag("calendar_day_${dayPanchang.date.day}"),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = dayPanchang.date.day.toString(),
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Medium,
                                                color = when {
                                                    isSelected -> MaterialTheme.colorScheme.onPrimary
                                                    isToday -> MaterialTheme.colorScheme.primary
                                                    else -> MaterialTheme.colorScheme.onSurface
                                                }
                                            )
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(2.dp)
                                            ) {
                                                Text(
                                                    text = "T${dayPanchang.tithiNumber}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                if (isSacredTithi) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(5.dp)
                                                            .background(
                                                                if (isSelected) GoldGlow else Color(0xFFD84315),
                                                                CircleShape
                                                            )
                                                    )
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    Spacer(modifier = Modifier.weight(1f).height(48.dp))
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isHindi) "• नारंगी बिंदु: एकादशी, प्रदोष, पूर्णिमा या अमावस्या" else "• Highlight dot: Ekadashi, Pradosh, Purnima, or Amavasya",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
            }
        }

        // 3. Detailed Panchang Angas Card
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isHindi) "दैनिक पंचांग विवरण" else "Daily Panchang Details",
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.titleMedium.fontFamily,
                            fontWeight = FontWeight.Bold
                        )
                        val vrat = if (isHindi) selectedPanchang.specialVratHi else selectedPanchang.specialVratEn
                        if (vrat != null) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Filled.AutoAwesome,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = vrat,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    PanchangKeyValueRow(
                        label = if (isHindi) "वार एवं आराध्य" else "Vaar & Ruling Deity",
                        value = if (isHindi) "${selectedPanchang.vaarHi} (${selectedPanchang.rulingDeityHi})"
                        else "${selectedPanchang.vaarEn} (${selectedPanchang.rulingDeityEn})"
                    )
                    PanchangKeyValueRow(
                        label = if (isHindi) "तिथि एवं पक्ष" else "Tithi & Paksha",
                        value = if (isHindi) "${selectedPanchang.tithiHi} (${selectedPanchang.pakshaHi})"
                        else "${selectedPanchang.tithiEn} (${selectedPanchang.pakshaEn})"
                    )
                    PanchangKeyValueRow(
                        label = if (isHindi) "नक्षत्र" else "Nakshatra",
                        value = if (isHindi) selectedPanchang.nakshatraHi else selectedPanchang.nakshatraEn
                    )
                    PanchangKeyValueRow(
                        label = if (isHindi) "योग" else "Yoga",
                        value = if (isHindi) selectedPanchang.yogaHi else selectedPanchang.yogaEn
                    )
                    PanchangKeyValueRow(
                        label = if (isHindi) "करण" else "Karana",
                        value = if (isHindi) selectedPanchang.karanaHi else selectedPanchang.karanaEn
                    )
                }
            }
        }

        // 4. Shubh Muhurat & Rahu Kaal Timeline
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Schedule,
                            contentDescription = null,
                            tint = ShubhGreen,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isHindi) "शुभ मुहूर्त एवं अशुभ काल" else "Shubh Muhurat & Inauspicious Timings",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    selectedPanchang.muhurats.forEach { slot ->
                        MuhuratSlotCard(slot = slot, isHindi = isHindi)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun PanchangKeyValueRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun MuhuratSlotCard(slot: MuhuratSlot, isHindi: Boolean) {
    val tint = if (slot.isAuspicious) ShubhGreen else RahuAmber
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = tint.copy(alpha = 0.11f),
        border = BorderStroke(1.dp, tint.copy(alpha = 0.28f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isHindi) slot.nameHi else slot.nameEn,
                    style = MaterialTheme.typography.titleSmall,
                    color = tint,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = slot.timeRange,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = if (isHindi) slot.noteHi else slot.noteEn,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
