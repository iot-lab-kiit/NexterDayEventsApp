package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.IosShare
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
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.detail.EventDetailLoading
import `in`.iotkiit.nexterdayevents.view.components.detail.EventRegistrationBottomBarControl
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil
import `in`.iotkiit.nexterdayevents.view.util.LinkHandler
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod
import `in`.iotkiit.nexterdayevents.view.util.shareEvent
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel
import kotlinx.coroutines.launch


@Composable
fun EventDetailScreen(
    eventId: String,
    navController: NavController,
    modifier: Modifier = Modifier,
    teamViewModel: TeamViewModel = hiltViewModel(),
    eventsFetchViewModel: EventsFetchViewModel = hiltViewModel(),
) {
    val context = LocalContext.current

    val view = LocalView.current
    val joinEventState = eventsFetchViewModel.joinEventState.collectAsState().value
    val eventState = eventsFetchViewModel.eventById.collectAsState().value
    val teamIdState = teamViewModel.getTeamIdState.collectAsState().value
    val getTeamState = teamViewModel.getTeamState.collectAsState().value

    val user = remember { FirebaseAuth.getInstance().currentUser }
    val displayName = user?.displayName ?: "User"

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val noInternetLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.internet_error_anim))

    when(teamIdState){
        is UiState.Idle -> {
            teamViewModel.getTeamId(eventId)
        }
        else -> {}
    }

    LaunchedEffect(teamIdState) {
        when (teamIdState) {
            is UiState.Success -> {
                val teamId = (teamIdState as UiState.Success).data.data?.teamId
                if (teamId != null) {
                    teamViewModel.getTeam(teamId)
                }
            }
            else -> {}
        }
    }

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

    when (eventState) {
        is UiState.Idle -> {
            eventsFetchViewModel.getEventById(eventId)
        }

        is UiState.Success -> {
            val event = (eventState as? UiState.Success)?.data?.data ?: return

            // Only show the fully loaded UI when all required data is available
            if (teamIdState is UiState.Success &&
                (getTeamState is UiState.Success || teamIdState.data.data?.teamId == null)) {

                val teamId = (teamIdState as? UiState.Success)?.data?.data?.teamId
                val isLeader = event.isLeader
                val paymentStatus = (getTeamState as? UiState.Success)?.data?.data?.paymentStatus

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

                            }, title = event.name
                        )
                    },
                    bottomBar = {
                        EventRegistrationBottomBarControl(
                            teamId = teamId,
                            event = event,
                            isLeader = isLeader == true,
                            paymentStatus = paymentStatus,
                            onCreateTeamClick = {
                                navController.navigate("${Screen.CreateTeam.route}/$eventId/${event.maxTeamSize}/${event.paid}")
                            },
                            onJoinTeamClick = {
                                navController.navigate("${Screen.JoinTeam.route}/$eventId")
                            },
                            onViewTeamClick = { teamId, isLeader ->
                                LinkHandler().performHapticFeedback(view)
                                navController.navigate("${Screen.TeamDetail.route}/$eventId/$teamId/$isLeader")
                            },
                            onRegisterEventClick = {
                                LinkHandler().performHapticFeedback(view)
                                eventsFetchViewModel.joinEvent(eventId, displayName)
                            },
                            onPaymentClick = { teamId ->
                                navController.navigate("${Screen.PaymentScreen.route}/$eventId/$teamId")
                            }
                        )
                    }) { innerPadding ->
                    Surface(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        EventDetailBody(event = event)
                    }
                }
            } else {
                // Show loading state until all required data is loaded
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