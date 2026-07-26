package `in`.iotkiit.nexterdayevents.view.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.CustomTextField
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun JoinTeamScreen(
    eventId: String,
    navController: NavController,
    teamViewModel: TeamViewModel = hiltViewModel(),
) {
    val context = LocalContext.current

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    var teamId by remember { mutableStateOf("") }
    var foundTeamName: String? by remember { mutableStateOf(null) }
    var errorMessage: String? by remember { mutableStateOf(null) }
    val joinTeamState = teamViewModel.joinTeamState.collectAsState().value

    LaunchedEffect(joinTeamState) {
        when (joinTeamState) {
            is UiState.Success -> {
                Toast.makeText(context, "Successfully joined the team!", Toast.LENGTH_SHORT).show()
                navController.navigate("${Screen.TeamDetail.route}/$eventId/$teamId")
            }

            is UiState.Failed -> {
                val message = joinTeamState.message
                if (message.contains("payment not verified")) {
                    Toast.makeText(context, "Payment is not verified from leader's end", Toast.LENGTH_SHORT).show()
                } else if (message.contains("participant details not found")) {
                    navController.currentBackStackEntry?.savedStateHandle?.set(
                        "returnDestination", Screen.EventDetail.route
                    )
                    navController.navigate(Screen.ParticipantForm.route)
                    Toast.makeText(context, "Enter participant details", Toast.LENGTH_SHORT).show()
                    navController.navigate(Screen.ParticipantForm.route)
                } else {
                    Toast.makeText(context, "Team not found", Toast.LENGTH_SHORT).show()
                }
            }
            is UiState.InternetError ->{
                Toast.makeText(context, "Please check your internet", Toast.LENGTH_SHORT).show()
            }

            else -> {}
        }
    }

    BackHandler {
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
                .background(color = DarkBlack)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Join a Team",
                    fontFamily = metropolisFamily,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
                )

                Text(
                    text = "Paste the Team ID below to find and join your team.",
                    fontFamily = metropolisFamily,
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

                    readOnly = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )
                PrimaryButton(
                    onClick = {
                        teamViewModel.joinTeam(teamId)
                    },
                    text = "Join Team",
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth(0.75f)
                        .padding(8.dp)
                )
                if (joinTeamState is UiState.Loading) {

                    LottieAnimation(
                        composition = loadingLottie,
                        modifier = Modifier.size(180.dp),
                        iterations = LottieConstants.IterateForever,
                        speed = 1.5f
                    )
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@androidx.compose.runtime.Composable
fun JoinTeamPreview() {
    `in`.iotkiit.nexterdayevents.ui.theme.NexterDayEventsTheme {
        Scaffold(
            topBar = { TopBar(title = "Join Team", modifier = Modifier, navigationIcon = { IconButton(onClick = {}) { Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null) } }) }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding).fillMaxSize().background(DarkBlack)) {
                Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Join a Team", fontFamily = metropolisFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 24.dp, bottom = 8.dp))
                    Text(text = "Paste the Team ID below to find and join your team.", fontFamily = metropolisFamily, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 24.dp))
                    CustomTextField(value = "", onValueChange = {}, label = "Enter Team ID", keyboardOptions = KeyboardOptions.Default, modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp))
                    PrimaryButton(onClick = {}, text = "Join Team", shape = RoundedCornerShape(8.dp), colors = ButtonDefaults.buttonColors(containerColor = Purple, contentColor = Color.White), modifier = Modifier.fillMaxWidth(0.75f).padding(8.dp))
                }
            }
        }
    }
}
