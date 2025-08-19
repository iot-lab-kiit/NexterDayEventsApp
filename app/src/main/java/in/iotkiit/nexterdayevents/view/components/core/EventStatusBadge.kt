package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.util.EventStatus
import `in`.iotkiit.nexterdayevents.view.util.getEventStatus

@Composable
fun EventStatusBadge(
    fromDateTime: String,
    toDateTime: String,
    modifier: Modifier = Modifier
) {
    val status = getEventStatus(fromDateTime, toDateTime)
    val (statusText, backgroundColor) = when (status) {
        EventStatus.LIVE -> "Live" to Color(0xFF4CAF50) // Green
        EventStatus.ENDED -> "Ended" to Color(0xFFE57373) // Red
        EventStatus.UPCOMING -> "Upcoming" to Color(0xFF2196F3) // Blue
    }

    Text(
        text = statusText,
        modifier = modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp),
        fontFamily = metropolisFamily,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        color = White
    )
}