package `in`.iotkiit.nexterdayevents.view.util

import android.util.Log
import java.text.SimpleDateFormat
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale
import java.util.TimeZone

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

    // In DateTimeUtil.kt
    fun isDeadlinePassed(deadline: String): Boolean {
        return try {
            val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
            formatter.timeZone = TimeZone.getTimeZone("UTC") // Important: Set UTC timezone

            val deadlineDate = formatter.parse(deadline)
            val currentDate = Date()

            Log.d("DeadlineCheck", "Deadline: $deadline")
            Log.d("DeadlineCheck", "Parsed deadline: $deadlineDate")
            Log.d("DeadlineCheck", "Current date: $currentDate")
            Log.d("DeadlineCheck", "Is passed: ${deadlineDate?.before(currentDate)}")

            deadlineDate?.before(currentDate) ?: false
        } catch (e: Exception) {
            Log.e("DeadlineCheck", "Error parsing deadline: $deadline", e)
            false // Default to allowing registration if parsing fails
        }
    }


}
