package com.example.audio

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class KidsVoiceManager(context: Context) {

    private var tts: TextToSpeech? = null
    private var isReady = false
    private var toneGenerator: ToneGenerator? = null

    private val _isMuted = MutableStateFlow(false)
    val isMuted: StateFlow<Boolean> = _isMuted.asStateFlow()

    init {
        try {
            toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 60)
        } catch (_: Exception) {
            toneGenerator = null
        }

        tts = TextToSpeech(context.applicationContext) { status ->
            isReady = status == TextToSpeech.SUCCESS
            if (isReady) {
                tts?.setSpeechRate(0.9f)
                tts?.setPitch(1.08f) // Gentle friendly tone for kids
            }
        }
    }

    fun toggleMute(): Boolean {
        val next = !_isMuted.value
        _isMuted.value = next
        if (next) stop()
        return next
    }

    fun speakBangla(text: String) {
        if (_isMuted.value || text.isBlank()) return
        speakWithPreferredLocales(
            text = text,
            locales = listOf(Locale.forLanguageTag("bn-BD"), Locale.forLanguageTag("bn-IN"), Locale.US)
        )
    }

    fun speakEnglish(text: String) {
        if (_isMuted.value || text.isBlank()) return
        speakWithPreferredLocales(
            text = text,
            locales = listOf(Locale.US, Locale.UK)
        )
    }

    fun speakArabic(arabicText: String, fallbackBnText: String) {
        if (_isMuted.value) return
        val engine = tts
        if (!isReady || engine == null) return
        val arLocale = Locale.forLanguageTag("ar-SA")
        val res = engine.isLanguageAvailable(arLocale)
        if (res >= TextToSpeech.LANG_AVAILABLE) {
            engine.language = arLocale
            engine.speak(arabicText, TextToSpeech.QUEUE_FLUSH, null, "ar_${System.currentTimeMillis()}")
        } else {
            speakBangla(fallbackBnText)
        }
    }

    private fun speakWithPreferredLocales(text: String, locales: List<Locale>) {
        val engine = tts ?: return
        if (!isReady) return
        for (locale in locales) {
            val avail = try {
                engine.isLanguageAvailable(locale)
            } catch (_: Exception) {
                TextToSpeech.LANG_NOT_SUPPORTED
            }
            if (avail >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = locale
                engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "jm_${System.currentTimeMillis()}")
                return
            }
        }
        // Final fallback
        try {
            engine.language = Locale.getDefault()
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "jm_def_${System.currentTimeMillis()}")
        } catch (_: Exception) {
            // Safe no-op on devices without TTS engine
        }
    }

    fun playSuccessChime() {
        if (_isMuted.value) return
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_ACK, 160)
        } catch (_: Exception) {
            // Safe no-op
        }
    }

    fun playGentleOopsChime() {
        if (_isMuted.value) return
        try {
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_NACK, 130)
        } catch (_: Exception) {
            // Safe no-op
        }
    }

    fun stop() {
        try {
            tts?.stop()
        } catch (_: Exception) {
            // Safe no-op
        }
    }

    fun release() {
        try {
            tts?.stop()
            tts?.shutdown()
            tts = null
            toneGenerator?.release()
            toneGenerator = null
        } catch (_: Exception) {
            // Safe no-op
        }
    }
}
