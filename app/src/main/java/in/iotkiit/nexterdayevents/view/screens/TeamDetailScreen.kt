package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.Green
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.Red
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.Yellow
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.team.TeamIdClipboard
import `in`.iotkiit.nexterdayevents.view.components.team.TeamMemberCard
import `in`.iotkiit.nexterdayevents.view.util.PaymentStatus
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun TeamDetailScreen(
    navController: NavController,
    eventId: String,
    teamId: String,
    teamViewModel: TeamViewModel = hiltViewModel(),
    eventViewModel: EventsFetchViewModel = hiltViewModel()
) {

    Log.d("TeamDetailScreen", "Received teamId: $teamId")

    val teamState = teamViewModel.getTeamState.collectAsState().value
    val leaveTeamState = teamViewModel.leaveTeamState.collectAsState().value
    val eventById = eventViewModel.eventById.collectAsState().value
    val isRefreshing = teamViewModel.isRefreshing.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    val context = LocalContext.current

    val isRemovingMember = remember { mutableStateOf(false) }
    val isSelfLeaving = remember { mutableStateOf(false) }

    LaunchedEffect(eventId) {
        eventViewModel.getEventById(eventId)
    }


    BackHandler {
        navController.navigate("${Screen.EventDetail.route}/${eventId}") {
            popUpTo("${Screen.EventDetail.route}/$eventId") {
                inclusive = true
            }
        }
    }

    LaunchedEffect(leaveTeamState) {
        when (leaveTeamState) {
            is UiState.Success -> {
                if (isSelfLeaving.value) {
                    // Case 1 & 2: If leader or participant leaves
                    navController.navigate("${Screen.EventDetail.route}/$eventId") {
                        popUpTo("${Screen.EventDetail.route}/$eventId") {
                            inclusive = true
                        }

                    }
                    Toast.makeText(context, "Team Left Successfully", Toast.LENGTH_SHORT).show()
                } else if (isRemovingMember.value) {
                    // Case 3: If leader removes participant
                    Toast.makeText(context, "Participant Removed Successfully", Toast.LENGTH_SHORT)
                        .show()
                    // Refresh team data
                    teamViewModel.getTeam(teamId)
                    isRemovingMember.value = false
                }
            }

            is UiState.Failed -> {
                Toast.makeText(
                    context,
                    "Action Failed: ${leaveTeamState.message}",
                    Toast.LENGTH_SHORT
                ).show()
                isRemovingMember.value = false
                isSelfLeaving.value = false
            }

            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopBar(
                title = "View Team",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate("${Screen.EventDetail.route}/${eventId}") {
                            popUpTo("${Screen.EventDetail.route}/$eventId") {
                                inclusive = true
                            }
                        }
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
            )
        },
    ) { innerPadding ->

        when (teamState) {
            is UiState.Idle -> {
                teamViewModel.getTeam(teamId)
            }

            is UiState.Loading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    LottieAnimation(
                        composition = loadingLottie,
                        modifier = Modifier.size(160.dp),
                        contentScale = ContentScale.Fit,
                        iterations = LottieConstants.IterateForever,
                        speed = 1.5f
                    )
                }
            }

            is UiState.Success -> {

                SwipeRefresh(
                    state = rememberSwipeRefreshState(isRefreshing),
                    onRefresh = { teamViewModel.getTeam(teamId) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        item {
                            val teamName =
                                remember { mutableStateOf(teamState.data.data?.name ?: "No Team") }

                            Log.d("TeamDetailScreen", "Fetched team name: ${teamName.value}")
                            Card(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Gray,
                                    contentColor = Color.White
                                )
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.Start,
                                    verticalArrangement = Arrangement.Center,
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text(
                                        text = teamName.value,
                                        fontSize = 25.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        fontFamily = metropolisFamily,
                                        color = Color.White,
                                        modifier = Modifier.padding(bottom = 16.dp)
                                    )

                                    TeamIdClipboard(teamId = teamId)
                                }
                            }
                            val isLeader =
                                (eventById as? UiState.Success)?.data?.data?.isLeader == true
                            Text(
                                text = "Members",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                fontFamily = metropolisFamily,
                                color = Color.White,
                                modifier = Modifier.padding(
                                    top = 16.dp,
                                    bottom = 12.dp
                                )
                            )

                            TeamMemberCard(
                                name = teamState.data.data?.leader!!.leaderDetail.firstname + " " + teamState.data.data.leader.leaderDetail.lastname,
                                email = teamState.data.data.leader.leaderDetail.personalEmail,
                                isLeader = false,
                                color = Purple.copy(0.5f)
                            )
                            teamState.data.data.members.let { members ->
                                members.sortedBy { it.createdAt }.forEach { member ->
                                    TeamMemberCard(
                                        name = member.participant.detail.firstname + " " + member.participant.detail.lastname,
                                        email = member.participant.detail.personalEmail,
                                        isLeader = isLeader,
                                        onRemoveMember = {
                                            isRemovingMember.value = true
                                            isSelfLeaving.value = false
                                            teamViewModel.leaveTeam(
                                                teamId = teamId,
                                                memberId = member.participantId
                                            )
                                        }
                                    )
                                }
                            }
                            val isPaid = (eventById as? UiState.Success)?.data?.data?.paid == true
                            val paymentStatus = teamState.data.data.paymentStatus
                            Log.d("TeamDetailScreen", "Fetched payment status: $paymentStatus")
                            Log.d("TeamDetailScreen", "Fetched paid status: $isPaid")
                            Log.d("TeamDetailScreen", "Fetched isLeader status: $isLeader")

                            val onClick = {
                                if (paymentStatus == PaymentStatus.UNPAID) {
                                    navController.navigate("${Screen.PaymentScreen.route}/$eventId/$teamId") {
                                    }
                                }
                            }

                            val buttonText =
                                if (paymentStatus == PaymentStatus.UNPAID) "Payment Due"
                                else if (paymentStatus == PaymentStatus.UNDER_VERIFICATION) "Under Verification"
                                else "Registered Successful"
                            val color =
                                if (paymentStatus == PaymentStatus.UNPAID) Green
                                else if (paymentStatus == PaymentStatus.UNDER_VERIFICATION) Yellow
                                else Gray
                            val enabled = paymentStatus == PaymentStatus.UNPAID

                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (isLeader && isPaid) {
                                    PrimaryButton(
                                        modifier = Modifier.padding(8.dp),
                                        text = buttonText,
                                        onClick = onClick,
                                        colors = ButtonColors(
                                            containerColor = color,
                                            contentColor = White,
                                            disabledContainerColor = color,
                                            disabledContentColor = White
                                        ),
                                        shape = RoundedCornerShape(8.dp),
                                        enabled = enabled
                                    )
                                    PrimaryButton(
                                        modifier = Modifier
                                            .padding(8.dp),
                                        text = "Leave Team",
                                        onClick = {
                                            isSelfLeaving.value = true
                                            isRemovingMember.value = false
                                            teamViewModel.leaveTeam(teamId = teamId)
                                        },
                                        colors = ButtonColors(
                                            containerColor = Color.Red.copy(0.5f),
                                            contentColor = White,
                                            disabledContainerColor = Color.Transparent,
                                            disabledContentColor = Red
                                        ),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                } else {
                                    PrimaryButton(
                                        modifier = Modifier
                                            .padding(8.dp),
                                        text = "Leave Team",
                                        onClick = {
                                            isSelfLeaving.value = true
                                            isRemovingMember.value = false
                                            teamViewModel.leaveTeam(teamId = teamId)
                                        },
                                        colors = ButtonColors(
                                            containerColor = Color.Red.copy(0.5f),
                                            contentColor = White,
                                            disabledContainerColor = Color.Transparent,
                                            disabledContentColor = Red
                                        ),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            is UiState.Failed -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black)
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Failed to show details: ${teamState.message}",
                        fontFamily = metropolisFamily
                    )
                }
            }

            else -> {}
        }
    }
}