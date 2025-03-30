package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.IosShare
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.detail.EventDetailLoading
import `in`.iotkiit.nexterdayevents.view.components.detail.TicketPrice
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil
import `in`.iotkiit.nexterdayevents.view.util.LinkHandler
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod
import `in`.iotkiit.nexterdayevents.view.util.shareEvent
import `in`.iotkiit.nexterdayevents.view.util.toCurrencyStringWithRupee
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.ParticipantViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel
import kotlinx.coroutines.launch


@Composable
fun EventDetailScreen(
    eventId: String,
    navController: NavController,
    modifier: Modifier = Modifier,
    teamViewModel: TeamViewModel = hiltViewModel(),
    eventsFetchViewModel: EventsFetchViewModel = hiltViewModel(),
    participantViewModel: ParticipantViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    val view = LocalView.current
    val participantState by participantViewModel.getProfileState.collectAsState()
    val name = when (val state = participantState) {
        is UiState.Success -> {
            val detail = state.data.data?.detail
            "${detail?.firstname ?: "Unknown"} ${detail?.lastname ?: "User"}"
        }

        else -> "Unknown User"
    }
    val joinEventState = eventsFetchViewModel.joinEventState.collectAsState().value

    val eventState = eventsFetchViewModel.eventById.collectAsState().value
    val teamIdState = teamViewModel.getTeamIdState.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val noInternetLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.internet_error_anim))

    LaunchedEffect(joinEventState) {
        when (joinEventState) {

            is UiState.Success -> {
                Toast.makeText(context, "Event Joined", Toast.LENGTH_SHORT).show()
            }

            is UiState.Failed -> {
                Log.d("Join Event Log", joinEventState.message)
                if (joinEventState.message == "participant details not found") {
                    navController.currentBackStackEntry?.savedStateHandle?.set(
                        "returnDestination", Screen.EventDetail.route
                    )
                    navController.navigate(Screen.ParticipantForm.route)
                    Toast.makeText(context, "Enter Participant Details", Toast.LENGTH_SHORT).show()
                } else Toast.makeText(context, joinEventState.message, Toast.LENGTH_SHORT).show()
            }

            else -> {}
        }
    }

    val teamId = (teamIdState as? UiState.Success)?.data?.data?.teamId

    when (eventState) {
        is UiState.Idle -> {
            eventsFetchViewModel.getEventById(eventId)
        }

        is UiState.Success -> {
            val event = (eventState as? UiState.Success)?.data?.data
            if (event == null) return
            teamViewModel.getTeamId(eventId)


            Scaffold(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),

                topBar = {
                    TopBar(
                        modifier = modifier, navigationIcon = {
                            IconButton(onClick = { navController.popBackStack() }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = null
                                )
                            }
                        }, actions = {
                            val isFavorite = remember { mutableStateOf(event!!.isFavorite) }
                            val scope = rememberCoroutineScope()
                            IconButton(onClick = {
                                isFavorite.value = !isFavorite.value
                                scope.launch {
                                    try {
                                        if (isFavorite.value) {
                                            eventsFetchViewModel.favoriteEvent(eventId)
                                        } else {
                                            eventsFetchViewModel.unfavoriteEvent(eventId)
                                        }
                                    } catch (e: Exception) {
                                        // Revert on failure
                                        isFavorite.value = !isFavorite.value
                                        // Handle error (show snackbar, etc.)
                                    }
                                }
                            }) {
                                Icon(
                                    imageVector = if (isFavorite.value) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                    contentDescription = if (isFavorite.value) "Unfavorite" else "Favorite"
                                )
                            }
                            IconButton(onClick = {
                                val event = eventState.data.data!!
                                val society = event.society
                                val shareText = """
                                🌟 Event Name: ${event.name}
                                🏛 Organized by: ${society.name}
                                📧 Contact Email: ${event.emails.joinToString(", ")}
                                📞 Phone: ${event.phoneNumbers.joinToString(", ")}
                                🗓 Event Date: 
                                ⌚ From: ${DateTimeUtil.getFormattedDate(event.from)} at ${
                                    DateTimeUtil.getFormattedTime(
                                        event.from
                                    )
                                } 
                                ⌚ To: ${DateTimeUtil.getFormattedDate(event.to)} at ${
                                    DateTimeUtil.getFormattedTime(
                                        event.to
                                    )
                                }
                                ⏳ Registration Deadline: ${
                                    DateTimeUtil.getFormattedDeadlineWithTime(
                                        event.deadline
                                    )
                                }
                                💰 Price: ${if (event.paid) "₹${event.price}" else "Free"}
                                 """.trimIndent()

                                val shareImageUrl = event.images.firstOrNull()?.url

                                if (shareImageUrl != null) {
                                    shareEvent(context, shareText, shareImageUrl)
                                } else {
                                    Toast.makeText(
                                        context, "No image available to share!", Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }) {
                                Icon(
                                    imageVector = Icons.Default.IosShare,
                                    contentDescription = "Share"
                                )
                            }

                        }, title = event!!.name
                    )
                },
                bottomBar = {
                    when {
                        // Team Event
                        event.maxTeamSize > 1 -> {
                            if (teamId == null) {   // Not in a team
                                Row {
                                    val ticketPriceText =
                                        if (event.price == 0.0) "Free" else event.price.toCurrencyStringWithRupee()
                                    TicketPrice(
                                        price = ticketPriceText,
                                        companionText = "Ticket Price"
                                    )
                                    PrimaryButton(
                                        text = "Create Team",
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonColors(
                                            containerColor = Purple,
                                            contentColor = White,
                                            disabledContainerColor = Color.Gray,
                                            disabledContentColor = White
                                        ),
                                        onClick = {
                                            navController.navigate("${Screen.CreateTeam.route}/$eventId/${event.maxTeamSize}/${event.paid}")

                                        })
                                    PrimaryButton(
                                        text = "join Team",
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonColors(
                                            containerColor = Purple,
                                            contentColor = White,
                                            disabledContainerColor = Color.Gray,
                                            disabledContentColor = White
                                        ),
                                        onClick = {
                                            navController.navigate(
                                                Screen.JoinTeam.route  + "/${event.paid}"
                                            )
                                        })
                                }
                            } else {
                                BottomRegistrationBar(
                                    price = event.price,
                                    status = event.joined,
                                    onRegisterClick = {
                                        navController.navigate(
                                            Screen.TeamDetails.route + "/$teamId"+"/${event.isLeader}"
                                        )
                                    })
                            }
                        }
                        // Solo Event
                        else -> {
                            if (event.paid) {
                                // Paid event - redirect to website
                                BottomRegistrationBar(
                                    price = event.price,
                                    status = event.joined,
                                    onRegisterClick = {
                                        event.registrationUrl?.let { url ->
                                            LinkHandler().handleAction(
                                                LinkMethod.WEBSITE, url, context, view
                                            )
                                        }
                                        eventsFetchViewModel.joinEvent(eventId, name)
                                    }
                                )
                            } else {
                                // Free event
                                BottomRegistrationBar(
                                    price = 0.0,
                                    status = event.joined,
                                    onRegisterClick = {
                                        LinkHandler().performHapticFeedback(view)
                                        eventsFetchViewModel.joinEvent(eventId, name)
                                    }
                                )
                            }
                        }
                    }

                }) { innerPadding ->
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
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DarkBlack),
            ) {
                EventDetailLoading(
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        is UiState.Failed -> {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                LottieAnimation(
                    composition = noInternetLottie,
                    modifier = Modifier.size(180.dp),
                    contentScale = ContentScale.Fit,
                    iterations = LottieConstants.IterateForever
                )
                Text(
                    text = eventState.message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        else -> {}
    }
}