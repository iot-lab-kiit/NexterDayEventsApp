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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AlternateEmail
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Place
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
import `in`.iotkiit.nexterdayevents.view.util.calculateEventDuration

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

            // Spacer after poster
            item { Spacer(modifier = Modifier.height(20.dp)) }

            // Event Name
            item {
                Text(
                    text = event.name,
                    style = MaterialTheme.typography.displayMedium,
                    textAlign = TextAlign.Start,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp, horizontal = 4.dp)
                )
            }

            // Spacer after event name
            item { Spacer(modifier = Modifier.height(20.dp)) }

            // Event Time, Date, Venue Card
            item {
                EventTimeDateVenueCard(
                    event = event,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // About the Event Section
            item {

                Spacer(modifier = Modifier.height(20.dp))

                Header(
                    text = "About the Event",
                    modifier = Modifier.padding(
                        end = 16.dp,
                        top = 16.dp,
                    )
                )

                TextBody(event.about)

                Spacer(modifier = Modifier.height(20.dp))
            }

            // Event Tabs or Single Day Details
            if (event.calculateEventDuration() > 1) {
                item {
                    EventTab(
                        event = event,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            } else {
                items(event.details) { detail ->
                    val descriptions = listOfNotNull(
                        "${DateTimeUtil.getFormattedTime(detail.from.orEmpty())} - ${
                            DateTimeUtil.getFormattedTime(detail.to.orEmpty())
                        }",
                        detail.about.orEmpty()
                    )

                    detail.venue?.let {
                        EventDescriptionCard(
                            icon = Icons.Outlined.Place,
                            iconColor = LightGray,
                            shape = RoundedCornerShape(12.dp),
                            backgroundColor = DarkGray,
                            label = "Venue",
                            descriptions = listOf(it.name ?: "Unknown Venue")
                        )
                    }
                }
            }


            item {
                Spacer(modifier = Modifier.height(48.dp))

                Header(
                    text = "Organizer Details",
                    modifier = Modifier.padding(
                        end = 16.dp,
                        top = 16.dp,
                    )
                )
            }

            item {
                EventDescriptionCard(
                    icon = Icons.Outlined.Badge,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = DarkGray,
                    label = "Organizer",
                    descriptions = listOf(event.society.name)
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            // Website
            item {
                EventDescriptionCard(
                    icon = Icons.Outlined.Link,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = DarkGray,
                    label = "Website",
                    descriptions = listOf(event.websiteUrl)
                )

                Spacer(modifier = Modifier.height(12.dp))
            }


            // Email
            item {
                EventDescriptionCard(
                    icon = Icons.Outlined.AlternateEmail,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = DarkGray,
                    label = "Email",
                    descriptions = event.emails
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            item {
                EventDescriptionCard(
                    icon = Icons.Outlined.Phone,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = DarkGray,
                    label = "Call us",
                    descriptions = event.phoneNumbers
                )

            }


            // Guidelines Section
            if (event.guidelines.isNotEmpty()) {
                item {

                    Spacer(modifier = Modifier.height(20.dp))

                    Header(
                        text = "Guidelines",
                        modifier = Modifier.padding(
                            end = 16.dp,
                            top = 16.dp,
                        )
                    )
                }
                items(event.guidelines.size) { index ->
                    TextBody("${index + 1}. ${event.guidelines[index]}")
                }
            }
        }
    }
}
