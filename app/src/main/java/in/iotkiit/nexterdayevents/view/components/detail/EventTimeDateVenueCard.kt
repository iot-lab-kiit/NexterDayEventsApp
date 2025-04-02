package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil

@Composable
fun EventTimeDateVenueCard(
    event: Event,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Gray,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {

            // Display event date and time
            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(4.dp)
                ) {
                    Icon(
                        modifier = Modifier.padding(8.dp),
                        imageVector = Icons.Outlined.Event,
                        contentDescription = null
                    )

                    // Format the event date and time
                    Text(
                        text = formatEventDateForDisplay(event),
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(0.7f)
                    .alpha(0.4f),
                color = Color.DarkGray,
                thickness = 1.dp
            )

            // Venue information
            val venueName = when {
                event.details.size > 1  -> {
                    "Multiple venues"
                }
                else -> event.details.firstOrNull()?.venue?.name ?: "Online"
            }

            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(4.dp)
            ) {
                Icon(
                    modifier = Modifier.padding(8.dp),
                    imageVector = if (venueName == "Online") {
                        Icons.Outlined.Videocam
                    } else {
                        Icons.Outlined.LocationOn
                    },
                    contentDescription = null
                )
                Text(
                    text = venueName,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(8.dp)
                )
            }

            HorizontalDivider(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(0.7f)
                    .alpha(0.4f),
                color = Color.DarkGray,
                thickness = 1.dp
            )

            // Show event time only for multi-day events (onwards)
            if (event.from != event.to) {
                // Show time for the first day in case of multi-day events
                val eventTime = event.details.firstOrNull()?.from?.let {
                    DateTimeUtil.getFormattedTime(it)
                } ?: "To be declared"

                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(4.dp)
                ) {
                    Icon(
                        modifier = Modifier.padding(8.dp),
                        imageVector = Icons.Outlined.Timer,
                        contentDescription = null
                    )
                    Text(
                        text = "Starts at $eventTime",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(0.7f)
                    .alpha(0.4f),
                color = Color.DarkGray,
                thickness = 1.dp
            )

            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(4.dp)
            ) {
                Icon(
                    modifier = Modifier.padding(8.dp),
                    imageVector = Icons.Outlined.Group,
                    contentDescription = null
                )
                Text(
                    text = if (event.maxTeamSize == 1) "Solo" else "1-${event.maxTeamSize} Members",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(8.dp)
                )
            }

        }
    }
}


// Helper function to format date conditionally
private fun formatEventDateForDisplay(event: Event): String {
    return if (DateTimeUtil.getDayOfMonth(event.from) == DateTimeUtil.getDayOfMonth(event.to) &&
        DateTimeUtil.getMonthAbbreviation(event.from) == DateTimeUtil.getMonthAbbreviation(event.to) &&
        DateTimeUtil.getYear(event.from) == DateTimeUtil.getYear(event.to)) {
        // Single-day event
        "${DateTimeUtil.getDayOfWeekAbbreviation(event.from)}, ${DateTimeUtil.getDayOfMonth(event.from)} ${
            DateTimeUtil.getMonthAbbreviation(event.from)
        }, ${DateTimeUtil.getYear(event.from)}"
    } else {
        // Multi-day event
        "${DateTimeUtil.getDayOfWeekAbbreviation(event.from)}, ${DateTimeUtil.getDayOfMonth(event.from)} ${
            DateTimeUtil.getMonthAbbreviation(event.from)
        }, ${DateTimeUtil.getYear(event.from)} to ${DateTimeUtil.getDayOfWeekAbbreviation(event.to)}, ${DateTimeUtil.getDayOfMonth(event.to)} ${
            DateTimeUtil.getMonthAbbreviation(event.to)
        }, ${DateTimeUtil.getYear(event.to)}"
    }
}
