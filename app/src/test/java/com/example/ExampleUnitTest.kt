package com.example

import com.example.data.content.DeityCatalog
import com.example.data.content.RamayanData
import com.example.data.content.RamayanPlanOption
import com.example.data.content.SundarkandData
import com.example.domain.panchang.CalendarDate
import com.example.domain.panchang.HinduPanchangEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun allDeitiesHaveCompleteDevotionalContent() {
        assertTrue(DeityCatalog.majorDeities.size >= 9)
        assertTrue(DeityCatalog.regionalDeities.size >= 8)
        DeityCatalog.allDeities.forEach { deity ->
            assertTrue("${deity.id} chalisa should have verses", deity.chalisa.verses.isNotEmpty())
            assertTrue("${deity.id} aarti should have verses", deity.aarti.verses.isNotEmpty())
            assertTrue("${deity.id} should have daily mantras", deity.mantras.isNotEmpty())
            deity.mantras.forEach { mantra ->
                assertTrue("${mantra.id} should list effects", mantra.effectsEn.isNotEmpty() && mantra.effectsHi.isNotEmpty())
            }
        }
    }

    @Test
    fun panchangEngineCalculatesValidDailyAndMonthlyData() {
        val sampleDate = CalendarDate(2026, 12, 8)
        val panchang = HinduPanchangEngine.calculate(sampleDate)
        assertEquals(2083, panchang.vikramSamvat)
        assertTrue(panchang.tithiNumber in 1..15)
        assertTrue(panchang.muhurats.any { it.isAuspicious && it.nameEn.contains("Abhijit") })
        assertTrue(panchang.muhurats.any { !it.isAuspicious && it.nameEn.contains("Rahu") })

        val decemberDays = HinduPanchangEngine.getMonthCalendar(2026, 12)
        assertEquals(31, decemberDays.size)
    }

    @Test
    fun ramayanReadingPlansAndSundarkandGuideAreComplete() {
        assertEquals(8, RamayanData.getSchedule(RamayanPlanOption.ONE_DAY).size)
        assertEquals(9, RamayanData.getSchedule(RamayanPlanOption.NINE_DAYS).size)
        assertEquals(30, RamayanData.getSchedule(RamayanPlanOption.THIRTY_DAYS).size)

        assertTrue(SundarkandData.pujaSamagriHi.size >= 6)
        assertTrue(SundarkandData.pujaSteps.size >= 6)
        assertTrue(SundarkandData.readingRules.size >= 4)
        assertTrue(SundarkandData.sundarkandText.verses.size >= 25)
    }
}
