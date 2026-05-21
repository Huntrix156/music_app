package com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.Accessibility

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musicapp.data.model.FontStyleOption
import com.example.musicapp.data.model.FontWeightOption
import com.example.musicapp.data.viewmodel.AccessibilityViewModel
import com.example.musicapp.ui.theme.AccessibilityColors
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.AccessibilityCard
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.SectionLabel


@Composable
fun PreviewTab(
    fontSize: TextUnit,
    fontWeight: FontWeightOption,
    fontStyle: FontStyleOption,
) {
    AccessibilityCard {
        SectionLabel(text = "Live Preview")
        Spacer(Modifier.height(8.dp))

        // Animated preview text
        Text(
            text = AccessibilityViewModel.SAMPLE_TEXT,
            fontSize = fontSize,
            fontWeight = fontWeight.weight,
            fontFamily = fontStyle.family,
            color = AccessibilityColors.TextSecondary,
            lineHeight = fontSize * 1.7f,
        )

        Spacer(Modifier.height(16.dp))

        // Divider
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(AccessibilityColors.Border)
        )

        Spacer(Modifier.height(12.dp))

        // Meta chips
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            listOf(
                "Size"   to "${fontSize.value.toInt()}sp",
                "Weight" to fontWeight.label,
                "Style"  to fontStyle.label,
            ).forEach { (label, value) ->
                Column {
                    Text(
                        text = label.uppercase(),
                        color = AccessibilityColors.TextFaint,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp
                    )
                    Text(
                        text = value,
                        color = AccessibilityColors.Accent,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}