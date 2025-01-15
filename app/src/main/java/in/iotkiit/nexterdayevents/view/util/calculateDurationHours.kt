package `in`.iotkiit.nexterdayevents.view.util

import `in`.iotkiit.nexterdayevents.data.model.Event
import java.time.Instant
import java.time.ZoneId
import java.time.temporal.ChronoUnit

fun Event.calculateEventHours(): Int {
    val startInstant = Instant.parse(this.from)
    val endInstant = Instant.parse(this.to)

    // Calculate hours between event start and end
    val eventHours = ChronoUnit.HOURS.between(
        startInstant.atZone(ZoneId.systemDefault()),
        endInstant.atZone(ZoneId.systemDefault())
    )

    return eventHours.toInt()
}