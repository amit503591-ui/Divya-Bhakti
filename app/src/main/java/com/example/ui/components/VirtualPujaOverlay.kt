package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.SpatialAudioOff
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.PujaEffectState
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.KumkumPrimary
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class FlowerPetal(
    val xFraction: Float,
    val delayFraction: Float,
    val speedFactor: Float,
    val sizeDp: Float,
    val swayAmplitude: Float,
    val color: Color,
    val initialRotation: Float
)

@Composable
fun VirtualPujaToolbar(
    isHindi: Boolean,
    isAartiActive: Boolean,
    onToggleAarti: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PujaActionButton(
            label = if (isHindi) "आरती" else "Aarti",
            icon = Icons.Filled.LocalFireDepartment,
            highlighted = isAartiActive,
            accentColor = Color(0xFFD84315),
            testTag = "puja_aarti_button",
            modifier = Modifier.weight(1f),
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onToggleAarti()
            }
        )
        PujaActionButton(
            label = if (isHindi) "घंटी" else "Bell",
            icon = Icons.Filled.NotificationsActive,
            highlighted = false,
            accentColor = Color(0xFFC77D12),
            testTag = "puja_bell_button",
            modifier = Modifier.weight(1f),
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onRingBell()
            }
        )
        PujaActionButton(
            label = if (isHindi) "पुष्प" else "Flowers",
            icon = Icons.Filled.LocalFlorist,
            highlighted = false,
            accentColor = Color(0xFFC2185B),
            testTag = "puja_flowers_button",
            modifier = Modifier.weight(1f),
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onOfferFlowers()
            }
        )
        PujaActionButton(
            label = if (isHindi) "शंख" else "Shankh",
            icon = Icons.Filled.SpatialAudioOff,
            highlighted = false,
            accentColor = Color(0xFF00796B),
            testTag = "puja_shankh_button",
            modifier = Modifier.weight(1f),
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onBlowShankh()
            }
        )
    }
}

