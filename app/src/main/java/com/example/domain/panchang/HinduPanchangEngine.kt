package com.example.domain.panchang

import java.util.Calendar
import kotlin.math.PI
import kotlin.math.acos
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.tan

data class CalendarDate(
    val year: Int,
    val month: Int, // 1..12
    val day: Int
) {
    companion object {
        fun today(): CalendarDate {
            val cal = Calendar.getInstance()
            return CalendarDate(
                year = cal.get(Calendar.YEAR),
                month = cal.get(Calendar.MONTH) + 1,
                day = cal.get(Calendar.DAY_OF_MONTH)
            )
        }
    }
}

data class MuhuratSlot(
    val nameEn: String,
    val nameHi: String,
    val timeRange: String,
    val isAuspicious: Boolean,
    val noteEn: String,
    val noteHi: String
)

data class DailyPanchang(
    val date: CalendarDate,
    val vikramSamvat: Int,
    val vaarEn: String,
    val vaarHi: String,
    val rulingDeityEn: String,
    val rulingDeityHi: String,
    val masaEn: String,
    val masaHi: String,
    val pakshaEn: String,
    val pakshaHi: String,
    val tithiNumber: Int, // 1..15
    val tithiEn: String,
    val tithiHi: String,
    val nakshatraEn: String,
    val nakshatraHi: String,
    val yogaEn: String,
    val yogaHi: String,
    val karanaEn: String,
    val karanaHi: String,
    val sunrise: String,
    val sunset: String,
    val abhijitMuhurat: String,
    val brahmaMuhurat: String,
    val amritKaal: String,
    val rahuKaal: String,
    val specialVratEn: String?,
    val specialVratHi: String?,
    val muhurats: List<MuhuratSlot>
)

object HinduPanchangEngine {

    private val vaarEnList = listOf("Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday")
    private val vaarHiList = listOf("रविवार", "सोमवार", "मंगलवार", "बुधवार", "गुरुवार", "शुक्रवार", "शनिवार")
    private val deityEnList = listOf("Surya & Rama", "Lord Shiva", "Lord Hanuman", "Lord Ganesha", "Lord Vishnu", "Maa Lakshmi & Durga", "Lord Shani & Hanuman")
    private val deityHiList = listOf("सूर्य देव एवं श्री राम", "भगवान शिव", "श्री हनुमान जी", "श्री गणेश जी", "भगवान विष्णु", "माँ लक्ष्मी एवं दुर्गा", "श्री शनि देव एवं हनुमान")

    private val tithiEnList = listOf(
        "Pratipada", "Dwitiya", "Tritiya", "Chaturthi", "Panchami",
        "Shashthi", "Saptami", "Ashtami", "Navami", "Dashami",
        "Ekadashi", "Dwadashi", "Trayodashi", "Chaturdashi", "Purnima"
    )
    private val tithiHiList = listOf(
        "प्रतिपदा", "द्वितीया", "तृतीया", "चतुर्थी", "पंचमी",
        "षष्ठी", "सप्तमी", "अष्टमी", "नवमी", "दशमी",
        "एकादशी", "द्वादशी", "त्रयोदशी", "चतुर्दशी", "पूर्णिमा"
    )

    private val nakshatraEnList = listOf(
        "Ashwini", "Bharani", "Krittika", "Rohini", "Mrigashira", "Ardra",
        "Punarvasu", "Pushya", "Ashlesha", "Magha", "Purva Phalguni", "Uttara Phalguni",
        "Hasta", "Chitra", "Swati", "Vishakha", "Anuradha", "Jyeshtha",
        "Mula", "Purva Ashadha", "Uttara Ashadha", "Shravana", "Dhanishta", "Shatabhisha",
        "Purva Bhadrapada", "Uttara Bhadrapada", "Revati"
    )
    private val nakshatraHiList = listOf(
        "अश्विनी", "भरणी", "कृत्तिका", "रोहिणी", "मृगशिरा", "आर्द्रा",
        "पुनर्वसु", "पुष्य", "आश्लेषा", "मघा", "पूर्व फाल्गुनी", "उत्तर फाल्गुनी",
        "हस्त", "चित्रा", "स्वाति", "विशाखा", "अनुराधा", "ज्येष्ठा",
        "मूल", "पूर्वाषाढ़ा", "उत्तराषाढ़ा", "श्रवण", "धनिष्ठा", "शतभिषा",
        "पूर्व भाद्रपद", "उत्तर भाद्रपद", "रेवती"
    )

