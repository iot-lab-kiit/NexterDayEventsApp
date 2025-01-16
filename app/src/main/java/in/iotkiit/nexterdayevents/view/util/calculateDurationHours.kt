package `in`.iotkiit.nexterdayevents.view.util

import `in`.iotkiit.nexterdayevents.data.model.Event
import java.time.Instant
import java.time.ZoneId
import java.time.temporal.ChronoUnit

fun Event.calculateEventHours(): Int {

    // Iterate through each day's details and calculate the total hours
    return this.details.sumOf { dayDetail ->
        val startInstant = Instant.parse(dayDetail.from)
        val endInstant = Instant.parse(dayDetail.to)

        // Calculate hours for the current day
        ChronoUnit.HOURS.between(
            startInstant.atZone(ZoneId.systemDefault()),
            endInstant.atZone(ZoneId.systemDefault())
        ).toInt()
    }
}
