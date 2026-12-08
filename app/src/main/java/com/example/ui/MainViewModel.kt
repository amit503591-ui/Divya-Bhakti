package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.CustomDevotionalEntity
import com.example.data.local.CustomDevotionalRepository
import com.example.data.local.JapaProgressEntity
import com.example.data.model.VerseLine
import com.example.data.preferences.AppLanguage
import com.example.data.preferences.PreferencesRepository
import com.example.data.preferences.ReadingTextColor
import com.example.data.preferences.SacredPalette
import com.example.data.preferences.UserPreferences
import com.example.data.preferences.VisualMode
import com.example.domain.audio.ChantPlaybackState
import com.example.domain.audio.SacredSoundSynthesizer
import com.example.domain.audio.SyncedChantPlayer
import com.example.domain.panchang.CalendarDate
import com.example.domain.panchang.DailyPanchang
import com.example.domain.panchang.HinduPanchangEngine
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PujaEffectState(
    val isAartiActive: Boolean = false,
    val flowerBurstId: Int = 0,
    val bellRingId: Int = 0,
    val shankhBlowId: Int = 0,
    val statusBannerEn: String? = null,
    val statusBannerHi: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = PreferencesRepository(application)
    private val customRepo = CustomDevotionalRepository(
        AppDatabase.getInstance(application).devotionalDao()
    )
    private val synthesizer = SacredSoundSynthesizer()
    private val chantPlayer = SyncedChantPlayer(application, synthesizer)

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserPreferences()
    )

    val customDevotionals: StateFlow<List<CustomDevotionalEntity>> =
        customRepo.allCustomDevotionals.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val japaMap: StateFlow<Map<String, JapaProgressEntity>> =
        customRepo.allJapaProgress
            .map { list -> list.associateBy { it.mantraKey } }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyMap()
            )

    val playbackState: StateFlow<ChantPlaybackState> = chantPlayer.state

    private val _todayPanchang = MutableStateFlow(HinduPanchangEngine.calculate(CalendarDate.today()))
    val todayPanchang: StateFlow<DailyPanchang> = _todayPanchang.asStateFlow()

    private val _selectedCalendarDate = MutableStateFlow(CalendarDate.today())
    val selectedCalendarDate: StateFlow<CalendarDate> = _selectedCalendarDate.asStateFlow()

    private val _selectedDatePanchang = MutableStateFlow(HinduPanchangEngine.calculate(CalendarDate.today()))
    val selectedDatePanchang: StateFlow<DailyPanchang> = _selectedDatePanchang.asStateFlow()

    private val _pujaEffects = MutableStateFlow(PujaEffectState())
    val pujaEffects: StateFlow<PujaEffectState> = _pujaEffects.asStateFlow()

    fun selectCalendarDate(date: CalendarDate) {
        _selectedCalendarDate.value = date
        _selectedDatePanchang.value = HinduPanchangEngine.calculate(date)
    }

    fun toggleLanguage() {
        val next = if (preferences.value.language == AppLanguage.HINDI) {
            AppLanguage.ENGLISH
        } else {
            AppLanguage.HINDI
        }
        setLanguage(next)
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setLanguage(language)
            chantPlayer.updateLanguage(language)
        }
    }

    fun setVisualMode(mode: VisualMode) {
        viewModelScope.launch { prefsRepo.setVisualMode(mode) }
    }

    fun toggleLightAndMultiColor() {
        val next = if (preferences.value.visualMode == VisualMode.MULTI_COLOR) {
            VisualMode.LIGHT
        } else {
            VisualMode.MULTI_COLOR
        }
        setVisualMode(next)
    }

    fun setPalette(palette: SacredPalette) {
        viewModelScope.launch {
            prefsRepo.setPalette(palette)
            if (preferences.value.visualMode == VisualMode.LIGHT) {
                prefsRepo.setVisualMode(VisualMode.MULTI_COLOR)
            }
        }
    }

    fun setReadingTextColor(color: ReadingTextColor) {
        viewModelScope.launch { prefsRepo.setReadingTextColor(color) }
    }

    fun setRamayanPlanDays(days: Int) {
        viewModelScope.launch { prefsRepo.setRamayanPlanDays(days) }
    }

    fun toggleRamayanUnitCompleted(unitKey: String) {
        viewModelScope.launch { prefsRepo.toggleRamayanUnitCompleted(unitKey) }
    }

    fun resetRamayanPlanProgress(planDays: Int) {
        viewModelScope.launch { prefsRepo.resetRamayanPlanProgress(planDays) }
    }

    fun setFontScale(scale: Float) {
        viewModelScope.launch { prefsRepo.setFontScale(scale) }
    }

    fun setSpeechSpeed(speed: Float) {
        viewModelScope.launch {
            prefsRepo.setSpeechSpeed(speed)
            chantPlayer.updateSpeed(speed)
        }
    }

    fun setTanpuraEnabled(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setTanpuraEnabled(enabled)
            if (!enabled) synthesizer.stopTanpuraDrone()
        }
    }

    // Real-time synchronized audio playback
    fun playOrToggleChant(textId: String, verses: List<VerseLine>, startIndex: Int? = null) {
        val prefs = preferences.value
        chantPlayer.playOrToggle(
            textId = textId,
            verses = verses,
            language = prefs.language,
            speed = prefs.speechSpeed,
            withTanpura = prefs.tanpuraEnabled,
            startIndex = startIndex
        )
    }

    fun pauseChant() = chantPlayer.pause()
    fun stopChant() = chantPlayer.stop()
    fun nextVerse() = chantPlayer.nextVerse()
    fun previousVerse() = chantPlayer.previousVerse()
    fun seekToVerse(index: Int) = chantPlayer.seekToVerse(index)

    // Virtual Puja actions: Aarti, Bell, Flower Offering, Shankh
    fun triggerTempleBell() {
        synthesizer.playTempleBell()
        _pujaEffects.update {
            it.copy(
                bellRingId = it.bellRingId + 1,
                statusBannerEn = "Sacred Bell Rung • Shubh Ghanta Naad",
                statusBannerHi = "पवित्र घंटा नाद सम्पन्न"
            )
        }
        clearBannerLater()
    }

    fun triggerFlowerOffering() {
        synthesizer.playAartiChime()
        _pujaEffects.update {
            it.copy(
                flowerBurstId = it.flowerBurstId + 1,
                statusBannerEn = "Pushpa Arpan • Flowers Offered with Devotion",
                statusBannerHi = "पुष्प अर्पण • श्रद्धापूर्वक पुष्प समर्पित"
            )
        }
        clearBannerLater()
    }

    fun toggleVirtualAarti() {
        val next = !_pujaEffects.value.isAartiActive
        if (next) {
            synthesizer.playAartiChime()
        }
        _pujaEffects.update {
            it.copy(
                isAartiActive = next,
                statusBannerEn = if (next) "Performing Sacred Aarti Thali..." else "Aarti Completed",
                statusBannerHi = if (next) "दिव्य आरती थाल प्रज्वलित..." else "आरती सम्पन्न हुई"
            )
        }
        clearBannerLater()
    }

    fun triggerShankh() {
        synthesizer.playShankh()
        _pujaEffects.update {
            it.copy(
                shankhBlowId = it.shankhBlowId + 1,
                statusBannerEn = "Sacred Shankh Naad • Auspicious Resonance",
                statusBannerHi = "पावन शंखनाद सम्पन्न"
            )
        }
        clearBannerLater()
    }

    private fun clearBannerLater() {
        viewModelScope.launch {
            delay(2600L)
            _pujaEffects.update { it.copy(statusBannerEn = null, statusBannerHi = null) }
        }
    }

    // Japa Mala counter
    fun incrementJapa(mantraKey: String) {
        val current = japaMap.value[mantraKey]
        viewModelScope.launch {
            customRepo.incrementJapa(
                mantraKey = mantraKey,
                currentCount = current?.count ?: 0,
                currentMalas = current?.totalMalas ?: 0
            )
        }
    }

    fun resetJapa(mantraKey: String) {
        viewModelScope.launch { customRepo.resetJapa(mantraKey) }
    }

    // Custom Chalisa / Aarti / Mantra CRUD
    fun addCustomDevotional(
        deityId: String,
        customDeityName: String,
        type: String,
        titleEn: String,
        titleHi: String,
        versesHi: String,
        versesEn: String,
        benefitsEn: String,
        benefitsHi: String
    ) {
        viewModelScope.launch {
            customRepo.saveCustomDevotional(
                CustomDevotionalEntity(
                    deityId = deityId,
                    customDeityName = customDeityName.trim(),
                    devotionalType = type,
                    titleEn = titleEn.trim().ifEmpty { titleHi.trim() },
                    titleHi = titleHi.trim().ifEmpty { titleEn.trim() },
                    versesHi = versesHi.trim().ifEmpty { versesEn.trim() },
                    versesEn = versesEn.trim().ifEmpty { versesHi.trim() },
                    benefitsEn = benefitsEn.trim(),
                    benefitsHi = benefitsHi.trim()
                )
            )
        }
    }

    fun deleteCustomDevotional(id: Long) {
        viewModelScope.launch { customRepo.deleteCustomDevotional(id) }
    }

    override fun onCleared() {
        super.onCleared()
        chantPlayer.release()
        synthesizer.release()
    }
}
