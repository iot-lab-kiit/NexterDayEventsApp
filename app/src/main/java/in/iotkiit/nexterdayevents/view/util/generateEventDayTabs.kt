package `in`.iotkiit.nexterdayevents.view.util

import `in`.iotkiit.nexterdayevents.data.model.Event
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun Event.generateEventDayTabs(): List<String> {
    val startInstant = Instant.parse(this.from)
    val endInstant = Instant.parse(this.to)
    val startDate = startInstant.atZone(ZoneId.systemDefault()).toLocalDate()
    val endDate = endInstant.atZone(ZoneId.systemDefault()).toLocalDate()

    return if (startDate == endDate) {
        // Single day event - no tabs
        emptyList()
    } else {
        // Multi-day event - create tab for each day
        var currentDate = startDate
        val tabs = mutableListOf<String>()

        while (currentDate < endDate) {
            tabs.add(currentDate.format(DateTimeFormatter.ofPattern("dd MMM")))
            currentDate = currentDate.plusDays(1)
        }
        tabs
    }
}