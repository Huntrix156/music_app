package com.example.musicapp.data.viewmodel


import android.app.Application
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.lifecycle.AndroidViewModel
import com.example.musicapp.data.model.AccessibilityTab
import com.example.musicapp.data.model.AccessibilityUiState
import com.example.musicapp.data.model.FONT_SIZE_MAX
import com.example.musicapp.data.model.FONT_SIZE_MIN
import com.example.musicapp.data.model.FONT_SIZE_STEP
import com.example.musicapp.data.model.FontStyleOption
import com.example.musicapp.data.model.FontWeightOption
import com.example.musicapp.data.model.TTS_RATE_MAX
import com.example.musicapp.data.model.TTS_RATE_MIN
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

class AccessibilityViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(AccessibilityUiState())
    val uiState: StateFlow<AccessibilityUiState> = _uiState.asStateFlow()

    private var tts: TextToSpeech? = null
    private var ttsReady = false

    companion object {
        const val SAMPLE_TEXT =
            "Accessibility makes your app usable by everyone. " +
                    "Good design is inclusive design — it considers every person, regardless of ability."
        const val TTS_UTTERANCE_ID = "accessibility_read_aloud"
    }

    init {
        initTts()
    }

    // ─── TTS ─────────────────────────────────────────────────────────────────

    private fun initTts() {
        tts = TextToSpeech(getApplication()) { status ->
            ttsReady = (status == TextToSpeech.SUCCESS)
            if (ttsReady) {
                tts?.language = Locale.getDefault()
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _uiState.update { it.copy(isSpeaking = true) }
                    }
                    override fun onDone(utteranceId: String?) {
                        _uiState.update { it.copy(isSpeaking = false) }
                    }
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _uiState.update { it.copy(isSpeaking = false) }
                    }
                })
            }
        }
    }

    fun speakOrStop() {
        if (_uiState.value.isSpeaking) {
            tts?.stop()
            _uiState.update { it.copy(isSpeaking = false) }
        } else {
            if (!ttsReady) return
            tts?.setSpeechRate(_uiState.value.speechRate)
            tts?.speak(
                SAMPLE_TEXT,
                TextToSpeech.QUEUE_FLUSH,
                null,
                TTS_UTTERANCE_ID
            )
        }
    }

    // ─── Font Size ────────────────────────────────────────────────────────────

    fun increaseFontSize() {
        val current = _uiState.value.fontSize.value.toInt()
        val next = (current + FONT_SIZE_STEP).coerceAtMost(FONT_SIZE_MAX.value.toInt())
        _uiState.update { it.copy(fontSize = next.sp) }
    }

    fun decreaseFontSize() {
        val current = _uiState.value.fontSize.value.toInt()
        val next = (current - FONT_SIZE_STEP).coerceAtLeast(FONT_SIZE_MIN.value.toInt())
        _uiState.update { it.copy(fontSize = next.sp) }
    }

    fun setFontSize(sp: TextUnit) {
        val clamped = sp.value
            .coerceIn(FONT_SIZE_MIN.value, FONT_SIZE_MAX.value)
            .let { it.sp }
        _uiState.update { it.copy(fontSize = clamped) }
    }

    // ─── Font Weight ──────────────────────────────────────────────────────────

    fun setFontWeight(option: FontWeightOption) {
        _uiState.update { it.copy(fontWeight = option) }
    }

    // ─── Font Style ───────────────────────────────────────────────────────────

    fun setFontStyle(option: FontStyleOption) {
        _uiState.update { it.copy(fontStyle = option) }
    }

    // ─── Speech Rate ──────────────────────────────────────────────────────────

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(TTS_RATE_MIN, TTS_RATE_MAX)
        _uiState.update { it.copy(speechRate = clamped) }
        tts?.setSpeechRate(clamped)
    }

    // ─── Tab ─────────────────────────────────────────────────────────────────

    fun setTab(tab: AccessibilityTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    // ─── Cleanup ─────────────────────────────────────────────────────────────

    override fun onCleared() {
        tts?.stop()
        tts?.shutdown()
        super.onCleared()
    }
}