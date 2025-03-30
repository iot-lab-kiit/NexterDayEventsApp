package `in`.iotkiit.nexterdayevents.view.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.data.model.CustomResponse
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.data.model.GetTeamResponse
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.view.components.team.TeamMemberItem
import `in`.iotkiit.nexterdayevents.view.util.LinkHandler
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun CreateTeamScreen(
    navController: NavController,
    eventId: String,
    teamViewModel: TeamViewModel = hiltViewModel(),
    eventFetchViewModel: EventsFetchViewModel = hiltViewModel(),
    maxTeamSize: Int,
    paid : Boolean
) {
    val view = LocalView.current
    val teamMembers = remember { mutableStateOf(mutableListOf<String>()) }
    var teamName by remember { mutableStateOf("") }
    val context = LocalContext.current
    LaunchedEffect(eventId) {
        eventFetchViewModel.getEventById(eventId)
    }
    val eventState = eventFetchViewModel.eventById.collectAsState().value
    val isLeader = when (eventState) {
        is UiState.Success -> eventState.data.data?.isLeader ?: false
        else -> false
    }
    val currentTeamSize = 1 + teamMembers.value.size
    val registrationUrl = when(eventState){
        is UiState.Success -> eventState.data.data?.registrationUrl
        else -> ""
    }
    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val createTeamState by teamViewModel.createTeamState.collectAsState()
    LaunchedEffect(createTeamState) {
        when (createTeamState) {
            is UiState.Success -> {
                if(paid){
                    registrationUrl?.let { url ->
                        LinkHandler().handleAction(
                            LinkMethod.WEBSITE, url, context, view
                        )
                    }
                }
                Toast.makeText(context, "Team created successfully!", Toast.LENGTH_SHORT).show()
                val teamId = (createTeamState as UiState.Success<CustomResponse<GetTeamResponse>>).data.data?.id
                if (teamId != null) {
                    navController.navigate(Screen.TeamDetails.route + "/$teamId" + "/$isLeader")
                } else {
                    Toast.makeText(context, "Failed to get team ID", Toast.LENGTH_SHORT).show()
                }
            }
            is UiState.Failed -> {
                Toast.makeText(
                    context,
                    (createTeamState as UiState.Failed).message,
                    Toast.LENGTH_SHORT
                ).show()
            }
            else -> Unit
        }
    }

    Scaffold(
        topBar = {
            TopBar(
                title = "Create Team",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigateUp()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
            )
        },
        floatingActionButtonPosition = FabPosition.End,
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (currentTeamSize < maxTeamSize) {
                        teamMembers.value = teamMembers.value.toMutableList().apply { add("") }
                    } else {
                        Toast.makeText(
                            context,
                            "Team is full ($maxTeamSize members including you)",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.padding(bottom = 128.dp),
                containerColor = if (currentTeamSize < maxTeamSize) Purple else Color.LightGray
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add Member",
                    tint = if (teamMembers.value.size < maxTeamSize) Color.White else Color.Gray
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 144.dp)
            ) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "My Team",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        CustomTextField(
                            value = teamName,
                            onValueChange = { teamName = it },
                            label = "Team Name",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            keyboardOptions = KeyboardOptions(
                                capitalization = KeyboardCapitalization.Words,  // Capitalize each word
                                keyboardType = KeyboardType.Text,               // Text input
                                imeAction = ImeAction.Done                      // Done action
                            )
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            ClickableTextWithNavigation(
                                text = "Already have a team? Join instead",
                                navController = navController,
                                destination = Screen.JoinTeam.route,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )
                        }

                        Divider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        )

                        Text(
                            text = "Members: $currentTeamSize/$maxTeamSize",
                            color = when {
                                currentTeamSize >= maxTeamSize -> MaterialTheme.colorScheme.error
                                else -> MaterialTheme.colorScheme.onSurface
                            },
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }

                items(teamMembers.value) { email ->
                    TeamMemberItem(
                        email = email,
                        onEmailChange = { newEmail ->
                            val updated = teamMembers.value.toMutableList().apply {
                                set(indexOf(email), newEmail)
                            }
                            teamMembers.value = updated
                        },
                        onDelete = {
                            val updated = teamMembers.value.toMutableList().apply { remove(email) }
                            teamMembers.value = updated
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // Loading overlay (outside LazyColumn)
            if (createTeamState is UiState.Loading) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    LottieAnimation(
                        composition = loadingLottie,
                        modifier = Modifier.size(180.dp),
                        iterations = LottieConstants.IterateForever
                    )
                }
            }

            // Submit button (outside LazyColumn)
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 64.dp)
            ) {
                PrimaryButton(
                    onClick = {
                        when {
                            teamName.isBlank() -> {
                                Toast.makeText(context, "Please enter team name", Toast.LENGTH_SHORT).show()
                            }
                            teamMembers.value.any { it.isBlank() } -> {
                                Toast.makeText(context, "All emails must be valid", Toast.LENGTH_SHORT).show()
                            }
                            else -> {
                                teamViewModel.createTeam(
                                    name = teamName,
                                    invitedMember = teamMembers.value.filter { it.isNotBlank() },
                                    id = eventId
                                )
                            }
                        }
                    },
                    text = "Submit",
                    modifier = Modifier.fillMaxWidth(0.75f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = `in`.iotkiit.nexterdayevents.ui.theme.Purple,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }
    }
}

    @Composable
    fun ClickableTextWithNavigation(
        text: String,
        navController: NavController,
        destination: String,
        modifier: Modifier = Modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = Purple,
                fontWeight = FontWeight.Medium
            ),
            modifier = modifier.clickable {
                navController.navigate(destination)
            },
        )
    }