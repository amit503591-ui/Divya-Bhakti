package com.example.data.model

enum class DeityCategory(val labelEn: String, val labelHi: String) {
    MAJOR_INDIAN("Indian Deities", "प्रमुख देवी-देवता"),
    REGIONAL_INDIAN("Regional Deities", "क्षेत्रीय देवी-देवता")
}

data class VerseLine(
    val hindi: String,
    val english: String,
    val sectionTag: String? = null
)

data class SacredText(
    val id: String,
    val titleHi: String,
    val titleEn: String,
    val subtitleHi: String,
    val subtitleEn: String,
    val verses: List<VerseLine>,
    val benefitsHi: String,
    val benefitsEn: String,
    val estimatedMinutes: Int
)

data class DailyMantra(
    val id: String,
    val titleHi: String,
    val titleEn: String,
    val mantraHi: String,
    val mantraEn: String,
    val meaningHi: String,
    val meaningEn: String,
    val effectsHi: List<String>,
    val effectsEn: List<String>,
    val recommendedCount: Int = 108,
    val bestTimeHi: String,
    val bestTimeEn: String
)

data class Deity(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val epithetHi: String,
    val epithetEn: String,
    val regionHi: String,
    val regionEn: String,
    val category: DeityCategory,
    val sacredDayHi: String,
    val sacredDayEn: String,
    val symbolGlyph: String,
    val primaryColorHex: Long,
    val secondaryColorHex: Long,
    val chalisa: SacredText,
    val aarti: SacredText,
    val mantras: List<DailyMantra>
)

data class TempleLiveDarshan(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val locationHi: String,
    val locationEn: String,
    val deityNameHi: String,
    val deityNameEn: String,
    val embedUrl: String,
    val externalUrl: String,
    val aartiTimingsHi: List<String>,
    val aartiTimingsEn: List<String>,
    val significanceHi: String,
    val significanceEn: String,
    val accentHex: Long
)
