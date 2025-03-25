package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import `in`.iotkiit.nexterdayevents.vm.TeamViewModel

@Composable
fun TeamDetailScreen(
    navController: NavController,
    eventId: String,
    teamId: String,
    viewModel: TeamViewModel = hiltViewModel()
) {

}
