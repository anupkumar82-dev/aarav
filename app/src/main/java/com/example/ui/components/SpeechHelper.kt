package com.example.ui.components

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

class SpeechController(context: Context) {
    private var ready = false
    private var tts: TextToSpeech? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            ready = (status == TextToSpeech.SUCCESS)
        }
    }

    fun isLocaleAvailable(localeTag: String): Boolean {
        val engine = tts ?: return false
        if (!ready) return false
        val status = engine.isLanguageAvailable(Locale.forLanguageTag(localeTag))
        return status >= TextToSpeech.LANG_AVAILABLE
    }

    fun speak(text: String, localeTag: String, speechRate: Float = 0.88f): Boolean {
        val engine = tts ?: return false
        if (!ready) return false
        val locale = Locale.forLanguageTag(localeTag)
        val result = engine.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            val fallback = if (localeTag.startsWith("en-")) Locale.ENGLISH else Locale.getDefault()
            engine.setLanguage(fallback)
        }
        // Prefer an exact offline/regional voice match when the device has multiple English voices
        if (localeTag.startsWith("en-")) {
            val targetCountry = locale.country
            val exactVoice = engine.voices?.firstOrNull { voice ->
                voice.locale.language.equals("en", ignoreCase = true) &&
                    voice.locale.country.equals(targetCountry, ignoreCase = true)
            }
            if (exactVoice != null) {
                engine.voice = exactVoice
            }
        }
        engine.setSpeechRate(speechRate.coerceIn(0.6f, 1.25f))
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "gaurs_tts_${System.currentTimeMillis()}")
        return true
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}

@Composable
fun rememberSpeechController(): SpeechController {
    val context = LocalContext.current
    val controller = remember { SpeechController(context) }
    DisposableEffect(Unit) {
        onDispose { controller.shutdown() }
    }
    return controller
}
