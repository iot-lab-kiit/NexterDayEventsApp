package `in`.iotkiit.nexterdayevents.view.screens

import android.annotation.SuppressLint
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.IosShare
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerImage
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.detail.EventDescriptionCard
import `in`.iotkiit.nexterdayevents.view.components.detail.EventTab
import `in`.iotkiit.nexterdayevents.view.components.detail.EventTimeDateVenueCard
import `in`.iotkiit.nexterdayevents.view.components.detail.TextBody
import `in`.iotkiit.nexterdayevents.view.components.detail.VenueCard
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel

@SuppressLint("UnrememberedMutableState")
@Composable
fun EventDetailScreen(
    eventId: String,
    navController: NavController,
    modifier: Modifier = Modifier,
    onRegisterClick: ((String?) -> Unit)? = null,
    eventsFetchViewModel: EventsFetchViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    val joinEventState = eventsFetchViewModel.joinEventState.collectAsState().value

    val eventState = eventsFetchViewModel.eventById.collectAsState().value

    when (joinEventState) {

        is UiState.Success -> {
            Toast.makeText(context, "Event Joined", Toast.LENGTH_SHORT).show()
        }

        is UiState.Failed -> {
            //navigate to form screen, as details is not filled
        }

        else -> {}
    }

    when (eventState) {
        is UiState.Idle -> {
            eventsFetchViewModel.getEventById(eventId)
        }

        is UiState.Success -> {
            val event = eventState.data.data
            Scaffold(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),

                topBar = {
                    TopBar(
                        modifier = modifier,
                        navigationIcon = {
                            IconButton(
                                onClick = { navController.popBackStack() }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = null
                                )
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = {
                                    if (event!!.isFavorite) {
                                        eventsFetchViewModel.unfavoriteEvent(eventId)
                                    } else {
                                        eventsFetchViewModel.favoriteEvent(eventId)
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = if (event!!.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                    contentDescription = if (event.isFavorite) "Unfavorite" else "Favorite"
                                )
                            }
                            IconButton(onClick = {
                                // Implement sharing functionality here
                            }) {
                                Icon(
                                    imageVector = Icons.Default.IosShare,
                                    contentDescription = "Share"
                                )
                            }
                        },
                        title = event!!.name
                    )
                },

                bottomBar = {
                    BottomRegistrationBar(
                        price = event!!.price,
                        status = event.joined,
                        onRegisterClick = {
                            if (event.paid)
                                onRegisterClick?.invoke(event.registrationUrl)
                            else {
                                eventsFetchViewModel.joinEvent(eventId)
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Surface(
                    modifier = Modifier.padding(innerPadding)
                ) {
                    if (event != null) {
                        EventDetailBody(event = event)
                    }
                }
            }
        }

        is UiState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is UiState.Failed -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = eventState.message ?: "Something went wrong!",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        else -> {}
    }
}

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

        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
        ) {

            // Display event poster
            event.images.firstOrNull()?.url?.let { imageUrl ->
                ShimmerImage(
                    imageUrl,
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 4.dp, start = 4.dp, end = 4.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .align(Alignment.CenterHorizontally)
                        .fillMaxSize(),
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = event.name,
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp, horizontal = 4.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            EventTimeDateVenueCard(
                event = event,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Header(
                text = "About the event",
                modifier = Modifier
            )

            TextBody(event.about)

            Spacer(modifier = Modifier.height(20.dp))

            if (event.details.groupBy { it.from?.split("T")?.first() }.size > 1) {
                EventTab(
                    event = event,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                // Display all details directly if it's a single day
                val details = event.details
                details.forEach { detail ->
                    // Combine multiple pieces of information into a list of descriptions
                    val descriptions = listOfNotNull(
                        "${DateTimeUtil.getFormattedTime(detail.from.orEmpty())} - ${
                            DateTimeUtil.getFormattedTime(detail.to.orEmpty())
                        }",
                        detail.about.orEmpty()
                    )
                    EventDescriptionCard(
                        icon = Icons.Outlined.Schedule,
                        iconColor = LightGray,
                        shape = RoundedCornerShape(12.dp),
                        backgroundColor = Gray,
                        label = detail.type ?: "Session",
                        descriptions = descriptions // Pass list of descriptions
                    )
                    detail.venue?.let {
                        EventDescriptionCard(
                            icon = Icons.Outlined.Place,
                            iconColor = LightGray,
                            shape = RoundedCornerShape(12.dp),
                            backgroundColor = Gray,
                            label = "Venue",
                            descriptions = listOf(it.name ?: "Unknown Venue") // Single-item list
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Emails and phone numbers
            event.emails.forEach { email ->
                EventDescriptionCard(
                    icon = Icons.Outlined.Email,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Email",
                    descriptions = listOf(email) // Single-item list
                )
            }

            event.phoneNumbers.forEach { phoneNumber ->
                EventDescriptionCard(
                    icon = Icons.Outlined.Phone,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Phone",
                    descriptions = listOf(phoneNumber) // Single-item list
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Venue Information
            event.details.firstOrNull()?.venue?.let { venue ->
                Header("Venue")

                VenueCard(
                    modifier = Modifier.padding(top = 16.dp),
                    venue = venue.name,
                    mapUrl = venue.mapUrl
                )
            }

            EventDescriptionCard(
                icon = Icons.Default.Email, // Replace with your desired icon
                iconColor = Color.Blue,
                shape = MaterialTheme.shapes.medium,
                backgroundColor = Color.LightGray,
                label = "Email Addresses",
                descriptions = listOf(
                    "john.doe@example.com",
                    "jane.smith@example.com",
                    "contact@company.com"
                ),
                modifier = Modifier.padding(16.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Guidelines Section
            Header("Guidelines")

            event.guidelines.forEach { guideline ->
                TextBody(guideline)
            }
        }
    }
}
