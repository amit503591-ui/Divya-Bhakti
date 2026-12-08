package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.bhaktiDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "divya_bhakti_prefs"
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val VISUAL_MODE = stringPreferencesKey("visual_mode")
        val PALETTE = stringPreferencesKey("palette")
        val READING_TEXT_COLOR = stringPreferencesKey("reading_text_color")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val SPEECH_SPEED = floatPreferencesKey("speech_speed")
        val TANPURA_ENABLED = booleanPreferencesKey("tanpura_enabled")
        val RAMAYAN_PLAN_DAYS = intPreferencesKey("ramayan_plan_days")
        val COMPLETED_RAMAYAN_UNITS = stringSetPreferencesKey("completed_ramayan_units")
    }

    val preferencesFlow: Flow<UserPreferences> = context.bhaktiDataStore.data.map { prefs ->
        val language = runCatching {
            AppLanguage.valueOf(prefs[Keys.LANGUAGE] ?: AppLanguage.HINDI.name)
        }.getOrDefault(AppLanguage.HINDI)

        val visualMode = runCatching {
            VisualMode.valueOf(prefs[Keys.VISUAL_MODE] ?: VisualMode.MULTI_COLOR.name)
        }.getOrDefault(VisualMode.MULTI_COLOR)

        val palette = runCatching {
            SacredPalette.valueOf(prefs[Keys.PALETTE] ?: SacredPalette.KESAR_SAFFRON.name)
        }.getOrDefault(SacredPalette.KESAR_SAFFRON)

        val readingTextColor = runCatching {
            ReadingTextColor.valueOf(prefs[Keys.READING_TEXT_COLOR] ?: ReadingTextColor.DEFAULT.name)
        }.getOrDefault(ReadingTextColor.DEFAULT)

        val planDays = prefs[Keys.RAMAYAN_PLAN_DAYS] ?: 9
        val validPlanDays = if (planDays in listOf(1, 9, 30)) planDays else 9

        UserPreferences(
            language = language,
            visualMode = visualMode,
            palette = palette,
            readingTextColor = readingTextColor,
            fontScale = (prefs[Keys.FONT_SCALE] ?: 1.0f).coerceIn(0.85f, 1.5f),
            speechSpeed = (prefs[Keys.SPEECH_SPEED] ?: 0.92f).coerceIn(0.65f, 1.35f),
            tanpuraEnabled = prefs[Keys.TANPURA_ENABLED] ?: true,
            ramayanPlanDays = validPlanDays,
            completedRamayanUnits = prefs[Keys.COMPLETED_RAMAYAN_UNITS] ?: emptySet()
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.bhaktiDataStore.edit { it[Keys.LANGUAGE] = language.name }
    }

    suspend fun setVisualMode(mode: VisualMode) {
        context.bhaktiDataStore.edit { it[Keys.VISUAL_MODE] = mode.name }
    }

    suspend fun setPalette(palette: SacredPalette) {
        context.bhaktiDataStore.edit { it[Keys.PALETTE] = palette.name }
    }

    suspend fun setReadingTextColor(color: ReadingTextColor) {
        context.bhaktiDataStore.edit { it[Keys.READING_TEXT_COLOR] = color.name }
    }

    suspend fun setFontScale(scale: Float) {
        context.bhaktiDataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.5f) }
    }

    suspend fun setSpeechSpeed(speed: Float) {
        context.bhaktiDataStore.edit { it[Keys.SPEECH_SPEED] = speed.coerceIn(0.65f, 1.35f) }
    }

    suspend fun setTanpuraEnabled(enabled: Boolean) {
        context.bhaktiDataStore.edit { it[Keys.TANPURA_ENABLED] = enabled }
    }

    suspend fun setRamayanPlanDays(days: Int) {
        val valid = if (days in listOf(1, 9, 30)) days else 9
        context.bhaktiDataStore.edit { it[Keys.RAMAYAN_PLAN_DAYS] = valid }
    }

    suspend fun toggleRamayanUnitCompleted(unitKey: String) {
        context.bhaktiDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_RAMAYAN_UNITS]?.toMutableSet() ?: mutableSetOf()
            if (current.contains(unitKey)) current.remove(unitKey) else current.add(unitKey)
            prefs[Keys.COMPLETED_RAMAYAN_UNITS] = current
        }
    }

    suspend fun resetRamayanPlanProgress(planDays: Int) {
        val prefix = "${planDays}_"
        context.bhaktiDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_RAMAYAN_UNITS]?.filterNot { it.startsWith(prefix) }?.toSet() ?: emptySet()
            prefs[Keys.COMPLETED_RAMAYAN_UNITS] = current
        }
    }
}
