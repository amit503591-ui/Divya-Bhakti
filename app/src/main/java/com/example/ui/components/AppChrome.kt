package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.LiveTv
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.TempleHindu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.preferences.AppLanguage
import com.example.data.preferences.VisualMode
import com.example.domain.panchang.DailyPanchang
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.LocalBhaktiStyle
import com.example.ui.theme.RahuAmber
import com.example.ui.theme.ShubhGreen

enum class BottomNavDestination(
    val route: String,
    val labelEn: String,
    val labelHi: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    DEITIES("deities", "Deities", "देवता", Icons.Filled.TempleHindu, Icons.Outlined.TempleHindu),
    SCRIPTURES("scriptures", "Ramayan", "ग्रंथ", Icons.Filled.AutoStories, Icons.Outlined.AutoStories),
    DARSHAN("darshan", "Darshan", "दर्शन", Icons.Filled.LiveTv, Icons.Outlined.LiveTv),
    PANCHANG("panchang", "Panchang", "पंचांग", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
    SETTINGS("settings", "Settings", "सेटिंग्स", Icons.Filled.Settings, Icons.Outlined.Settings)
}

@Composable
fun DivyaBhaktiHeader(
    language: AppLanguage,
    visualMode: VisualMode,
    onToggleLanguage: () -> Unit,
    onToggleThemeMode: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val style = LocalBhaktiStyle.current
    val isHindi = language == AppLanguage.HINDI
    val isLightMinimal = visualMode == VisualMode.LIGHT
    val titleColor = if (isLightMinimal) MaterialTheme.colorScheme.onSurface else Color.White
    val subtitleColor = if (isLightMinimal) MaterialTheme.colorScheme.onSurfaceVariant else Color.White.copy(alpha = 0.85f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    colors = listOf(style.headerGradientStart, style.headerGradientEnd)
                )
            )
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(
                            if (isLightMinimal) MaterialTheme.colorScheme.primaryContainer
                            else Color.White.copy(alpha = 0.18f)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "ॐ",
                        color = if (isLightMinimal) MaterialTheme.colorScheme.primary else GoldGlow,
                        style = MaterialTheme.typography.titleLarge,
                        fontFamily = DevanagariFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = if (isHindi) "दिव्य भक्ति" else "Divya Bhakti",
                        style = MaterialTheme.typography.titleLarge,
                        fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.headlineSmall.fontFamily,
                        color = titleColor,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Text(
                        text = if (isHindi) "चालीसा • आरती • मंत्र • पंचांग" else "Chalisa • Aarti • Mantra • Darshan",
                        style = MaterialTheme.typography.labelSmall,
                        color = subtitleColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Hindi / English quick pill
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (isLightMinimal) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.22f),
                    modifier = Modifier
                        .height(36.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onToggleLanguage)
                        .testTag("header_language_toggle")
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (isHindi) "EN" else "हिन्दी",
                            color = Color.White,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Light Mode / Multi-Color toggle icon
                IconButton(
                    onClick = onToggleThemeMode,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("header_theme_toggle")
                ) {
                    Icon(
                        imageVector = if (visualMode == VisualMode.MULTI_COLOR) Icons.Filled.Palette else Icons.Filled.WbSunny,
                        contentDescription = stringResource(R.string.cd_toggle_theme),
                        tint = titleColor
                    )
                }

                IconButton(
                    onClick = onOpenSettings,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("header_settings_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Settings,
                        contentDescription = stringResource(R.string.cd_open_settings),
                        tint = titleColor
                    )
                }
            }
        }
    }
}

/**
 * Daily Hindu Panchang & Shubh Muhurth strip directly BELOW the app header.
 * Tapping opens the full Hindu Panchang Calendar.
 */
@Composable
fun DailyPanchangStrip(
    panchang: DailyPanchang,
    isHindi: Boolean,
    onOpenFullPanchang: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenFullPanchang)
            .testTag("header_panchang_strip"),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isHindi) {
                            "${panchang.vaarHi} • ${panchang.masaHi} ${panchang.pakshaHi} ${panchang.tithiHi}"
                        } else {
                            "${panchang.vaarEn} • ${panchang.masaEn} ${panchang.pakshaEn} ${panchang.tithiEn}"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHindi) "विक्रम संवत ${panchang.vikramSamvat}" else "VS ${panchang.vikramSamvat}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Shubh Abhijit Muhurat pill
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = ShubhGreen.copy(alpha = 0.14f),
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isHindi) "शुभ मुहूर्त: ${panchang.abhijitMuhurat}" else "Shubh: ${panchang.abhijitMuhurat}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ShubhGreen,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Nakshatra / Rahu Kaal pill
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = RahuAmber.copy(alpha = 0.13f),
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isHindi) "नक्षत्र: ${panchang.nakshatraHi} • राहु: ${panchang.rahuKaal}" else "Nakshatra: ${panchang.nakshatraEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = RahuAmber,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DivyaBhaktiFooter(
    currentRoute: String,
    isHindi: Boolean,
    onNavigate: (BottomNavDestination) -> Unit
) {
    NavigationBar(
        windowInsets = WindowInsets.navigationBars,
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 4.dp
    ) {
        BottomNavDestination.entries.forEach { dest ->
            val selected = currentRoute == dest.route
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(dest) },
                modifier = Modifier.testTag("footer_tab_${dest.route}"),
                icon = {
                    Icon(
                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                        contentDescription = if (isHindi) dest.labelHi else dest.labelEn
                    )
                },
                label = {
                    Text(
                        text = if (isHindi) dest.labelHi else dest.labelEn,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}
