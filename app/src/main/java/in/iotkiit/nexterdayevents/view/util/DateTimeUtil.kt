package `in`.iotkiit.nexterdayevents.view.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateTimeUtil {
    private val zoneId = ZoneId.systemDefault()

    // Format: "14 Dec 2024"
    fun formatDate(isoDateTime: String): String {
        val instant = Instant.parse(isoDateTime)
        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)
            .withZone(zoneId)
        return formatter.format(instant)
    }

    // Format: "6:00 PM"
    fun formatTime(isoDateTime: String): String {
        val instant = Instant.parse(isoDateTime)
        val formatter = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH)
            .withZone(zoneId)
        return formatter.format(instant)
    }

    // Format: "Sat"
    fun formatDayOfWeek(isoDateTime: String): String {
        val instant = Instant.parse(isoDateTime)
        val formatter = DateTimeFormatter.ofPattern("EEE", Locale.ENGLISH)
            .withZone(zoneId)
        return formatter.format(instant)
    }

    // Format: "14"
    fun formatDayOfMonth(isoDateTime: String): String {
        val instant = Instant.parse(isoDateTime)
        val formatter = DateTimeFormatter.ofPattern("dd", Locale.ENGLISH)
            .withZone(zoneId)
        return formatter.format(instant)
    }

    // Format: "Dec"
    fun formatMonth(isoDateTime: String): String {
        val instant = Instant.parse(isoDateTime)
        val formatter = DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH)
            .withZone(zoneId)
        return formatter.format(instant)
    }
}