@Composable
private fun PujaActionButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    highlighted: Boolean,
    accentColor: Color,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    FilledTonalButton(
        onClick = onClick,
        modifier = modifier
            .height(50.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = if (highlighted) accentColor else accentColor.copy(alpha = 0.14f),
            contentColor = if (highlighted) Color.White else accentColor
        )
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Full-screen devotional overlay rendering animated flower petal showers,
 * orbiting golden Aarti diya plate, and brass temple bell ripples.
 */
@Composable
fun PujaEffectsOverlay(
    effects: PujaEffectState,
    isHindi: Boolean,
    modifier: Modifier = Modifier
) {
    val flowerProgress = remember { Animatable(1f) }
    val bellRippleProgress = remember { Animatable(1f) }

    val petals = remember(effects.flowerBurstId) {
        val palette = listOf(
            Color(0xFFFF9800), // Marigold
            Color(0xFFFFC107), // Golden Marigold
            Color(0xFFE91E63), // Lotus Pink
            Color(0xFFD32F2F), // Hibiscus Red
            Color(0xFFFFF8E1), // Jasmine Ivory
            Color(0xFF4CAF50)  // Sacred Tulsi/Bilva leaf
        )
        val rng = Random(effects.flowerBurstId * 997 + 17)
        List(38) {
            FlowerPetal(
                xFraction = rng.nextFloat(),
                delayFraction = rng.nextFloat() * 0.35f,
                speedFactor = 0.8f + rng.nextFloat() * 0.55f,
                sizeDp = 10f + rng.nextFloat() * 12f,
                swayAmplitude = 18f + rng.nextFloat() * 34f,
                color = palette[rng.nextInt(palette.size)],
                initialRotation = rng.nextFloat() * 360f
            )
        }
    }

    LaunchedEffect(effects.flowerBurstId) {
        if (effects.flowerBurstId > 0) {
            flowerProgress.snapTo(0f)
            flowerProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 3400, easing = LinearEasing)
            )
        }
    }

    LaunchedEffect(effects.bellRingId) {
        if (effects.bellRingId > 0) {
            bellRippleProgress.snapTo(0f)
            bellRippleProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1600, easing = FastOutSlowInEasing)
            )
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "aarti_orbit")
    val aartiAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "aarti_angle"
    )
    val flameFlicker by infiniteTransition.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 340, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flame_flicker"
    )

    Box(modifier = modifier.fillMaxSize()) {
        // Canvas for Flower Petals, Bell Waves, and Orbiting Aarti Thali
        if (flowerProgress.value < 0.99f || bellRippleProgress.value < 0.99f || effects.isAartiActive) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                // 1. Cascading Flower Petals
                if (flowerProgress.value < 0.99f && effects.flowerBurstId > 0) {
                    val tGlobal = flowerProgress.value
                    petals.forEach { petal ->
                        val localT = ((tGlobal - petal.delayFraction) * petal.speedFactor).coerceIn(0f, 1.2f)
                        if (localT > 0f && localT < 1.1f) {
                            val y = -40f + localT * (size.height + 120f)
                            val x = petal.xFraction * size.width +
                                sin(localT * 8.0).toFloat() * petal.swayAmplitude
                            val alpha = (1f - (localT - 0.75f).coerceAtLeast(0f) * 3.5f).coerceIn(0f, 0.92f)
                            val petalPx = petal.sizeDp.dp.toPx()
                            rotate(
                                degrees = petal.initialRotation + localT * 290f,
                                pivot = Offset(x, y)
                            ) {
                                drawOval(
                                    color = petal.color.copy(alpha = alpha),
                                    topLeft = Offset(x - petalPx * 0.65f, y - petalPx * 0.4f),
                                    size = Size(petalPx * 1.3f, petalPx * 0.8f)
                                )
                            }
                        }
                    }
                }

                // 2. Temple Bell Golden Sound Ripples at top center
                if (bellRippleProgress.value < 0.99f && effects.bellRingId > 0) {
                    val p = bellRippleProgress.value
                    val center = Offset(size.width / 2f, size.height * 0.22f)
                    for (ring in 0..2) {
                        val rp = (p - ring * 0.16f).coerceIn(0f, 1f)
                        if (rp > 0f) {
                            drawCircle(
                                color = GoldGlow.copy(alpha = (1f - rp) * 0.55f),
                                radius = 24.dp.toPx() + rp * size.minDimension * 0.42f,
                                center = center,
                                style = androidx.compose.ui.graphics.drawscope.Stroke(
                                    width = (4f * (1f - rp) + 1f).dp.toPx()
                                )
                            )
                        }
                    }
                }

                // 3. Orbiting Sacred Brass Aarti Diya Thali
                if (effects.isAartiActive) {
                    val orbitCenter = Offset(size.width / 2f, size.height * 0.44f)
                    val radiusX = size.width * 0.28f
                    val radiusY = size.height * 0.14f
                    val thaliX = orbitCenter.x + cos(aartiAngle) * radiusX
                    val thaliY = orbitCenter.y + sin(aartiAngle) * radiusY
                    val thaliPos = Offset(thaliX, thaliY)

                    // Outer sacred golden glow
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFFD54F).copy(alpha = 0.62f * flameFlicker),
                                Color(0xFFFF6F00).copy(alpha = 0.24f),
                                Color.Transparent
                            ),
                            center = thaliPos,
                            radius = 78.dp.toPx()
                        ),
                        radius = 78.dp.toPx(),
                        center = thaliPos
                    )

                    // Brass Thali plate
                    drawCircle(
                        color = Color(0xFFC88A1E),
                        radius = 30.dp.toPx(),
                        center = thaliPos
                    )
                    drawCircle(
                        color = Color(0xFFF5C556),
                        radius = 24.dp.toPx(),
                        center = thaliPos
                    )

                    // 5 Radiant Diya Flames arranged on the Thali
                    val flameOffsets = listOf(
                        Offset(0f, -12.dp.toPx()),
                        Offset(-12.dp.toPx(), 0f),
                        Offset(12.dp.toPx(), 0f),
                        Offset(-8.dp.toPx(), 10.dp.toPx()),
                        Offset(8.dp.toPx(), 10.dp.toPx())
                    )
                    flameOffsets.forEach { offset ->
                        val fp = thaliPos + offset
                        drawCircle(
                            color = Color(0xFFFF6D00),
                            radius = (6.dp.toPx() * flameFlicker),
                            center = fp
                        )
                        drawCircle(
                            color = Color(0xFFFFF59D),
                            radius = (3.2.dp.toPx() * flameFlicker),
                            center = fp.copy(y = fp.y - 1.5.dp.toPx())
                        )
                    }
                }
            }
        }

        // Floating Sacred Feedback Pill
        val bannerText = if (isHindi) effects.statusBannerHi else effects.statusBannerEn
        AnimatedVisibility(
            visible = bannerText != null,
            enter = fadeIn(tween(220)),
            exit = fadeOut(tween(300)),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 84.dp, start = 24.dp, end = 24.dp)
        ) {
            if (bannerText != null) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = KumkumPrimary.copy(alpha = 0.94f),
                    shadowElevation = 6.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(GoldGlow, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = bannerText,
                            color = Color.White,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}
