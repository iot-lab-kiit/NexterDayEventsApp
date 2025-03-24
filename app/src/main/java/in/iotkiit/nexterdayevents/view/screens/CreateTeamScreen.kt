package `in`.iotkiit.nexterdayevents.view.screens
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun CreateTeamScreen(
    navController: NavController,
    eventId: String? = null,
    viewModel: TeamViewModel = hiltViewModel()
) {
    var nextId by remember { mutableStateOf(0) }
    var teamMembers by remember { mutableStateOf(listOf(Triple(0, "", false))) }
    var teamName by remember { mutableStateOf("") }
    val context = LocalContext.current
    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val createTeamState by viewModel.createTeamState.collectAsState()
    LaunchedEffect(createTeamState) {
        when (createTeamState) {
            is UiState.Success -> {
                Toast.makeText(context, "Team created successfully!", Toast.LENGTH_SHORT).show()
                if (eventId != null) {
                    navController.navigateUp()
                } else {
                    navController.navigate(Screen.EventList.route) {
                        popUpTo(Screen.EventList.route) {
                            inclusive = false
                            saveState = true
                        }
                    }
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
    val returnDestination = navController.previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("returnDestination")
    BackHandler {
        if (returnDestination == Screen.EventDetail.route) {
            navController.navigate(Screen.EventList.route) {
                popUpTo(Screen.EventList.route) {
                    inclusive = false
                    saveState = true
                }
            }
        } else
            navController.navigateUp()
    }

    Scaffold(
        topBar = {
            TopBar(
                title = "Create Team",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = {
                        if (returnDestination == Screen.EventDetail.route) {
                            navController.navigate(Screen.EventList.route) {
                                popUpTo(Screen.EventList.route) {
                                    inclusive = false
                                    saveState = true
                                }
                            }
                        } else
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
                    nextId++
                    teamMembers = teamMembers + Triple(nextId, "", false)
                },
                modifier = Modifier.padding(bottom = 128.dp),
                containerColor = Purple
            ) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Add Member", tint = Color.White)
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

                itemsIndexed(teamMembers) { _, member ->
                    TeamMemberItem(
                        email = member.second,
                        onEmailChange = { newEmail ->
                            teamMembers = teamMembers.map {
                                if (it.first == member.first) Triple(it.first, newEmail, it.third)
                                else it
                            }
                        },
                        onDelete = {
                            if (teamMembers.size > 1) {
                                teamMembers = teamMembers.filter { it.first != member.first }
                            } else {
                                Toast.makeText(context, "At least one team member is required", Toast.LENGTH_SHORT).show()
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
                                Toast.makeText(context, "Please enter a team name", Toast.LENGTH_SHORT).show()
                                return@PrimaryButton
                            }

                            val validEmails = teamMembers
                                .filter { it.second.isNotBlank() }
                                .map { it.second }

                            if (validEmails.isEmpty()) {
                                Toast.makeText(context, "Please add at least one team member", Toast.LENGTH_SHORT).show()
                                return@PrimaryButton
                            }

                            if (eventId != null) {
                                viewModel.createTeam(
                                    name = teamName,
                                    invitedMember = validEmails,
                                    id = eventId
                                )
                            } else {
                                Toast.makeText(context, "Event ID is missing", Toast.LENGTH_SHORT).show()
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
fun TeamMemberItem(
    email: String,
    onEmailChange: (String) -> Unit,
    onDelete: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CustomTextField(
            value = email,
            onValueChange = onEmailChange,
            label = "Email",
            keyboardOptions = KeyboardOptions.Default,
            trailingIcon = null,
            readOnly = false,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 8.dp)
        )
        IconButton(
            onClick = onDelete,
            modifier = Modifier.padding(end = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Delete,
                contentDescription = "Delete",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}