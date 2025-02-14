package `in`.iotkiit.nexterdayevents.view.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateTimeUtil {
    private val zoneId = ZoneId.of("Asia/Kolkata")

    // Generalized formatter to get any date-time component
    fun formatDateTime(isoDateTime: String, pattern: String): String {
        val instant = Instant.parse(isoDateTime)
        val formatter = DateTimeFormatter.ofPattern(pattern, Locale.ENGLISH)
            .withZone(zoneId)
        return formatter.format(instant)
    }

    // Specific utility functions for common use cases

    // "18"
    fun getDayOfMonth(isoDateTime: String): String =
        formatDateTime(isoDateTime, "dd")

    // "Jan"
    fun getMonthAbbreviation(isoDateTime: String): String =
        formatDateTime(isoDateTime, "MMM")

    // "2025"
    fun getYear(isoDateTime: String): String =
        formatDateTime(isoDateTime, "yyyy")

    // "Sun"
    fun getDayOfWeekAbbreviation(isoDateTime: String): String =
        formatDateTime(isoDateTime, "EEE")

    // Additional helpers for common formats

    // "14 Dec 2024"
    fun getFormattedDate(isoDateTime: String): String =
        formatDateTime(isoDateTime, "dd MMM yyyy")

    // "6:00 PM"
    fun getFormattedTime(isoDateTime: String): String =
        formatDateTime(isoDateTime, "h:mm a")

    // "Sun, 3 Jan, 2025"
    fun getFormattedDeadline(isoDateTime: String): String =
        formatDateTime(isoDateTime, "EEE, d MMM, yyyy")

    // "20 Jan, 2025 at 11:59 PM"
    fun getFormattedDeadlineWithTime(isoDateTime: String): String =
        formatDateTime(isoDateTime, "d MMM, yyyy 'at' h:mm a")


}
