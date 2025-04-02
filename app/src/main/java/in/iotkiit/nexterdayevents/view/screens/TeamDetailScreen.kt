package `in`.iotkiit.nexterdayevents.view.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.ButtonColors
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
import androidx.compose.ui.unit.Dp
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
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.Red
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.view.components.team.TeamIdClipboard
import `in`.iotkiit.nexterdayevents.view.components.team.TeamMemberCard
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun TeamDetailScreen(
    navController: NavController,
    eventId: String,
    teamId: String,
    isLeader: Boolean,
    teamViewModel: TeamViewModel = hiltViewModel(),
) {
    val teamState = teamViewModel.getTeamState.collectAsState().value
    val leaveTeamState = teamViewModel.leaveTeamState.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    val context = LocalContext.current

    // Track if we're trying to remove a member or leave the team ourselves
    val isRemovingMember = remember { mutableStateOf(false) }
    val isSelfLeaving = remember { mutableStateOf(false) }

    LaunchedEffect(leaveTeamState) {
        when (leaveTeamState) {
            is UiState.Success -> {
                if (isSelfLeaving.value) {
                    // Case 1 & 2: If leader or participant leaves
                    navController.navigate("${Screen.EventDetail.route}/$eventId"){
                        popUpTo("${Screen.EventDetail.route}/$eventId"){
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
                    modifier = Modifier.size(120.dp),
                    contentScale = ContentScale.Fit,
                    iterations = LottieConstants.IterateForever
                )
            }
        }

        is UiState.Success -> {
            Scaffold(
                topBar = {
                    TopBar(
                        title = "View Team",
                        modifier = Modifier,
                        navigationIcon = {
                            IconButton(onClick = {
                                navController.navigate("${Screen.EventDetail.route}/${eventId}"){
                                    popUpTo("${Screen.EventDetail.route}/$eventId"){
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
                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    item {
                        val teamName =
                            remember { mutableStateOf(teamState.data.data?.name ?: "No Team") }

                        Text(
                            text = "Team Detail",
                            fontFamily = metropolisFamily,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(16.dp)
                        )

                        if (isLeader) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                CustomTextField(
                                    value = teamName.value,
                                    onValueChange = {
                                        teamName.value = it
                                    },
                                    label = "Update Team Name",
                                    keyboardOptions = KeyboardOptions.Default,
                                )
                                PrimaryButton(
                                    text = "Save",
                                    onClick = {
                                        teamViewModel.updateTeamName(
                                            teamId,
                                            teamName.value
                                        )
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonColors(
                                        containerColor = Purple,
                                        contentColor = Color.White,
                                        disabledContainerColor = Color.Gray,
                                        disabledContentColor = Color.White
                                    )
                                )
                            }
                        } else {
                            CustomTextField(
                                value = teamState.data.data?.name ?: "No Team",
                                onValueChange = {},
                                label = "Team Name",
                                keyboardOptions = KeyboardOptions.Default,
                                readOnly = true
                            )
                        }

                        // Add clipboard component to copy team ID
                        TeamIdClipboard(teamId = teamId)
                    }

                    item {
                        Text(
                            text = "Members",
                            fontFamily = metropolisFamily,
                            fontWeight = FontWeight.SemiBold,
                        )

                        teamState.data.data?.members?.let { members ->
                            members.sortedBy { it.createdAt }.forEach { member ->
                                TeamMemberCard(
                                    member = member,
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
                        } ?: run {
                            Text("No members found")
                        }
                    }

                    item {
                        PrimaryButton(
                            modifier = Modifier
                                .border(
                                    Dp.Hairline,
                                    shape = RoundedCornerShape(8.dp),
                                    color = Red
                                )
                                .padding(4.dp),
                            text = "Leave Team",
                            onClick = {
                                isSelfLeaving.value = true
                                isRemovingMember.value = false
                                teamViewModel.leaveTeam(teamId = teamId)
                            },
                            colors = ButtonColors(
                                containerColor = Color.Transparent,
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