package com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.Accessibility

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musicapp.data.model.TTS_RATE_MAX
import com.example.musicapp.data.model.TTS_RATE_MIN
import com.example.musicapp.data.viewmodel.AccessibilityViewModel
import com.example.musicapp.ui.theme.AccessibilityColors
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.AccessibilityCard
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.SectionLabel
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.SoundBars

@Composable
fun ReadAloudTab(
    isSpeaking: Boolean,
    speechRate: Float,
    onSpeakToggle: () -> Unit,
    onSpeechRateChange: (Float) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {

        // ── TTS Card ──────────────────────────────────────────────────────────
        AccessibilityCard {

            // Header row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Icon + info
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(AccessibilityColors.AccentDim, AccessibilityColors.AccentBorder)
                                )
                            )
                            .border(1.dp, AccessibilityColors.BorderActive, RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🔊", fontSize = 18.sp)
                    }

                    Column {
                        Text(
                            text = "Offline Read Aloud",
                            color = AccessibilityColors.TextSecondary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Works without internet · Uses device voice",
                            color = AccessibilityColors.TextDim,
                            fontSize = 11.sp
                        )
                    }
                }

                // Play / Stop button
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (isSpeaking)
                                Brush.linearGradient(listOf(
                                    AccessibilityColors.SpeakStop,
                                    AccessibilityColors.SpeakStop
                                ))
                            else
                                Brush.linearGradient(listOf(
                                    AccessibilityColors.SpeakPlay1,
                                    AccessibilityColors.SpeakPlay2
                                ))
                        )
                        .then(
                            if (isSpeaking) Modifier. border(
                                1.dp,
                                AccessibilityColors.SpeakStopBorder,
                                RoundedCornerShape(10.dp)
                            ) else Modifier
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(),
                        ) { onSpeakToggle() }
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (isSpeaking) {
                            SoundBars(isAnimating = true)
                            Text(
                                text = "Stop",
                                color = AccessibilityColors.SpeakStopText,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        } else {
                            Text(
                                text = "▶  Play",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // Divider
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(AccessibilityColors.Border)
            )

            Spacer(Modifier.height(12.dp))

            // Speed row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Speed",
                    color = AccessibilityColors.TextDim,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.widthIn(min = 40.dp)
                )

                Slider(
                    value = speechRate,
                    onValueChange = onSpeechRateChange,
                    valueRange = TTS_RATE_MIN..TTS_RATE_MAX,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = AccessibilityColors.Accent,
                        activeTrackColor = AccessibilityColors.Accent,
                        inactiveTrackColor = AccessibilityColors.Border,
                    )
                )

                Text(
                    text = "${"%.1f".format(speechRate)}×",
                    color = AccessibilityColors.Accent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.widthIn(min = 32.dp)
                )
            }
        }

        // ── Sample text card ──────────────────────────────────────────────────
        AccessibilityCard {
            SectionLabel(text = "What will be read")
            Spacer(Modifier.height(4.dp))
            Text(
                text = AccessibilityViewModel.SAMPLE_TEXT,
                color = AccessibilityColors.TextMuted,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )
        }
    }
}