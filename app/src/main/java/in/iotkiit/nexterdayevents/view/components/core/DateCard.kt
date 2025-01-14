package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.EventDetail
import `in`.iotkiit.nexterdayevents.data.model.Society
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil

@Preview
@Composable
private fun DateCardPreview() {
    DateCard(
        dayOfWeek = "Sat",
        dayOfMonth = "14",
        month = "May",
    )
}

// Main DateCard component
@Composable
fun DateCard(
    dayOfWeek: String,
    dayOfMonth: String,
    month: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .border(
                width = 1.dp,
                color = Gray,
                shape = RoundedCornerShape(10.dp)
            )
            .clip(RoundedCornerShape(10.dp))
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = dayOfWeek,
                fontFamily = metropolisFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                modifier = Modifier
                    .background(color = Gray)
                    .padding(horizontal = 12.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = dayOfMonth,
                fontFamily = metropolisFamily,
                color = White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
            )

            Text(
                text = month,
                fontFamily = metropolisFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                color = LightGray,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}

// Extension function for Event class
@Composable
fun DateCard(
    event: Event,
    modifier: Modifier = Modifier
) {
    DateCard(
        dayOfWeek = DateTimeUtil.formatDayOfWeek(event.from),
        dayOfMonth = DateTimeUtil.formatDayOfMonth(event.from),
        month = DateTimeUtil.formatMonth(event.from),
        modifier = modifier
    )
}

// Extension function for EventDetail class
@Composable
fun DateCard(
    eventDetail: EventDetail,
    modifier: Modifier = Modifier
) {
    DateCard(
        dayOfWeek = DateTimeUtil.formatDayOfWeek(eventDetail.from?:""),
        dayOfMonth = DateTimeUtil.formatDayOfMonth(eventDetail.from?:""),
        month = DateTimeUtil.formatMonth(eventDetail.from?:""),
        modifier = modifier
    )
}

//// Updated preview with sample data
//@Preview
//@Composable
//private fun DateCardWithEventPreview() {
//    val sampleEvent = Event(
//        id = "1",
//        paid = true,
//        name = "Sample Event",
//        societyId = "1",
//        about = "Sample event",
//        websiteUrl = null,
//        emails = emptyList(),
//        guidelines = emptyList(),
//        phoneNumbers = emptyList(),
//        registrationUrl = null,
//        price = 0.0,
//        from = "2024-05-14T10:00:00Z",
//        to = "2024-05-14T12:00:00Z",
//        participationCount = 0,
//        createdAt = "",
//        updatedAt = "",
//        society = Society(
//            id = "1",
//            name = "Test Society",
//            email = "test@example.com",
//            phoneNumber = "1234567890",
//            websiteUrl = null,
//            createdAt = "",
//            updatedAt = ""
//        ),
//        details = emptyList(),
//        images = emptyList()
//    )
//
//    DateCard(event = sampleEvent)
//}