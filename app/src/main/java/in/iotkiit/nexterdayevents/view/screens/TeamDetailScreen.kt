package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.team.TeamMemberCard
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun TeamDetailScreen(
    navController: NavController,
    teamId: String,
    TeamViewModel: TeamViewModel = hiltViewModel(),
    eventFetchViewModel: EventsFetchViewModel = hiltViewModel(),
    isLeader : Boolean
) {
    val teamState = TeamViewModel.getTeamState.collectAsState().value
    val eventState = eventFetchViewModel.eventById.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    when (teamState) {
        is UiState.Idle -> {
            TeamViewModel.getTeam(teamId)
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
                        title = "Team Details",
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
            ) { innerPadding ->

                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    item {
                        teamState.data.data?.members?.let { members ->
                            members.sortedBy { it.createdAt }.forEach { member ->
                                TeamMemberCard(member = member)
                            }
                        } ?: run {
                            // Show empty state or error
                            Text("No members found")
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
                Text(text = "Failed to show details", fontFamily = metropolisFamily)
            }
        }

        else -> {}
    }
}
