package com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.Accessibility

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.musicapp.data.model.AccessibilityTab
import com.example.musicapp.data.viewmodel.AccessibilityViewModel
import com.example.musicapp.ui.theme.AccessibilityColors
import com.example.musicapp.ui.theme.Screens.Accessibilitycomponents.PulsingDot

@Composable
fun AccessibilitySettingsScreen(
    viewModel: AccessibilityViewModel = viewModel(
    factory = androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner.current
    ?.let { androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.getInstance(
        androidx.compose.ui.platform.LocalContext.current.applicationContext as android.app.Application
    ) }
        ?: error("No ViewModelStoreOwner"))
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AccessibilityColors.Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        ) {

            // ── Card ──────────────────────────────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(AccessibilityColors.Surface)
                    .border(1.dp, AccessibilityColors.Border, RoundedCornerShape(20.dp))
            ) {

                // ── Header ────────────────────────────────────────────────────
                Column(modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 28.dp)) {

                    // Badge
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(AccessibilityColors.AccentDim)
                            .border(1.dp, AccessibilityColors.AccentBorder, CircleShape)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        PulsingDot()
                        Text(
                            text = "ACCESSIBILITY",
                            color = AccessibilityColors.Accent,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }

                    Spacer(Modifier.height(14.dp))

                    Text(
                        text = "Display & Reading",
                        color = AccessibilityColors.TextPrimary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = 30.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Customize how content looks and sounds for you.",
                        color = AccessibilityColors.TextDim,
                        fontSize = 13.sp
                    )
                    Spacer(Modifier.height(24.dp))
                }

                // ── Tab Row ───────────────────────────────────────────────────
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = AccessibilityColors.Border,
                        )
                ) {
                    AccessibilityTab.entries.forEach { tab ->
                        val isActive = state.activeTab == tab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    if (isActive)
                                        Brush.verticalGradient(
                                            listOf(AccessibilityColors.AccentDim, AccessibilityColors.Surface)
                                        )
                                    else
                                        Brush.verticalGradient(
                                            listOf(AccessibilityColors.Surface, AccessibilityColors.Surface)
                                        )
                                )
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = ripple(color = AccessibilityColors.Accent)
                                ) { viewModel.setTab(tab) }
                                .padding(vertical = 14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = tab.icon,
                                    fontSize = 14.sp,
                                    color = if (isActive) AccessibilityColors.Accent else AccessibilityColors.TabInactive
                                )
                                Text(
                                    text = tab.label,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isActive) AccessibilityColors.Accent else AccessibilityColors.TabInactive
                                )
                                Spacer(Modifier.height(2.dp))
                                // Active indicator line
                                Box(
                                    modifier = Modifier
                                        .width(24.dp)
                                        .height(2.dp)
                                        .clip(RoundedCornerShape(1.dp))
                                        .background(
                                            if (isActive) AccessibilityColors.Accent
                                            else Color.Transparent
                                        )
                                )
                            }
                        }
                    }
                }

                // ── Tab Content ───────────────────────────────────────────────
                AnimatedContent(
                    targetState = state.activeTab,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(200)) togetherWith
                                fadeOut(animationSpec = tween(150))
                    },
                    label = "tab_content"
                ) { tab ->
                    Box(modifier = Modifier.padding(24.dp)) {
                        when (tab) {
                            AccessibilityTab.TEXT -> TextSettingsTab(
                                fontSize = state.fontSize,
                                fontWeight = state.fontWeight,
                                fontStyle = state.fontStyle,
                                onIncreaseFontSize = viewModel::increaseFontSize,
                                onDecreaseFontSize = viewModel::decreaseFontSize,
                                onSliderChange = { viewModel.setFontSize(it.sp) },
                                onFontWeightSelect = viewModel::setFontWeight,
                                onFontStyleSelect = viewModel::setFontStyle,
                            )

                            AccessibilityTab.READ_ALOUD -> ReadAloudTab(
                                isSpeaking = state.isSpeaking,
                                speechRate = state.speechRate,
                                onSpeakToggle = viewModel::speakOrStop,
                                onSpeechRateChange = viewModel::setSpeechRate,
                            )

                            AccessibilityTab.PREVIEW -> PreviewTab(
                                fontSize = state.fontSize,
                                fontWeight = state.fontWeight,
                                fontStyle = state.fontStyle,
                            )
                        }
                    }
                }
            }
        }
    }
}