package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil
import `in`.iotkiit.nexterdayevents.view.util.calculateEventDuration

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
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            if (event.calculateEventDuration() == 1) {
                // Single day format
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            modifier = Modifier.padding(4.dp),
                            imageVector = Icons.Outlined.Event,
                            contentDescription = null
                        )
                        Text(
                            text = formatEventDate(event.from),
                            style = MaterialTheme.typography.headlineSmall,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }

                    VerticalDivider(
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .height(MaterialTheme.typography.headlineSmall.fontSize.value.dp)
                            .alpha(0.4f),
                        color = Color.DarkGray,
                        thickness = 1.dp
                    )

                    Text(
                        text = "${DateTimeUtil.getFormattedTime(event.from)} onwards",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            } else {
                // Multi-day format
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    DateRow(
                        dateFrom = formatEventDate(event.from),
                        dateTo = formatEventDate(event.to)
                    )

                    VerticalDivider(
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                            .height(MaterialTheme.typography.headlineSmall.fontSize.value.dp)
                            .alpha(0.4f),
                        color = Color.DarkGray,
                        thickness = 1.dp
                    )

                    Text(
                        text = "${DateTimeUtil.getFormattedTime(event.from)} onwards",
                        style = MaterialTheme.typography.headlineSmall,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            // Venue Section
            HorizontalDivider(
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth(0.7f)
                    .alpha(0.4f),
                color = Color.DarkGray,
                thickness = 1.dp
            )

            val venueName = event.details.firstOrNull()?.venue?.name ?: "Online"
            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(4.dp)
            ) {
                Icon(
                    modifier = Modifier.padding(8.dp),
                    imageVector = if (event.details.firstOrNull()?.venue?.name == null) {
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
        }
    }
}

@Composable
private fun DateRow(
    dateFrom: String,
    dateTo: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(8.dp)
    ) {
        Icon(
            modifier = Modifier.padding(4.dp),
            imageVector = Icons.Outlined.Event,
            tint = LightGray,
            contentDescription = null
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(4.dp)
        ) {
            Text(
                text = dateFrom,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(end = 8.dp)
            )

            Text(
                text = "to",
                style = MaterialTheme.typography.bodySmall,
                color = LightGray,
                modifier = Modifier.padding(end = 8.dp)
            )

            Text(
                text = dateTo,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

private fun formatEventDate(isoDateTime: String): String {
    val dayOfWeek = DateTimeUtil.getDayOfWeekAbbreviation(isoDateTime)
    val dayOfMonth = DateTimeUtil.getDayOfMonth(isoDateTime)
    val month = DateTimeUtil.getMonthAbbreviation(isoDateTime)
    val year = DateTimeUtil.getYear(isoDateTime)
    return "$dayOfWeek, $dayOfMonth $month, $year"
}