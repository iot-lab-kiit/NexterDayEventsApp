package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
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
import `in`.iotkiit.nexterdayevents.view.components.core.ReloadCard
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.team.DialogBox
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
    val updateTeamNameState = teamViewModel.updateTeamNameState.collectAsState().value
    val eventById = eventViewModel.eventById.collectAsState().value
    val isRefreshing = teamViewModel.isRefreshing.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    val context = LocalContext.current

    val isRemovingMember = remember { mutableStateOf(false) }
    val isSelfLeaving = remember { mutableStateOf(false) }

    // Dialog state management
    var isDialogBoxOpen by remember { mutableStateOf(false) }
    var dialogTextValue by remember { mutableStateOf("") }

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

    // Handle leave team state
    LaunchedEffect(leaveTeamState) {
        when (leaveTeamState) {
            is UiState.Success -> {
                if (isSelfLeaving.value) {
                    navController.navigate("${Screen.EventDetail.route}/$eventId") {
                        popUpTo("${Screen.EventDetail.route}/$eventId") {
                            inclusive = true
                        }
                    }
                    Toast.makeText(context, "Team Left Successfully", Toast.LENGTH_SHORT).show()
                } else if (isRemovingMember.value) {
                    Toast.makeText(context, "Participant Removed Successfully", Toast.LENGTH_SHORT)
                        .show()
                    teamViewModel.getTeam(teamId)
                    isRemovingMember.value = false
                }
            }

            is UiState.Failed -> {
                Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT).show()
                isRemovingMember.value = false
                isSelfLeaving.value = false
            }

            else -> {}
        }
    }

    // Handle update team name state
    LaunchedEffect(updateTeamNameState) {
        when (updateTeamNameState) {
            is UiState.Success -> {
                Toast.makeText(context, "Team name updated successfully", Toast.LENGTH_SHORT).show()
                // Refresh team data after successful update
                teamViewModel.getTeam(teamId)
                // Reset the update state to prevent repeated execution
                teamViewModel.resetUpdateTeamNameState()
            }

            is UiState.Failed -> {
                Toast.makeText(context, "Failed to update team name", Toast.LENGTH_SHORT).show()
                // Reset the update state
                teamViewModel.resetUpdateTeamNameState()
            }

            else -> {}
        }
    }

    // Show Dialog conditionally
    if (isDialogBoxOpen) {
        DialogBox(
            onDismissRequest = {
                isDialogBoxOpen = false
                dialogTextValue = "" // Clear on dismiss
            },
            onConfirm = { newTeamName ->
                // Only call updateTeamName, don't call getTeam here
                teamViewModel.updateTeamName(newTeamName, teamId)
                isDialogBoxOpen = false
                dialogTextValue = "" // Clear after confirm
            },
            title = "Edit Team Name",
            placeholder = "Enter Team Name",
            confirmText = "Save",
            dismissText = "Cancel",
            textValue = dialogTextValue,
            onTextValueChange = { dialogTextValue = it },
            validator = { it.isNotBlank() }
        )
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
        bottomBar = {
            // Only show bottom bar when teamState is Success
            if (teamState is UiState.Success) {
                val isLeader = (eventById as? UiState.Success)?.data?.data?.isLeader ?: false
                val isPaid = (eventById as? UiState.Success)?.data?.data?.paid ?: false
                val paymentStatus = teamState.data?.data?.paymentStatus

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Black)
                        .safeContentPadding()
                        .padding(bottom = 8.dp)
                ) {
                    // Show payment button only if leader and event is paid
                    if (isLeader && isPaid && paymentStatus != null) {
                        val buttonText = when (paymentStatus) {
                            PaymentStatus.UNPAID -> "Payment Due"
                            PaymentStatus.UNDER_VERIFICATION -> "Under Verification"
                            else -> "Registered Successful"
                        }
                        val color = when (paymentStatus) {
                            PaymentStatus.UNPAID -> Green
                            PaymentStatus.UNDER_VERIFICATION -> Yellow
                            else -> Gray
                        }
                        val enabled = paymentStatus == PaymentStatus.UNPAID

                        PrimaryButton(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp),
                            text = buttonText,
                            onClick = {
                                if (paymentStatus == PaymentStatus.UNPAID) {
                                    navController.navigate("${Screen.PaymentScreen.route}/$eventId/$teamId")
                                }
                            },
                            colors = ButtonColors(
                                containerColor = color,
                                contentColor = White,
                                disabledContainerColor = color,
                                disabledContentColor = White
                            ),
                            shape = RoundedCornerShape(8.dp),
                            enabled = enabled
                        )
                    }

                    // Leave Team button - always visible
                    PrimaryButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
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
                val teamData = teamState.data?.data

                if (teamData == null) {
                    ReloadCard(
                        modifier = Modifier.background(Color.Black)
                    ) {
                        eventViewModel.getEventById(eventId)
                        teamViewModel.getTeam(teamId)
                    }
                    return@Scaffold
                }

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
                        contentPadding = PaddingValues(vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Team Info Card
                        item {
                            val isLeader = (eventById as? UiState.Success)?.data?.data?.isLeader ?: false

                            Card(
                                modifier = Modifier
                                    .padding(horizontal = 16.dp)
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
                                    Row(
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = teamData.name ?: "No Team Name",
                                            fontSize = 25.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            fontFamily = metropolisFamily,
                                            color = Color.White
                                        )

                                        // Only show edit button if user is the leader
                                        if (isLeader) {
                                            IconButton(
                                                onClick = {
                                                    dialogTextValue = teamData.name ?: ""
                                                    isDialogBoxOpen = true
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Edit,
                                                    contentDescription = "Edit Team Name",
                                                    tint = Color.White
                                                )
                                            }
                                        }
                                    }
                                    TeamIdClipboard(teamId = teamId)
                                }
                            }
                        }

                        // Members Header
                        item {
                            Text(
                                text = "Members",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                fontFamily = metropolisFamily,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }

                        // Leader Card
                        item {
                            val leaderDetail = teamData.leader?.leaderDetail
                            if (leaderDetail != null) {
                                TeamMemberCard(
                                    name = "${leaderDetail.firstname ?: ""} ${leaderDetail.lastname ?: ""}".trim(),
                                    email = leaderDetail.personalEmail ?: "No Email",
                                    isLeader = false,
                                    color = Purple.copy(0.5f)
                                )
                            }
                        }

                        // Team Members
                        teamData.members?.let { membersList ->
                            items(membersList.sortedBy { it.createdAt }) { member ->
                                val isLeader = (eventById as? UiState.Success)?.data?.data?.isLeader ?: false
                                val memberDetail = member.participant?.detail

                                if (memberDetail != null) {
                                    TeamMemberCard(
                                        name = "${memberDetail.firstname ?: ""} ${memberDetail.lastname ?: ""}".trim(),
                                        email = memberDetail.personalEmail ?: "No Email",
                                        isLeader = isLeader,
                                        onRemoveMember = {
                                            isRemovingMember.value = true
                                            isSelfLeaving.value = false
                                            teamViewModel.leaveTeam(
                                                teamId = teamId,
                                                memberId = member.participantId ?: ""
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            is UiState.Failed -> {
                ReloadCard(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black)
                        .padding(innerPadding)
                ) {
                    eventViewModel.getEventById(eventId)
                    teamViewModel.getTeam(teamId)
                }
            }

            else -> {}
        }
    }
}