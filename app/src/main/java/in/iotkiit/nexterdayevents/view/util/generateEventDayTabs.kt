package `in`.iotkiit.nexterdayevents.view.util

import `in`.iotkiit.nexterdayevents.data.model.Event
import java.time.Instant
import java.time.ZoneId

fun Event.generateEventDayTabs(): List<String> {
    val startInstant = Instant.parse(this.from)
    val endInstant = Instant.parse(this.to)
    val startDate = startInstant.atZone(ZoneId.systemDefault()).toLocalDate()
    val endDate = endInstant.atZone(ZoneId.systemDefault()).toLocalDate()

    return if (startDate == endDate) {
        // Single day event - no tabs
        emptyList()
    } else {
        // Multi-day event - create tabs only for days with data
        var currentDate = startDate
        val tabs = mutableListOf<String>()

        while (currentDate <= endDate) {
            val currentDateString = currentDate.toString() // Format as yyyy-MM-dd
            // Check if there is data for this day in the event details
            val hasDataForDay = details.any { it.from?.startsWith(currentDateString) == true }

            if (hasDataForDay) {
                // Use DateTimeUtil to format the tab label as "dd MMM"
                val formattedDate = DateTimeUtil.formatDateTime(
                    currentDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toString(),
                    "dd MMM"
                )
                tabs.add(formattedDate)
            }
            currentDate = currentDate.plusDays(1)
        }
        tabs
    }
}
