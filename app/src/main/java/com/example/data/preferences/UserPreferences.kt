package com.example.data.preferences

enum class AppLanguage(val code: String, val labelEn: String, val labelHi: String) {
    HINDI("hi", "Hindi (हिन्दी)", "हिन्दी"),
    ENGLISH("en", "English", "अंग्रेज़ी (English)")
}

enum class VisualMode(val labelEn: String, val labelHi: String) {
    LIGHT("Light Mode", "लाइट मोड"),
    MULTI_COLOR("Multi-Color", "मल्टी-कलर"),
    DARK("Sacred Night", "रात्रि मोड")
}

enum class SacredPalette(
    val labelEn: String,
    val labelHi: String,
    val previewPrimaryHex: Long,
    val previewSecondaryHex: Long
) {
    KESAR_SAFFRON("Kesar Saffron", "केसरिया भगवा", 0xFFD84315, 0xFFF9A825),
    NEELKANTH_ROYAL("Neelkanth Royal", "नीलकंठ रॉयल", 0xFF1565C0, 0xFF00897B),
    DEVI_SHAKTI("Devi Shakti", "देवी शक्ति", 0xFFAD1457, 0xFFD84315),
    VRINDAVAN_EMERALD("Vrindavan Tulsi", "वृंदावन तुलसी", 0xFF1B7A46, 0xFF00838F)
}

enum class ReadingTextColor(
    val labelEn: String,
    val labelHi: String,
    val lightHex: Long,
    val darkHex: Long
) {
    DEFAULT("Theme Auto", "थीम के अनुसार", 0xFF2B1810, 0xFFFDF3E7),
    KUMKUM_MAROON("Kumkum Maroon", "कुमकुम लाल", 0xFF8B1E14, 0xFFFFB4A8),
    SAFFRON_OCHRE("Saffron Ochre", "केसरिया गेरुआ", 0xFFA64B00, 0xFFFFCC80),
    ROYAL_INDIGO("Neelkanth Blue", "नीलकंठ नीला", 0xFF1A3A7A, 0xFFA8C8FF),
    TULSI_GREEN("Tulsi Green", "तुलसी हरा", 0xFF145A32, 0xFFA5E6BA),
    LOTUS_PLUM("Devi Plum", "देवी बैंगनी", 0xFF6A1B4D, 0xFFF4B4DA),
    PURE_OBSIDIAN("Deep Black", "गहरा काला", 0xFF0F0F0F, 0xFFFFFFFF)
}

data class UserPreferences(
    val language: AppLanguage = AppLanguage.HINDI,
    val visualMode: VisualMode = VisualMode.MULTI_COLOR,
    val palette: SacredPalette = SacredPalette.KESAR_SAFFRON,
    val readingTextColor: ReadingTextColor = ReadingTextColor.DEFAULT,
    val fontScale: Float = 1.0f,
    val speechSpeed: Float = 0.92f,
    val tanpuraEnabled: Boolean = true,
    val ramayanPlanDays: Int = 9,
    val completedRamayanUnits: Set<String> = emptySet()
)