    private val yogaEnList = listOf(
        "Vishkumbha", "Priti", "Ayushman", "Saubhagya", "Shobhana", "Atiganda",
        "Sukarma", "Dhriti", "Shula", "Ganda", "Vriddhi", "Dhruva",
        "Vyaghata", "Harshana", "Vajra", "Siddhi", "Vyatipata", "Variyana",
        "Parigha", "Shiva", "Siddha", "Sadhya", "Shubha", "Shukla",
        "Brahma", "Indra", "Vaidhriti"
    )
    private val yogaHiList = listOf(
        "विष्कम्भ", "प्रीति", "आयुष्मान", "सौभाग्य", "शोभन", "अतिगण्ड",
        "सुकर्मा", "धृति", "शूल", "गण्ड", "वृद्धि", "ध्रुव",
        "व्याघात", "हर्षण", "वज्र", "सिद्धि", "व्यतीपात", "वरीयान",
        "परिघ", "शिव", "सिद्ध", "साध्य", "शुभ", "शुक्ल",
        "ब्रह्म", "इन्द्र", "वैधृति"
    )

    private val karanaEnList = listOf(
        "Bava", "Balava", "Kaulava", "Taitila", "Garaja", "Vanija", "Vishti"
    )
    private val karanaHiList = listOf(
        "बव", "बालव", "कौलव", "तैतिल", "गर", "वणिज", "विष्टि (भद्रा)"
    )

    private val masaEnList = listOf(
        "Chaitra", "Vaishakha", "Jyeshtha", "Ashadha", "Shravana", "Bhadrapada",
        "Ashwin", "Kartik", "Margashirsha", "Pausha", "Magha", "Phalguna"
    )
    private val masaHiList = listOf(
        "चैत्र", "वैशाख", "ज्येष्ठ", "आषाढ़", "श्रावण", "भाद्रपद",
        "आश्विन", "कार्तिक", "मार्गशीर्ष", "पौष", "माघ", "फाल्गुन"
    )

    // Weekday Rahu Kaal 1/8th daylight segment index (Sun=0..Sat=6)
    private val rahuSlotByWeekday = listOf(7, 1, 6, 4, 5, 3, 2)
    private val yamagandaSlotByWeekday = listOf(4, 3, 2, 1, 0, 6, 5)
    private val amritSlotByWeekday = listOf(2, 5, 1, 6, 3, 4, 0)

