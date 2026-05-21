package com.example.musicapp.data.model

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

// ─── Font Size ────────────────────────────────────────────────────────────────

val FONT_SIZE_MIN = 12.sp
val FONT_SIZE_MAX = 32.sp
val FONT_SIZE_DEFAULT = 16.sp
val FONT_SIZE_STEP = 2

// ─── Font Weight Option ───────────────────────────────────────────────────────

data class FontWeightOption(
    val label: String,
    val weight: FontWeight,
    val previewWeight: FontWeight = weight
)

val fontWeightOptions = listOf(
    FontWeightOption("Thin",    FontWeight.Light),
    FontWeightOption("Regular", FontWeight.Normal),
    FontWeightOption("Bold",    FontWeight.Bold),
)

// ─── Font Style Option ────────────────────────────────────────────────────────

data class FontStyleOption(
    val label: String,
    val family: FontFamily,
)

val fontStyleOptions = listOf(
    FontStyleOption("Default", FontFamily.Default),
    FontStyleOption("Serif",   FontFamily.Serif),
    FontStyleOption("Mono",    FontFamily.Monospace),
)

// ─── TTS Speech Rate ─────────────────────────────────────────────────────────

val TTS_RATE_MIN   = 0.5f
val TTS_RATE_MAX   = 2.0f
val TTS_RATE_DEFAULT = 1.0f

// ─── Tabs ─────────────────────────────────────────────────────────────────────

enum class AccessibilityTab(val label: String, val icon: String) {
    TEXT("Text", "Tt"),
    READ_ALOUD("Read Aloud", "♪"),
    PREVIEW("Preview", "▣")
}

// ─── UI State ─────────────────────────────────────────────────────────────────

data class AccessibilityUiState(
    val fontSize: TextUnit = FONT_SIZE_DEFAULT,
    val fontWeight: FontWeightOption = fontWeightOptions[1],
    val fontStyle: FontStyleOption = fontStyleOptions[0],
    val speechRate: Float = TTS_RATE_DEFAULT,
    val isSpeaking: Boolean = false,
    val activeTab: AccessibilityTab = AccessibilityTab.TEXT,
)