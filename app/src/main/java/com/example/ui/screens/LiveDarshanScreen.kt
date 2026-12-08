package com.example.ui.screens

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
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
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.R
import com.example.data.content.LiveDarshanCatalog
import com.example.data.model.TempleLiveDarshan
import com.example.ui.components.VirtualPujaToolbar
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.GoldGlow

@Composable
fun LiveDarshanScreen(
    isHindi: Boolean,
    isAartiActive: Boolean,
    onToggleAarti: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedTempleId by rememberSaveable { mutableStateOf(LiveDarshanCatalog.temples.first().id) }
    var showEmbeddedStream by rememberSaveable { mutableStateOf(false) }

    val selectedTemple = remember(selectedTempleId) {
        LiveDarshanCatalog.temples.find { it.id == selectedTempleId }
            ?: LiveDarshanCatalog.temples.first()
    }
    val accentColor = Color(selectedTemple.accentHex)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Section Header
        item {
            Column {
                Text(
                    text = if (isHindi) "प्रमुख मंदिर लाइव दर्शन" else "Famous Temples Live Darshan",
                    style = MaterialTheme.typography.headlineSmall,
                    fontFamily = if (isHindi) DevanagariFontFamily else MaterialTheme.typography.headlineSmall.fontFamily,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isHindi) "मंदिर चुनें, लाइव दर्शन करें और आरती, घंटी व पुष्प अर्पित करें"
                    else "Select a sacred shrine for embedded live darshan & interactive puja",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Temple Selector Chips
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(LiveDarshanCatalog.temples, key = { it.id }) { temple ->
                    val selected = temple.id == selectedTemple.id
                    FilterChip(
                        selected = selected,
                        onClick = {
                            selectedTempleId = temple.id
                        },
                        modifier = Modifier.testTag("temple_chip_${temple.id}"),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.TempleHindu,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            Text(
                                text = if (isHindi) temple.nameHi else temple.nameEn,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(temple.accentHex),
                            selectedLabelColor = Color.White,
                            selectedLeadingIconColor = Color.White
                        )
                    )
                }
            }
        }

        // Embedded Live Darshan Player Frame
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .background(Color(0xFF1A0B07))
                    ) {
                        if (showEmbeddedStream) {
                            SecureLiveDarshanWebView(
                                embedUrl = selectedTemple.embedUrl,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            // Rich Sanctum Darshan View with instant play trigger
                            Image(
                                painter = painterResource(id = R.drawable.img_sanctum_darshan_1796735746368),
                                contentDescription = if (isHindi) selectedTemple.nameHi else selectedTemple.nameEn,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Black.copy(alpha = 0.25f),
                                                Color.Black.copy(alpha = 0.72f)
                                            )
                                        )
                                    )
                            )
                            // LIVE Badge
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color(0xFFD32F2F),
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(7.dp)
                                            .background(Color.White, CircleShape)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isHindi) "लाइव दर्शन" else "LIVE DARSHAN",
                                        color = Color.White,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            // Center Play Embedded Stream CTA
                            Column(
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable { showEmbeddedStream = true }
                                    .padding(12.dp)
                                    .testTag("start_live_stream_button"),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PlayCircle,
                                    contentDescription = if (isHindi) "लाइव स्ट्रीम चलाएँ" else "Load embedded live stream",
                                    tint = GoldGlow,
                                    modifier = Modifier.size(58.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = if (isHindi) "लाइव प्रसारण चलाएँ" else "Load Live Temple Stream",
                                    color = Color.White,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = if (isHindi) selectedTemple.nameHi else selectedTemple.nameEn,
                                    color = Color.White,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isHindi) selectedTemple.locationHi else selectedTemple.locationEn,
                                    color = Color.White.copy(alpha = 0.85f),
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    }

                    // Stream mode switcher & Official Portal link
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { showEmbeddedStream = !showEmbeddedStream },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .testTag("toggle_stream_mode_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LiveTv,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (showEmbeddedStream) {
                                    if (isHindi) "गर्भगृह दृश्य" else "Sanctum View"
                                } else {
                                    if (isHindi) "लाइव स्ट्रीम" else "Watch Stream"
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                runCatching {
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(selectedTemple.externalUrl))
                                    context.startActivity(intent)
                                }
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .testTag("open_official_temple_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHindi) "आधिकारिक पोर्टल" else "Official Portal",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Virtual Puja Controls directly below Live Darshan!
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = if (isHindi) "वर्चुअल पूजा अर्चना • आरती, घंटी व पुष्प" else "Interactive Virtual Puja • Aarti, Bell & Flowers",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    VirtualPujaToolbar(
                        isHindi = isHindi,
                        isAartiActive = isAartiActive,
                        onToggleAarti = onToggleAarti,
                        onRingBell = onRingBell,
                        onOfferFlowers = onOfferFlowers,
                        onBlowShankh = onBlowShankh
                    )
                }
            }
        }

        // Temple Details & Daily Aarti Timings
        item {
            TempleInfoCard(
                temple = selectedTemple,
                isHindi = isHindi,
                accentColor = accentColor
            )
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun TempleInfoCard(
    temple: TempleLiveDarshan,
    isHindi: Boolean,
    accentColor: Color
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.LocationOn,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHindi) "${temple.deityNameHi} • ${temple.locationHi}" else "${temple.deityNameEn} • ${temple.locationEn}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isHindi) temple.significanceHi else temple.significanceEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.AccessTime,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isHindi) "दैनिक आरती समय सारिणी" else "Daily Temple Aarti Schedule",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            val timings = if (isHindi) temple.aartiTimingsHi else temple.aartiTimingsEn
            timings.forEach { timing ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = accentColor.copy(alpha = 0.09f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                ) {
                    Text(
                        text = timing,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

/**
 * Play-Protect compliant hardened HTTPS-only WebView restricted to YouTube embed domains.
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun SecureLiveDarshanWebView(
    embedUrl: String,
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    mediaPlaybackRequiresUserGesture = false
                    allowFileAccess = false
                    allowContentAccess = false
                    mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                    cacheMode = WebSettings.LOAD_DEFAULT
                }
                webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(
                        view: WebView?,
                        request: WebResourceRequest?
                    ): Boolean {
                        val url = request?.url ?: return true
                        val host = url.host.orEmpty().lowercase()
                        val isAllowed = url.scheme == "https" && (
                            host.endsWith("youtube-nocookie.com") ||
                                host.endsWith("youtube.com") ||
                                host.endsWith("googlevideo.com") ||
                                host.endsWith("ytimg.com")
                            )
                        return !isAllowed
                    }
                }
                loadUrl(embedUrl)
            }
        },
        update = { webView ->
            if (webView.url != embedUrl) {
                webView.loadUrl(embedUrl)
            }
        }
    )
}
