package `in`.iotkiit.nexterdayevents.view.screens

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.IosShare
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.detail.EventDescriptionCard
import `in`.iotkiit.nexterdayevents.view.components.detail.TextBody
import `in`.iotkiit.nexterdayevents.view.components.detail.VenueCard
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
                                IconButton(onClick = { }) {
                                    Icon(
                                        imageVector = Icons.Default.FavoriteBorder,
                                        contentDescription = "Favourite"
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
                                if(event.paid)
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
                Image(
                    painter = rememberImagePainter(data = imageUrl),
                    contentDescription = "Event Poster",
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 4.dp, start = 4.dp, end = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .align(Alignment.CenterHorizontally),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = event.name,
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Display event time and venue
            EventDescriptionCard(
                icon = Icons.Outlined.Schedule,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Time",
                description = "${event.from} - ${event.to}"
            )

            EventDescriptionCard(
                icon = Icons.Outlined.Place,
                iconColor = LightGray,
                shape = RoundedCornerShape(12.dp),
                backgroundColor = Gray,
                label = "Venue",
                description = event.details.firstOrNull()?.venue?.name ?: "Unknown"
            )

            Spacer(modifier = Modifier.height(48.dp))

            Header(
                text = "About the event",
                modifier = Modifier
            )

            TextBody(event.about)

            Spacer(modifier = Modifier.height(24.dp))

            event.emails.forEach { email ->
                EventDescriptionCard(
                    icon = Icons.Outlined.Email,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Email",
                    description = email
                )
            }

            event.phoneNumbers.forEach { phoneNumber ->
                EventDescriptionCard(
                    icon = Icons.Outlined.Phone,
                    iconColor = LightGray,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Gray,
                    label = "Phone",
                    description = phoneNumber
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Header("Venue")

            event.details.firstOrNull()?.venue?.let { venue ->
                VenueCard(
                    modifier = Modifier.padding(top = 16.dp),
                    venue = venue.name,
                    mapUrl = venue.mapUrl
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Header("Guidelines")

            event.guidelines.forEach { guideline ->
                TextBody(guideline)
            }
        }
    }
}