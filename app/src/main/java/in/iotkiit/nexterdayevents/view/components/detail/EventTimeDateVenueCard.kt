package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.model.EventDetail
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil

@Preview(showBackground = true)
@Composable
private fun EventTimeDateVenueCardPreview() {
    EventTimeDateVenueCard(
        date = "14 Dec 2024",
        time = "6:00 PM",
        venue = "Auditorium Hall"
    )
}

// Original component that accepts simple string parameters
@Composable
fun EventTimeDateVenueCard(
    date: String,
    time: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isSystemInDarkTheme()) Gray else MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth()
            ) {
                Icon(
                    modifier = Modifier.padding(4.dp),
                    imageVector = Icons.Outlined.Event,
                    contentDescription = null
                )
                Text(
                    text = date,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(8.dp)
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
                    text = time,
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

            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(4.dp)
            ) {
                Icon(
                    modifier = Modifier.padding(8.dp),
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null
                )
                Text(
                    text = venue,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}



// Extension function to create the card directly from EventDetail
//@Composable
//fun EventTimeDateVenueCard(
//    eventDetail: EventDetail,
//    modifier: Modifier = Modifier
//) {
//    EventTimeDateVenueCard(
//        date = DateTimeUtil.formatDate(eventDetail.from),
//        time = DateTimeUtil.formatTime(eventDetail.from),
//        venue = eventDetail.venue.name,
//        modifier = modifier
//    )
//}