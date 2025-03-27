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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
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
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.view.components.team.TeamMemberItem
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun CreateTeamScreen(
    navController: NavController,
    eventId: String,
    TeamViewModel: TeamViewModel = hiltViewModel(),
    EventFetchViewModel: EventsFetchViewModel = hiltViewModel()
) {
    val teamMembers = remember { mutableStateOf(mutableListOf("")) }
    var teamName by remember { mutableStateOf("") }

    val context = LocalContext.current
    val eventState = EventFetchViewModel.eventById.collectAsState().value
    val maxTeamSize = remember(eventState){
        when (eventState){
            is UiState.Success ->{
                (eventState as UiState.Success).data.data!!.maxTeamSize
            }
            else -> Int.MAX_VALUE
        }
    }
    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val createTeamState by TeamViewModel.createTeamState.collectAsState()

    LaunchedEffect(createTeamState) {
        when (createTeamState) {
            is UiState.Success -> {
                Toast.makeText(context, "Team created successfully!", Toast.LENGTH_SHORT).show()
                // TODO: Navigate logic
                navController.navigate(Screen.EventDetail.route)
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
                    if(teamMembers.value.size < (maxTeamSize - 1)){
                        val currentMembers = teamMembers.value.toMutableList()
                        currentMembers.add("")
                        teamMembers.value = currentMembers
                    }else {
                        Toast.makeText(
                            context,
                            "Maximum team size reached ($maxTeamSize members)",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier.padding(bottom = 128.dp),
                containerColor = Purple,
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add Member",
                    tint = if (teamMembers.value.size < maxTeamSize) Color.White else Color.DarkGray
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

                        CustomTextField(
                            value = teamName,
                            onValueChange = { teamName = it },
                            label = "Team Name",
                            trailingIcon = null,
                            readOnly = false,
                            keyboardOptions = KeyboardOptions.Default,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp)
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
                                .padding(vertical = 8.dp),
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f)
                        )

                        Text(
                            text = "Team Members",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }

                items(teamMembers.value) { email ->
                    TeamMemberItem(
                        email = email,
                        onEmailChange = { newEmail ->
                            val currentMembers = teamMembers.value.toMutableList()
                            val index = currentMembers.indexOf(email)
                            if (index != -1) {
                                currentMembers[index] = newEmail
                                teamMembers.value = currentMembers
                            }
                        },
                        onDelete = {
                            val currentMembers = teamMembers.value.toMutableList()
                            if (currentMembers.size > 1) {
                                currentMembers.remove(email)
                                teamMembers.value = currentMembers
                            } else {
                                Toast.makeText(
                                    context,
                                    "At least one team member is required",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            if (createTeamState is UiState.Loading) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    LottieAnimation(
                        composition = loadingLottie,
                        modifier = Modifier.size(180.dp),
                        contentScale = ContentScale.Fit,
                        iterations = LottieConstants.IterateForever
                    )
                }
            } else {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 64.dp)
                ) {
                    PrimaryButton(
                        onClick = {
                            if (teamName.isBlank()) {
                                Toast.makeText(
                                    context,
                                    "Please enter a team name",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            val validEmails = teamMembers.value.filter { it.isNotBlank() }
                            if (eventId.isNotBlank()) {
                                TeamViewModel.createTeam(
                                    name = teamName,
                                    invitedMember = validEmails,
                                    id = eventId
                                )
                            } else {
                                Toast.makeText(context, "Event ID is missing", Toast.LENGTH_SHORT)
                                    .show()
                            }
                        },
                        text = "Submit",
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple,
                            contentColor = Color.White,
                            disabledContainerColor = Color.Gray,
                            disabledContentColor = Color.Black
                        ),
                        modifier = Modifier
                            .fillMaxWidth(0.75f)
                    )
                }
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