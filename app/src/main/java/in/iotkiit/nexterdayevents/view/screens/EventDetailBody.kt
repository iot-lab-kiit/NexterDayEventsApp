package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AlternateEmail
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerImage
import `in`.iotkiit.nexterdayevents.view.components.detail.EventDescriptionCard
import `in`.iotkiit.nexterdayevents.view.components.detail.EventTab
import `in`.iotkiit.nexterdayevents.view.components.detail.EventTimeDateVenueCard
import `in`.iotkiit.nexterdayevents.view.components.detail.TextBody
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod

@Composable
fun EventDetailBody(
    event: Event,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .padding(horizontal = 16.dp)
            .fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Event Poster
            event.images.firstOrNull()?.url?.let { imageUrl ->
                item {
                    ShimmerImage(
                        imageUrl,
                        modifier = Modifier
                            .padding(bottom = 4.dp, start = 4.dp, end = 4.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .fillMaxSize()
                    )
                }
            }

            // Event Name
            item {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = event.name,
                    style = MaterialTheme.typography.displayMedium,
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 4.dp)
                )
            }

            // Event Time, Date, Venue
            item {
                Spacer(modifier = Modifier.height(20.dp))
                EventTimeDateVenueCard(
                    event = event,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // About the Event
            item {
                Spacer(modifier = Modifier.height(20.dp))
                Header(
                    text = "About the Event",
                    modifier = Modifier.padding(end = 16.dp, top = 16.dp)
                )
                TextBody(event.about)
            }

            item {

                EventTab(
                    event = event,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // More Details
            item {
                Spacer(modifier = Modifier.height(40.dp))
                Header(
                    text = "More Details",
                    modifier = Modifier.padding(end = 16.dp, top = 16.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                EventDescriptionCard(
                    icon = Icons.Outlined.Badge,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(16.dp),
                    backgroundColor = Gray,
                    label = "Organizer",
                    descriptions = listOf(event.society.name)
                )
            }

            // Email
            val emailList = event.emails
            if (!emailList.isNullOrEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    EventDescriptionCard(
                        icon = Icons.Outlined.AlternateEmail,
                        iconColor = LightGray,
                        shape = RoundedCornerShape(16.dp),
                        backgroundColor = Gray,
                        label = "Email",
                        descriptions = emailList,
                        linkMethod = LinkMethod.EMAIL
                    )
                }
            }

            // Call
            val phoneList = event.phoneNumbers
            if (!phoneList.isNullOrEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(12.dp))
                    EventDescriptionCard(
                        icon = Icons.Outlined.Phone,
                        iconColor = LightGray,
                        shape = RoundedCornerShape(16.dp),
                        backgroundColor = Gray,
                        label = "Call us",
                        descriptions = phoneList,
                        linkMethod = LinkMethod.PHONE
                    )
                }
            }

            // Deadline
            item {

                Spacer(modifier = Modifier.height(12.dp))

                EventDescriptionCard(
                    icon = Icons.Outlined.Timer,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(16.dp),
                    backgroundColor = Gray,
                    label = "Registration Deadline",
                    descriptions = listOf(DateTimeUtil.getFormattedDeadlineWithTime(event.deadline)),
                )
            }

            // Website
            event.websiteUrl?.takeIf { it.isNotBlank() }?.let { url ->
                item {
                    Spacer(modifier = Modifier.height(12.dp))

                    EventDescriptionCard(
                        icon = Icons.Outlined.Link,
                        iconColor = LightGray,
                        shape = RoundedCornerShape(16.dp),
                        backgroundColor = Gray,
                        label = "Website",
                        descriptions = listOf(url),
                        linkMethod = LinkMethod.WEBSITE
                    )
                }
            }


            // Guidelines
            val guidelinesList = event.guidelines
            if (!guidelinesList.isNullOrEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(40.dp))
                    Header(
                        text = "Guidelines",
                        modifier = Modifier.padding(end = 16.dp, top = 16.dp)
                    )
                }
                items(guidelinesList.size) { index ->
                    TextBody("${index + 1}. ${guidelinesList[index]}")
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@androidx.compose.runtime.Composable
fun EventDetailBodyPreview() {
    `in`.iotkiit.nexterdayevents.ui.theme.NexterDayEventsTheme {
        EventDetailBody(event = `in`.iotkiit.nexterdayevents.view.util.MockData.mockEvent)
    }
}

