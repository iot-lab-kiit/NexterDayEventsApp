package `in`.iotkiit.nexterdayevents.view.components.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.DateCard

@Composable
fun EventCard(
    modifier: Modifier = Modifier,
    eventName: String,
    eventDate: String,
    societyName: String,
    bookMark: Boolean,
    societyImage: Int,
    venue: String,
    onClick: () -> Unit = {},
    onBookmarkClick: (Boolean) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable { onClick() }
    ) {
        EventImage(societyImage)
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            EventDetailsOverlay(eventName, eventDate, societyName, venue)
            BookmarkButton(bookMark, onBookmarkClick)
        }
    }
}

@Composable
fun EventImage(imageRes: Int) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = "Event Image",
        contentScale = ContentScale.Inside,
        modifier = Modifier.fillMaxSize().aspectRatio(1f)
    )
}

@Composable
fun BookmarkButton(bookMark: Boolean, onBookmarkClick: (Boolean) -> Unit) {
    IconButton(
        onClick = { onBookmarkClick(!bookMark) },
        modifier = Modifier
            .padding(8.dp)
            .size(30.dp)
    ) {
        Icon(
            imageVector = if (bookMark) {
                Icons.Filled.Favorite
            } else Icons.Outlined.FavoriteBorder,
            contentDescription = if (bookMark) "Unbookmark" else "Bookmark",

            tint = if (bookMark) Color.Red else Color.White,
            modifier = Modifier.size(36.dp)
        )
    }
}

@Composable
fun EventDetailsOverlay(
    eventName: String,
    eventDate: String,
    societyName: String,
    venue: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        DateCard(
            dayOfWeek = eventDate.split(", ")[0],
            dayOfMonth = eventDate.split(", ")[1].split(" ")[0],
            month = eventDate.split(", ")[1].split(" ")[1]
        )
        Column(
            modifier = Modifier.padding(start = 12.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = eventName,
                fontFamily = metropolisFamily,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = venue,
                fontFamily = metropolisFamily,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                color = LightGray,
            )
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
