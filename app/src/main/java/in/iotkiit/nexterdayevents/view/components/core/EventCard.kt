package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil

@Composable
fun EventCard(
    modifier: Modifier = Modifier,
    eventName: String?,
    eventDate: String?,
    societyName: String?,
    imageUrl: String,
    venue: String?,
    onClick: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable { onClick() }
    ) {
        EventImage(imageUrl)
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            EventDetailsOverlay(eventName, eventDate, societyName, venue)
        }
    }
}

@Composable
fun EventImage(imageUrl: String) {
    ShimmerImage(
        imgUrl = imageUrl,
        modifier = Modifier
            .fillMaxSize()
            .aspectRatio(1f)
    )
}

@Composable
fun EventDetailsOverlay(
    eventName: String?,
    eventDate: String?,
    societyName: String?,
    venue: String?
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        eventDate?.let { date ->
            DateCard(
                dayOfWeek = DateTimeUtil.formatDayOfWeek(date),
                dayOfMonth = DateTimeUtil.formatDayOfMonth(date),
                month = DateTimeUtil.formatMonth(date),
            )
        }
        Column(
            modifier = Modifier.padding(start = 12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            if (eventName != null) {
                Text(
                    text = eventName,
                    fontFamily = metropolisFamily,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            if (venue != null) {
                Text(
                    text = venue,
                    fontFamily = metropolisFamily,
                    fontSize = 14.sp,
                    lineHeight = 18.sp,
                    color = LightGray,
                )
            }
            if (societyName != null) {
                Text(
                    text = "By: $societyName",
                    fontFamily = metropolisFamily,
                    fontSize = 14.sp,
                    color = White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}