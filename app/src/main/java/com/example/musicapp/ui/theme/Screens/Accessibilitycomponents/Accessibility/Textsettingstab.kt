package com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.Accessibility

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musicapp.data.model.FONT_SIZE_MAX
import com.example.musicapp.data.model.FONT_SIZE_MIN
import com.example.musicapp.data.model.FONT_SIZE_STEP
import com.example.musicapp.data.model.FontStyleOption
import com.example.musicapp.data.model.FontWeightOption
import com.example.musicapp.data.model.fontStyleOptions
import com.example.musicapp.data.model.fontWeightOptions
import com.example.musicapp.ui.theme.AccessibilityColors
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.PillButton
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.SectionLabel
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.SizeStepButton

@Composable
fun TextSettingsTab(
    fontSize: TextUnit,
    fontWeight: FontWeightOption,
    fontStyle: FontStyleOption,
    onIncreaseFontSize: () -> Unit,
    onDecreaseFontSize: () -> Unit,
    onSliderChange: (Float) -> Unit,
    onFontWeightSelect: (FontWeightOption) -> Unit,
    onFontStyleSelect: (FontStyleOption) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {

        // ── Font Size ─────────────────────────────────────────────────────────
        Column {
            SectionLabel(text = "Font Size")
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SizeStepButton(
                    symbol = "−",
                    enabled = fontSize.value > FONT_SIZE_MIN.value,
                    onClick = onDecreaseFontSize
                )

                Slider(
                    value = fontSize.value,
                    onValueChange = onSliderChange,
                    valueRange = FONT_SIZE_MIN.value..FONT_SIZE_MAX.value,
                    steps = ((FONT_SIZE_MAX.value - FONT_SIZE_MIN.value) / FONT_SIZE_STEP).toInt() - 1,
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = AccessibilityColors.Accent,
                        activeTrackColor = AccessibilityColors.Accent,
                        inactiveTrackColor = AccessibilityColors.Border,
                    )
                )

                SizeStepButton(
                    symbol = "+",
                    enabled = fontSize.value < FONT_SIZE_MAX.value,
                    onClick = onIncreaseFontSize
                )

                Text(
                    text = "${fontSize.value.toInt()}sp",
                    color = AccessibilityColors.Accent,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.widthIn(min = 36.dp)
                )
            }
        }

        // ── Font Weight ───────────────────────────────────────────────────────
        Column {
            SectionLabel(text = "Font Weight")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                fontWeightOptions.forEach { option ->
                    PillButton(
                        label = option.label,
                        isActive = fontWeight == option,
                        onClick = { onFontWeightSelect(option) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "T",
                            fontWeight = option.weight,
                            fontSize = 18.sp,
                            color = if (fontWeight == option) AccessibilityColors.Accent
                            else AccessibilityColors.TextMuted,
                            modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }
                }
            }
        }

        // ── Font Style ────────────────────────────────────────────────────────
        Column {
            SectionLabel(text = "Font Style")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                fontStyleOptions.forEach { option ->
                    PillButton(
                        label = option.label,
                        isActive = fontStyle == option,
                        onClick = { onFontStyleSelect(option) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Aa",
                            fontFamily = option.family,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = if (fontStyle == option) AccessibilityColors.Accent
                            else AccessibilityColors.TextMuted,
                            modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }
                }
            }
        }
    }
}