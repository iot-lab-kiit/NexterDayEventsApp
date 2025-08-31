package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import `in`.iotkiit.nexterdayevents.ui.theme.DarkGray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun EventCard(
    modifier: Modifier = Modifier,
    eventName: String?,
    eventStartDate: String?,
    eventEndDate: String?,
    societyName: String?,
    imageUrl: String,
    venue: String?,
    onClick: () -> Unit = {},
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(color = DarkGray)
            .clickable { onClick() }
    ) {

        Box {
            EventImage(imageUrl)

            // Status badge
            if (eventStartDate != null && eventEndDate != null) {
                EventStatusBadge(
                    fromDateTime = eventStartDate,
                    toDateTime = eventEndDate,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {

            eventStartDate?.let { date ->
                DateCard(
                    isoDateTime = date,
                    modifier = Modifier.padding(16.dp)
                )
            }
            Column(
                modifier = Modifier,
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
                        fontWeight = FontWeight.SemiBold,
                        color = White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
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