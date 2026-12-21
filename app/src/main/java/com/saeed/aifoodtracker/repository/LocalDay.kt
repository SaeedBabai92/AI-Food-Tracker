package com.saeed.aifoodtracker.repository

import java.util.Calendar
import java.util.TimeZone

internal data class LocalDay(val start: Long, val endExclusive: Long)

internal fun localDay(timestamp: Long, zone: TimeZone = TimeZone.getDefault()): LocalDay {
    val calendar = Calendar.getInstance(zone).apply {
        timeInMillis = timestamp
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    val start = calendar.timeInMillis
    // A local day can be shorter or longer than 24 hours.
    calendar.add(Calendar.DAY_OF_MONTH, 1)
    calendar.set(Calendar.HOUR_OF_DAY, 0)
    return LocalDay(start, calendar.timeInMillis)
}