    fun calculate(date: CalendarDate): DailyPanchang {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, date.year)
            set(Calendar.MONTH, date.month - 1)
            set(Calendar.DAY_OF_MONTH, date.day)
            set(Calendar.HOUR_OF_DAY, 6)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
        }
        val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1 // 0 = Sunday .. 6 = Saturday
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)

        // Julian Day at 06:00 IST (~00:30 UTC)
        val jd = julianDay(date.year, date.month, date.day) + 0.02
        val d = jd - 2451545.0

        // Mean solar longitude & equation of center (degrees)
        val sunMeanAnomaly = normalizeDeg(357.52911 + 0.98560028 * d)
        val sunMeanLong = normalizeDeg(280.46646 + 0.98564736 * d)
        val sunEqCenter = 1.9146 * sin(toRad(sunMeanAnomaly)) + 0.0200 * sin(toRad(2 * sunMeanAnomaly))
        val sunTropicalLong = normalizeDeg(sunMeanLong + sunEqCenter)

        // Mean lunar longitude & primary evection/anomaly terms (degrees)
        val moonMeanLong = normalizeDeg(218.3165 + 13.176396 * d)
        val moonMeanAnomaly = normalizeDeg(134.963 + 13.064993 * d)
        val moonElong = normalizeDeg(moonMeanLong - sunMeanLong)
        val moonTropicalLong = normalizeDeg(
            moonMeanLong +
                6.289 * sin(toRad(moonMeanAnomaly)) +
                1.274 * sin(toRad(2 * moonElong - moonMeanAnomaly)) +
                0.658 * sin(toRad(2 * moonElong))
        )

        // Lahiri Ayanamsa (~24.22 deg in 2026)
        val ayanamsa = 23.85 + 0.01397 * ((jd - 2451545.0) / 365.25)
        val sunSidereal = normalizeDeg(sunTropicalLong - ayanamsa)
        val moonSidereal = normalizeDeg(moonTropicalLong - ayanamsa)

        // Tithi (1..30)
        val lunarSunDiff = normalizeDeg(moonTropicalLong - sunTropicalLong)
        val tithiIndex0 = floor(lunarSunDiff / 12.0).toInt().coerceIn(0, 29)
        val isShukla = tithiIndex0 < 15
        val tithiWithinPaksha = (tithiIndex0 % 15) + 1 // 1..15

        val tithiEn = if (!isShukla && tithiWithinPaksha == 15) "Amavasya" else tithiEnList[tithiWithinPaksha - 1]
        val tithiHi = if (!isShukla && tithiWithinPaksha == 15) "अमावस्या" else tithiHiList[tithiWithinPaksha - 1]
        val pakshaEn = if (isShukla) "Shukla Paksha" else "Krishna Paksha"
        val pakshaHi = if (isShukla) "शुक्ल पक्ष" else "कृष्ण पक्ष"

        // Nakshatra (0..26)
        val nakshatraIdx = floor(moonSidereal / (360.0 / 27.0)).toInt().coerceIn(0, 26)

        // Yoga (0..26)
        val yogaIdx = floor(normalizeDeg(sunSidereal + moonSidereal) / (360.0 / 27.0)).toInt().coerceIn(0, 26)

        // Karana
        val karanaIdx = (floor(lunarSunDiff / 6.0).toInt() % 7).coerceIn(0, 6)

        // Approximate Hindu Masa from Sun Sidereal Rashi
        val masaIdx = floor(sunSidereal / 30.0).toInt().coerceIn(0, 11)
        val vikramSamvat = if (date.month >= 4) date.year + 57 else date.year + 56

        // Sunrise & Sunset for Ujjain, India (23.18°N, 75.78°E, IST +5:30)
        val (sunriseMins, sunsetMins) = computeSunTimesMinutes(dayOfYear)
        val daylight = (sunsetMins - sunriseMins).coerceAtLeast(600)
        val segment = daylight / 8
        val solarNoon = (sunriseMins + sunsetMins) / 2

        val brahmaRange = "${formatMinutes(sunriseMins - 96)} – ${formatMinutes(sunriseMins - 48)}"
        val abhijitRange = "${formatMinutes(solarNoon - 24)} – ${formatMinutes(solarNoon + 24)}"
        val vijayaStart = sunriseMins + (daylight * 10 / 15)
        val vijayaRange = "${formatMinutes(vijayaStart)} – ${formatMinutes(vijayaStart + 48)}"

        val rahuStart = sunriseMins + rahuSlotByWeekday[dayOfWeek] * segment
        val rahuRange = "${formatMinutes(rahuStart)} – ${formatMinutes(rahuStart + segment)}"

        val yamaStart = sunriseMins + yamagandaSlotByWeekday[dayOfWeek] * segment
        val yamaRange = "${formatMinutes(yamaStart)} – ${formatMinutes(yamaStart + segment)}"

        val amritStart = sunriseMins + amritSlotByWeekday[dayOfWeek] * segment
        val amritRange = "${formatMinutes(amritStart)} – ${formatMinutes(amritStart + 72)}"

        val (vratEn, vratHi) = detectSpecialVrat(tithiWithinPaksha, isShukla, dayOfWeek)

        val muhurats = listOf(
            MuhuratSlot(
                nameEn = "Brahma Muhurat",
                nameHi = "ब्रह्म मुहूर्त",
                timeRange = brahmaRange,
                isAuspicious = true,
                noteEn = "Best for meditation, mantra japa & study",
                noteHi = "ध्यान, मंत्र जप एवं अध्ययन हेतु सर्वोत्तम"
            ),
            MuhuratSlot(
                nameEn = "Abhijit Muhurat",
                nameHi = "अभिजित मुहूर्त",
                timeRange = abhijitRange,
                isAuspicious = true,
                noteEn = "Prime Shubh Muhurat for starting auspicious tasks",
                noteHi = "शुभ कार्यों के आरंभ हेतु सर्वश्रेष्ठ मुहूर्त"
            ),
            MuhuratSlot(
                nameEn = "Amrit Kaal",
                nameHi = "अमृत काल",
                timeRange = amritRange,
                isAuspicious = true,
                noteEn = "Highly favorable for puja, travel & new ventures",
                noteHi = "पूजा, यात्रा एवं नए संकल्प हेतु अत्यंत शुभ"
            ),
            MuhuratSlot(
                nameEn = "Vijaya Muhurat",
                nameHi = "विजय मुहूर्त",
                timeRange = vijayaRange,
                isAuspicious = true,
                noteEn = "Auspicious for victory, agreements & resolutions",
                noteHi = "विजय, निर्णय एवं महत्वपूर्ण कार्यसिद्धि हेतु शुभ"
            ),
            MuhuratSlot(
                nameEn = "Rahu Kaal",
                nameHi = "राहु काल",
                timeRange = rahuRange,
                isAuspicious = false,
                noteEn = "Avoid starting brand-new auspicious rituals",
                noteHi = "नवीन शुभ कार्य प्रारंभ करने से बचें"
            ),
            MuhuratSlot(
                nameEn = "Yamaganda",
                nameHi = "यमगण्ड",
                timeRange = yamaRange,
                isAuspicious = false,
                noteEn = "Prefer routine duties over major beginnings",
                noteHi = "नियमित कार्यों हेतु उपयुक्त, नए आरंभ टालें"
            )
        )

        return DailyPanchang(
            date = date,
            vikramSamvat = vikramSamvat,
            vaarEn = vaarEnList[dayOfWeek],
            vaarHi = vaarHiList[dayOfWeek],
            rulingDeityEn = deityEnList[dayOfWeek],
            rulingDeityHi = deityHiList[dayOfWeek],
            masaEn = masaEnList[masaIdx],
            masaHi = masaHiList[masaIdx],
            pakshaEn = pakshaEn,
            pakshaHi = pakshaHi,
            tithiNumber = tithiWithinPaksha,
            tithiEn = tithiEn,
            tithiHi = tithiHi,
            nakshatraEn = nakshatraEnList[nakshatraIdx],
            nakshatraHi = nakshatraHiList[nakshatraIdx],
            yogaEn = yogaEnList[yogaIdx],
            yogaHi = yogaHiList[yogaIdx],
            karanaEn = karanaEnList[karanaIdx],
            karanaHi = karanaHiList[karanaIdx],
            sunrise = formatMinutes(sunriseMins),
            sunset = formatMinutes(sunsetMins),
            abhijitMuhurat = abhijitRange,
            brahmaMuhurat = brahmaRange,
            amritKaal = amritRange,
            rahuKaal = rahuRange,
            specialVratEn = vratEn,
            specialVratHi = vratHi,
            muhurats = muhurats
        )
    }

    fun getMonthCalendar(year: Int, month: Int): List<DailyPanchang> {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, month - 1)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        val maxDay = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        return (1..maxDay).map { day ->
            calculate(CalendarDate(year, month, day))
        }
    }

    fun firstDayOfWeekOffset(year: Int, month: Int): Int {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, month - 1)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        return cal.get(Calendar.DAY_OF_WEEK) - 1 // 0 = Sun..6 = Sat
    }

    fun monthName(month: Int, isHindi: Boolean): String {
        val en = listOf(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        )
        val hi = listOf(
            "जनवरी", "फ़रवरी", "मार्च", "अप्रैल", "मई", "जून",
            "जुलाई", "अगस्त", "सितंबर", "अक्टूबर", "नवंबर", "दिसंबर"
        )
        val idx = (month - 1).coerceIn(0, 11)
        return if (isHindi) hi[idx] else en[idx]
    }

    private fun detectSpecialVrat(tithi: Int, isShukla: Boolean, dayOfWeek: Int): Pair<String?, String?> {
        return when {
            tithi == 11 -> "Ekadashi Vrat" to "एकादशी व्रत"
            tithi == 13 -> "Pradosh Vrat" to "प्रदोष व्रत"
            tithi == 15 && isShukla -> "Purnima (Full Moon)" to "पूर्णिमा"
            tithi == 15 && !isShukla -> "Amavasya (New Moon)" to "अमावस्या"
            tithi == 4 && !isShukla -> "Sankashti Chaturthi" to "संकष्टी चतुर्थी"
            tithi == 4 && isShukla -> "Vinayaka Chaturthi" to "विनायक चतुर्थी"
            tithi == 8 && isShukla -> "Masik Durgashtami" to "मासिक दुर्गाष्टमी"
            tithi == 14 && !isShukla -> "Masik Shivaratri" to "मासिक शिवरात्रि"
            dayOfWeek == 1 -> "Somvar Shiv Puja" to "सोमवार शिव पूजन"
            dayOfWeek == 2 -> "Mangalvar Hanuman Puja" to "मंगलवार हनुमान पूजन"
            else -> null to null
        }
    }

    private fun computeSunTimesMinutes(dayOfYear: Int): Pair<Int, Int> {
        val latRad = toRad(23.18) // Ujjain, India
        val decl = toRad(23.44) * sin(toRad((360.0 / 365.0) * (dayOfYear - 81)))
        val cosH = (-tan(latRad) * tan(decl)).coerceIn(-0.95, 0.95)
        val halfDayHours = (acos(cosH) * 180.0 / PI) / 15.0
        val solarNoonMinutes = 12 * 60 + 27 // IST offset for Ujjain longitude
        val halfDayMinutes = (halfDayHours * 60).toInt()
        return (solarNoonMinutes - halfDayMinutes) to (solarNoonMinutes + halfDayMinutes)
    }

    private fun formatMinutes(totalMinutes: Int): String {
        val normalized = ((totalMinutes % 1440) + 1440) % 1440
        val hour24 = normalized / 60
        val min = normalized % 60
        val period = if (hour24 >= 12) "PM" else "AM"
        val hour12 = when {
            hour24 == 0 -> 12
            hour24 > 12 -> hour24 - 12
            else -> hour24
        }
        return String.format("%02d:%02d %s", hour12, min, period)
    }

    private fun julianDay(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = y / 100
        val b = 2 - a + (a / 4)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    private fun normalizeDeg(angle: Double): Double {
        var res = angle % 360.0
        if (res < 0) res += 360.0
        return res
    }

    private fun toRad(deg: Double): Double = deg * PI / 180.0
}
