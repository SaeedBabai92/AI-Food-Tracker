package com.saeed.aifoodtracker.ui

import com.saeed.aifoodtracker.data.entity.FoodEntry
import java.util.Locale

internal fun dailySummary(entries: List<FoodEntry>): String {
    if (entries.isEmpty()) return "Tälle päivälle ei ole ruokamerkintöjä."
    return String.format(
        Locale.forLanguageTag("fi-FI"),
        "Tänään yhteensä %.1f g proteiinia, %.1f g hiilihydraatteja, %.1f g rasvaa ja %d kcal.",
        entries.sumOf { it.protein.toDouble() },
        entries.sumOf { it.carbs.toDouble() },
        entries.sumOf { it.fat.toDouble() },
        entries.sumOf { it.kcal.toLong() }
    )
}
