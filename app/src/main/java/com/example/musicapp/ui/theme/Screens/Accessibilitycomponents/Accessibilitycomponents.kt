package com.example.musicapp.ui.theme.Screens.Accessibilitycomponents

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musicapp.ui.theme.AccessibilityColors

// ─── Section Label ────────────────────────────────────────────────────────────

@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        color = AccessibilityColors.TextFaint,
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.sp,
        modifier = modifier.padding(bottom = 10.dp)
    )
}

// ─── Pill Button ──────────────────────────────────────────────────────────────

@Composable
fun PillButton(
    label: String,
    isActive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit = {},
) {
    val bgColor    = if (isActive) AccessibilityColors.PillActive  else AccessibilityColors.SurfaceDim
    val borderColor = if (isActive) AccessibilityColors.Accent      else AccessibilityColors.Border
    val textColor   = if (isActive) AccessibilityColors.Accent      else AccessibilityColors.TabInactive

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(10.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = AccessibilityColors.Accent)
            ) { onClick() }
            .padding(vertical = 10.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        content()
        Text(
            text = label,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

// ─── Size Step Button ─────────────────────────────────────────────────────────

@Composable
fun SizeStepButton(
    symbol: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val alpha = if (enabled) 1f else 0.3f

    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(AccessibilityColors.SurfaceDim)
            .border(1.dp, AccessibilityColors.Border, RoundedCornerShape(10.dp))
            .then(
                if (enabled) Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = ripple(color = AccessibilityColors.Accent)
                ) { onClick() } else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = symbol,
            color = AccessibilityColors.Accent.copy(alpha = alpha),
            fontSize = 22.sp,
            fontWeight = FontWeight.Light,
        )
    }
}

// ─── Animated Sound Bars ──────────────────────────────────────────────────────

@Composable
fun SoundBars(
    isAnimating: Boolean,
    modifier: Modifier = Modifier,
    barColor: Color = AccessibilityColors.Accent,
    barCount: Int = 5,
    maxBarHeight: Dp = 20.dp,
    minBarHeight: Dp = 4.dp,
) {
    val delays = listOf(0, 150, 300, 150, 0)

    Row(
        modifier = modifier.height(maxBarHeight),
        horizontalArrangement = Arrangement.spacedBy(3.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        repeat(barCount) { i ->
            val infiniteTransition = rememberInfiniteTransition(label = "bar_$i")
            val animatedHeight by if (isAnimating) {
                infiniteTransition.animateFloat(
                    initialValue = minBarHeight.value,
                    targetValue = maxBarHeight.value,
                    animationSpec = infiniteRepeatable(
                        animation = tween(
                            durationMillis = 400,
                            delayMillis = delays.getOrElse(i) { 0 },
                            easing = FastOutSlowInEasing
                        ),
                        repeatMode = RepeatMode.Reverse
                    ),
                    label = "bar_height_$i"
                )
            } else {
                remember { mutableStateOf(minBarHeight.value) }
            }

            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height(animatedHeight.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(barColor)
            )
        }
    }
}

// ─── Pulsing Dot ─────────────────────────────────────────────────────────────

@Composable
fun PulsingDot(color: Color = AccessibilityColors.Accent) {
    val infiniteTransition = rememberInfiniteTransition(label = "dot_pulse")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.4f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dot_alpha"
    )
    Box(
        modifier = Modifier
            .size(6.dp)
            .clip(CircleShape)
            .background(color.copy(alpha = alpha))
    )
}

// ─── Card Container ───────────────────────────────────────────────────────────

@Composable
fun AccessibilityCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(AccessibilityColors.SurfaceDim)
            .border(1.dp, AccessibilityColors.Border, RoundedCornerShape(14.dp))
            .padding(20.dp),
        content = content
    )
}