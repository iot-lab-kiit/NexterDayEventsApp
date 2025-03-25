package `in`.iotkiit.nexterdayevents.view.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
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
fun JoinTeamScreen(
    navController: NavController,
    viewModel: TeamViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    var teamId by remember { mutableStateOf("") }
    var isSearching by remember { mutableStateOf(false) }
    var foundTeamName by remember { mutableStateOf<String?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val getTeamState by viewModel.getTeamState.collectAsState()
    val joinTeamState by viewModel.joinTeamState.collectAsState()

    LaunchedEffect(joinTeamState) {
        when (joinTeamState) {
            is UiState.Success -> {
                Toast.makeText(context, "Successfully joined the team!", Toast.LENGTH_SHORT).show()
                navController.navigate(Screen.EventList.route) {
                    popUpTo(Screen.EventList.route) {
                        inclusive = false
                        saveState = true
                    }
                }
                viewModel.resetJoinTeamState()
            }

            is UiState.Failed -> {
                Toast.makeText(
                    context,
                    (joinTeamState as UiState.Failed).message,
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.resetJoinTeamState()
            }

            is UiState.Loading -> {
                isSearching = true
            }

            else -> Unit
        }
    }

    LaunchedEffect(getTeamState) {
        when (getTeamState) {
            is UiState.Success -> {
                val response = (getTeamState as UiState.Success).data
                val teamData = response.data
                if (teamData != null) {
                    foundTeamName = teamData.name
                    errorMessage = null
                } else {
                    foundTeamName = null
                    errorMessage = "Team information not available"
                }
                isSearching = false
                viewModel.resetGetTeamState()
            }

            is UiState.Failed -> {
                foundTeamName = null
                errorMessage = (getTeamState as UiState.Failed).message
                isSearching = false
                viewModel.resetGetTeamState()
            }

            is UiState.Loading -> {
                isSearching = true
            }

            else -> Unit
        }
    }

    fun searchTeam(id: String) {
        if (id.isNotBlank()) {
            viewModel.getTeam(id)
        } else {
            errorMessage = "Please enter a Team ID"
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
                title = "Join Team",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Join a Team",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
                )

                Text(
                    text = "Paste the Team ID below to find and join your team.",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                CustomTextField(
                    value = teamId,
                    onValueChange = {
                        teamId = it
                        if (foundTeamName != null || errorMessage != null) {
                            foundTeamName = null
                            errorMessage = null
                        }
                    },
                    label = "Enter Team ID",
                    keyboardOptions = KeyboardOptions.Default,
                    trailingIcon = {
                        IconButton(onClick = {
                            if (teamId.isNotBlank()) {
                                searchTeam(teamId)
                            } else {
                                errorMessage = "Please enter a Team ID"
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Search",
                                tint = Purple
                            )
                        }
                    },
                    readOnly = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )

//                Button(
//                    onClick = {
//                        if (teamId.isNotBlank()) {
//                            searchTeam(teamId)
//                        } else {
//                            errorMessage = "Please enter a Team ID"
//                        }
//                    },
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = Purple,
//                        contentColor = Color.White
//                    ),
//                    modifier = Modifier
//                        .fillMaxWidth(0.5f)
//                        .padding(bottom = 24.dp)
//                ) {
//                    Text("Find Team")
//                }

                if (isSearching) {
                    LottieAnimation(
                        composition = loadingLottie,
                        modifier = Modifier.size(120.dp),
                        contentScale = ContentScale.Fit,
                        iterations = LottieConstants.IterateForever
                    )
                } else if (foundTeamName != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                modifier = Modifier.size(48.dp),
                                shape = MaterialTheme.shapes.medium,
                                color = Purple.copy(alpha = 0.2f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Filled.Group,
                                        contentDescription = "Team",
                                        tint = Purple,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 16.dp)
                            ) {
                                Text(
                                    text = foundTeamName ?: "",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                                Text(
                                    text = "Team ID: $teamId",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    PrimaryButton(
                        onClick = {
                            viewModel.joinTeam(teamId)
                        },
                        text = "Join Team",
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth(0.75f)
                    )
                } else if (errorMessage != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = errorMessage
                                    ?: "Team not found. Check the ID and try again.",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .size(200.dp)
                            .padding(top = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Group,
                            contentDescription = "Team",
                            tint = Purple,
                            modifier = Modifier.size(80.dp)
                        )
                    }

                    Text(
                        text = "Enter a Team ID to get started",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun JoinTeamScreenInitialStatePreview() {
    MaterialTheme {
        JoinTeamScreenPreview(state = "initial")
    }
}

@Preview(showBackground = true)
@Composable
fun JoinTeamScreenFoundTeamPreview() {
    MaterialTheme {
        JoinTeamScreenPreview(state = "found")
    }
}

@Preview(showBackground = true)
@Composable
fun JoinTeamScreenErrorPreview() {
    MaterialTheme {
        JoinTeamScreenPreview(state = "error")
    }
}

@Preview(showBackground = true)
@Composable
fun JoinTeamScreenLoadingPreview() {
    MaterialTheme {
        JoinTeamScreenPreview(state = "loading")
    }
}

@Composable
private fun JoinTeamScreenPreview(state: String) {
    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopBar(
                title = "Join Team",
                modifier = Modifier,
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Join a Team",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
                )

                Text(
                    text = "Paste the Team ID below to find and join your team.",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                CustomTextField(
                    value = if (state == "found" || state == "error") "TEAM123" else "",
                    onValueChange = { },
                    label = "Enter Team ID",
                    keyboardOptions = KeyboardOptions.Default,
                    trailingIcon = {
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Search",
                                tint = Purple
                            )
                        }
                    },
                    readOnly = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )

                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .padding(bottom = 24.dp)
                ) {
                    Text("Find Team")
                }

                when (state) {
                    "loading" -> {
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .padding(top = 24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Purple)
                        }
                    }

                    "found" -> {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 4.dp
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    modifier = Modifier.size(48.dp),
                                    shape = MaterialTheme.shapes.medium,
                                    color = Purple.copy(alpha = 0.2f)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Filled.Group,
                                            contentDescription = "Team",
                                            tint = Purple,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }

                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(start = 16.dp)
                                ) {
                                    Text(
                                        text = "Team NEXTERDAY",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )
                                    Text(
                                        text = "Team ID: TEAM123",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        PrimaryButton(
                            onClick = { },
                            text = "Join Team",
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Purple,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth(0.75f)
                        )
                    }

                    "error" -> {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Team not found. Check the ID and try again.",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }

                    else -> {
                        Box(
                            modifier = Modifier
                                .size(200.dp)
                                .padding(top = 24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Group,
                                contentDescription = "Team",
                                tint = Purple,
                                modifier = Modifier.size(80.dp)
                            )
                        }

                        Text(
                            text = "Enter a Team ID to get started",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                }
            }
        }
    }
}