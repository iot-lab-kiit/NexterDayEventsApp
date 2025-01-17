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
import androidx.compose.material.icons.outlined.HourglassBottom
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.DarkGray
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

//                EventTabExample()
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
                    backgroundColor = DarkGray,
                    label = "Organizer",
                    descriptions = listOf(event.society.name.orEmpty())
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
                        backgroundColor = DarkGray,
                        label = "Website",
                        descriptions = listOf(url),
                        contactMethod = LinkMethod.WEBSITE
                    )
                }
            }


            // Email
            item {

                Spacer(modifier = Modifier.height(12.dp))

                EventDescriptionCard(
                    icon = Icons.Outlined.AlternateEmail,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(16.dp),
                    backgroundColor = DarkGray,
                    label = "Email",
                    descriptions = event.emails,
                    contactMethod = LinkMethod.EMAIL
                )
            }

            // Call
            item {
                Spacer(modifier = Modifier.height(12.dp))
                EventDescriptionCard(
                    icon = Icons.Outlined.Phone,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(16.dp),
                    backgroundColor = DarkGray,
                    label = "Call us",
                    descriptions = event.phoneNumbers,
                    contactMethod = LinkMethod.PHONE
                )
            }

            // Deadline
            item {
                Spacer(modifier = Modifier.height(12.dp))
                EventDescriptionCard(
                    icon = Icons.Outlined.HourglassBottom,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(16.dp),
                    backgroundColor = DarkGray,
                    label = "Deadline",
                    descriptions = listOf(DateTimeUtil.getFormattedDeadlineWithTime(event.deadline)),
                )
            }


            // Guidelines
            if (event.guidelines.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(40.dp))
                    Header(
                        text = "Guidelines",
                        modifier = Modifier.padding(end = 16.dp, top = 16.dp)
                    )
                }
                items(event.guidelines.size) { index ->
                    TextBody("${index + 1}. ${event.guidelines[index]}")
                }
            }
        }
    }
}
