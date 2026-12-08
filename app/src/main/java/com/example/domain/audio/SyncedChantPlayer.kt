package com.example.domain.audio

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.data.model.VerseLine
import com.example.data.preferences.AppLanguage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale

data class ChantPlaybackState(
    val activeTextId: String? = null,
    val isPlaying: Boolean = false,
    val currentVerseIndex: Int = 0,
    val totalVerses: Int = 0,
    val verseProgress: Float = 0f,
    val speed: Float = 0.92f,
    val ttsReady: Boolean = false
)

/**
 * Real-time audio & text synchronized chant player.
 * Uses Android TextToSpeech with Hindi (hi-IN) / English (en-IN) voices and
 * UtteranceProgressListener callbacks so the active verse is highlighted and
 * auto-scrolled in real time. Includes a resilient rhythmic fallback timer
 * paired with the Tanpura drone if a device lacks an offline TTS voice pack.
 */
class SyncedChantPlayer(
    context: Context,
    private val synthesizer: SacredSoundSynthesizer
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val _state = MutableStateFlow(ChantPlaybackState())
    val state: StateFlow<ChantPlaybackState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var currentVerses: List<VerseLine> = emptyList()
    private var currentLanguage: AppLanguage = AppLanguage.HINDI
    private var tanpuraEnabled: Boolean = true

    private var progressTickerJob: Job? = null
    private var fallbackAdvanceJob: Job? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                _state.update { it.copy(ttsReady = true) }
                setupListener()
            }
        }
    }

    private fun setupListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                val index = utteranceId?.removePrefix("verse_")?.toIntOrNull() ?: return
                scope.launch {
                    fallbackAdvanceJob?.cancel()
                    _state.update {
                        it.copy(
                            isPlaying = true,
                            currentVerseIndex = index,
                            verseProgress = 0.05f
                        )
                    }
                    startVerseProgressTicker(index)
                }
            }

            override fun onDone(utteranceId: String?) {
                val index = utteranceId?.removePrefix("verse_")?.toIntOrNull() ?: return
                scope.launch {
                    if (!_state.value.isPlaying) return@launch
                    val next = index + 1
                    if (next < currentVerses.size) {
                        speakVerse(next)
                    } else {
                        stop()
                    }
                }
            }

            @Deprecated("Deprecated in Android API")
            override fun onError(utteranceId: String?) {
                val index = utteranceId?.removePrefix("verse_")?.toIntOrNull() ?: return
                scope.launch {
                    if (_state.value.isPlaying) {
                        runFallbackTimedVerse(index)
                    }
                }
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                val index = utteranceId?.removePrefix("verse_")?.toIntOrNull() ?: return
                scope.launch {
                    if (_state.value.isPlaying) {
                        runFallbackTimedVerse(index)
                    }
                }
            }
        })
    }

    fun playOrToggle(
        textId: String,
        verses: List<VerseLine>,
        language: AppLanguage,
        speed: Float,
        withTanpura: Boolean,
        startIndex: Int? = null
    ) {
        if (verses.isEmpty()) return
        val current = _state.value

        if (current.activeTextId == textId && current.isPlaying && startIndex == null) {
            pause()
            return
        }

        val targetIndex = when {
            startIndex != null -> startIndex.coerceIn(0, verses.lastIndex)
            current.activeTextId == textId && current.currentVerseIndex < verses.size -> current.currentVerseIndex
            else -> 0
        }

        currentVerses = verses
        currentLanguage = language
        tanpuraEnabled = withTanpura

        _state.value = current.copy(
            activeTextId = textId,
            isPlaying = true,
            currentVerseIndex = targetIndex,
            totalVerses = verses.size,
            verseProgress = 0f,
            speed = speed
        )

        if (tanpuraEnabled) {
            synthesizer.startTanpuraDrone()
        }
        speakVerse(targetIndex)
    }

    fun pause() {
        progressTickerJob?.cancel()
        fallbackAdvanceJob?.cancel()
        runCatching { tts?.stop() }
        synthesizer.stopTanpuraDrone()
        _state.update { it.copy(isPlaying = false) }
    }

    fun stop() {
        progressTickerJob?.cancel()
        fallbackAdvanceJob?.cancel()
        runCatching { tts?.stop() }
        synthesizer.stopTanpuraDrone()
        _state.update {
            it.copy(
                isPlaying = false,
                currentVerseIndex = 0,
                verseProgress = 0f
            )
        }
    }

    fun seekToVerse(index: Int) {
        if (currentVerses.isEmpty()) return
        val clamped = index.coerceIn(0, currentVerses.lastIndex)
        _state.update { it.copy(currentVerseIndex = clamped, verseProgress = 0f) }
        if (_state.value.isPlaying) {
            speakVerse(clamped)
        }
    }

    fun nextVerse() {
        if (currentVerses.isEmpty()) return
        val next = (_state.value.currentVerseIndex + 1).coerceAtMost(currentVerses.lastIndex)
        seekToVerse(next)
    }

    fun previousVerse() {
        if (currentVerses.isEmpty()) return
        val prev = (_state.value.currentVerseIndex - 1).coerceAtLeast(0)
        seekToVerse(prev)
    }

    fun updateSpeed(speed: Float) {
        _state.update { it.copy(speed = speed) }
        runCatching { tts?.setSpeechRate(speed) }
    }

    fun updateLanguage(language: AppLanguage) {
        currentLanguage = language
        if (_state.value.isPlaying && currentVerses.isNotEmpty()) {
            speakVerse(_state.value.currentVerseIndex)
        }
    }

    private fun speakVerse(index: Int) {
        if (index !in currentVerses.indices) {
            stop()
            return
        }
        progressTickerJob?.cancel()
        fallbackAdvanceJob?.cancel()

        val verse = currentVerses[index]
        val spokenText = if (currentLanguage == AppLanguage.HINDI) verse.hindi else verse.english
        val engine = tts

        if (engine != null && _state.value.ttsReady) {
            val locale = if (currentLanguage == AppLanguage.HINDI) {
                Locale("hi", "IN")
            } else {
                Locale("en", "IN")
            }
            val langResult = runCatching { engine.setLanguage(locale) }.getOrDefault(TextToSpeech.LANG_NOT_SUPPORTED)
            if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                runCatching { engine.setLanguage(Locale.US) }
            }
            runCatching {
                engine.setSpeechRate(_state.value.speed)
                engine.setPitch(0.95f)
            }
            val params = Bundle()
            val result = runCatching {
                engine.speak(spokenText, TextToSpeech.QUEUE_FLUSH, params, "verse_$index")
            }.getOrDefault(TextToSpeech.ERROR)

            if (result == TextToSpeech.SUCCESS) {
                // Watchdog in case TTS voice silently stalls on headless emulators
                fallbackAdvanceJob = scope.launch {
                    delay(1800)
                    if (_state.value.isPlaying && _state.value.currentVerseIndex == index && _state.value.verseProgress < 0.04f) {
                        runFallbackTimedVerse(index)
                    }
                }
                return
            }
        }

        runFallbackTimedVerse(index)
    }

    private fun estimateDurationMs(verse: VerseLine): Long {
        val text = if (currentLanguage == AppLanguage.HINDI) verse.hindi else verse.english
        val baseMs = (text.length * 72L).coerceIn(3200L, 11000L)
        val rate = _state.value.speed.coerceIn(0.65f, 1.35f)
        return (baseMs / rate).toLong()
    }

    private fun startVerseProgressTicker(index: Int) {
        progressTickerJob?.cancel()
        val verse = currentVerses.getOrNull(index) ?: return
        val durationMs = estimateDurationMs(verse)
        progressTickerJob = scope.launch {
            val start = System.currentTimeMillis()
            while (isActive && _state.value.isPlaying && _state.value.currentVerseIndex == index) {
                val elapsed = System.currentTimeMillis() - start
                val pct = (elapsed.toFloat() / durationMs.toFloat()).coerceIn(0.05f, 0.98f)
                _state.update { it.copy(verseProgress = pct) }
                delay(80L)
            }
        }
    }

    private fun runFallbackTimedVerse(index: Int) {
        fallbackAdvanceJob?.cancel()
        val verse = currentVerses.getOrNull(index) ?: return
        val durationMs = estimateDurationMs(verse)
        _state.update { it.copy(currentVerseIndex = index, verseProgress = 0.05f) }
        startVerseProgressTicker(index)
        fallbackAdvanceJob = scope.launch {
            delay(durationMs)
            if (_state.value.isPlaying && _state.value.currentVerseIndex == index) {
                val next = index + 1
                if (next < currentVerses.size) {
                    speakVerse(next)
                } else {
                    stop()
                }
            }
        }
    }

    fun release() {
        stop()
        runCatching { tts?.shutdown() }
        tts = null
    }
}
