package com.saeed.aifoodtracker

import com.saeed.aifoodtracker.data.entity.FoodEntry
import com.saeed.aifoodtracker.repository.localDay
import com.saeed.aifoodtracker.ui.dailySummary
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId
import java.util.TimeZone

class DailySummaryTest {
    private val zone = ZoneId.of("Europe/Helsinki")

    @Test
    fun includesLocalMidnightAndStopsBeforeTheNextOne() {
        val date = LocalDate.of(2026, 12, 31)
        val start = date.atStartOfDay(zone).toInstant().toEpochMilli()
        val end = date.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
        val tz = TimeZone.getTimeZone(zone)
        assertEquals(start, localDay(start, tz).start)
        assertEquals(start, localDay(end - 1, tz).start)
        assertEquals(end, localDay(end - 1, tz).endExclusive)
        assertEquals(end, localDay(end, tz).start)
    }

    @Test
    fun handlesBothClockChanges() {
        for ((date, hours) in listOf(
            LocalDate.of(2026, 3, 29) to 23L,
            LocalDate.of(2026, 10, 25) to 25L
        )) {
            val noon = date.atTime(12, 0).atZone(zone).toInstant().toEpochMilli()
            val day = localDay(noon, TimeZone.getTimeZone(zone))
            assertEquals(hours * 3_600_000, day.endExclusive - day.start)
        }
    }

    @Test
    fun reportsAnEmptyDay() {
        assertEquals("Tälle päivälle ei ole ruokamerkintöjä.", dailySummary(emptyList()))
    }

    @Test
    fun addsFractionalGramsBeforeRounding() {
        val food = FoodEntry(name = "A", amount = 100f, unit = "g", prep = null,
            protein = 10.25f, carbs = 5f, fat = 2f, kcal = 79, date = 0L)
        assertEquals(
            "Tänään yhteensä 20,5 g proteiinia, 10,0 g hiilihydraatteja, 4,0 g rasvaa ja 158 kcal.",
            dailySummary(listOf(food, food.copy(name = "B")))
        )
    }
}
