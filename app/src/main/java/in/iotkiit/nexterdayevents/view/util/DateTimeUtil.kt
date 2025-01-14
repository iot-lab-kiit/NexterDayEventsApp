package `in`.iotkiit.nexterdayevents.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateTimeUtil {
    fun formatDayOfWeek(isoDateTime: String): String {
        return try {
            val instant = Instant.parse(isoDateTime)
            val zoneId = ZoneId.systemDefault()
            val formatter = DateTimeFormatter.ofPattern("EEE", Locale.getDefault())
                .withZone(zoneId)
            formatter.format(instant)
        } catch (e: Exception) {
            "---"
        }
    }

    fun formatDayOfMonth(isoDateTime: String): String {
        return try {
            val instant = Instant.parse(isoDateTime)
            val zoneId = ZoneId.systemDefault()
            val formatter = DateTimeFormatter.ofPattern("dd", Locale.getDefault())
                .withZone(zoneId)
            formatter.format(instant)
        } catch (e: Exception) {
            "--"
        }
    }

    fun formatMonth(isoDateTime: String): String {
        return try {
            val instant = Instant.parse(isoDateTime)
            val zoneId = ZoneId.systemDefault()
            val formatter = DateTimeFormatter.ofPattern("MMM", Locale.getDefault())
                .withZone(zoneId)
            formatter.format(instant)
        } catch (e: Exception) {
            "---"
        }
    }

    fun formatDate(isoDateTime: String): String {
        return try {
            val instant = Instant.parse(isoDateTime)
            val zoneId = ZoneId.systemDefault()
            val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.getDefault())
                .withZone(zoneId)
            formatter.format(instant)
        } catch (e: Exception) {
            "---"
        }
    }

    fun formatTime(isoDateTime: String): String {
        return try {
            val instant = Instant.parse(isoDateTime)
            val zoneId = ZoneId.systemDefault()
            val formatter = DateTimeFormatter.ofPattern("h:mm a", Locale.getDefault())
                .withZone(zoneId)
            formatter.format(instant)
        } catch (e: Exception) {
            "---"
        }
    }

}