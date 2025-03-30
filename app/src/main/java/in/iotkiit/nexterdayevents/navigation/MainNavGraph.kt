package `in`.iotkiit.nexterdayevents.navigation

import android.util.Log
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.view.screens.CreateTeamScreen
import `in`.iotkiit.nexterdayevents.view.screens.EventDetailScreen
import `in`.iotkiit.nexterdayevents.view.screens.EventListScreen
import `in`.iotkiit.nexterdayevents.view.screens.JoinTeamScreen
import `in`.iotkiit.nexterdayevents.view.screens.ParticipantFormScreen
import `in`.iotkiit.nexterdayevents.view.screens.ProfileScreen
import `in`.iotkiit.nexterdayevents.view.screens.TeamDetailScreen

fun NavGraphBuilder.mainNavGraph(navController: NavController) {

    val auth = FirebaseAuth.getInstance()

    navigation(
        startDestination = Screen.EventList.route,
        route = "main"
    ) {
        composable(Screen.EventList.route) {
            EventListScreen(
                navController = navController
            )
        }

        composable(Screen.ParticipantForm.route) {
            ParticipantFormScreen(navController = navController)
        }

        val detailScreen = Screen.EventDetail.route
        composable(
            "$detailScreen/{eventID}",
            arguments = listOf(
                navArgument("eventID") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            backStackEntry.arguments?.getString("eventID").let {
                if (it != null)
                    EventDetailScreen(
                        eventId = it,
                        navController = navController
                    )
            }
        }
        composable(
            route = Screen.CreateTeam.route,
            arguments = listOf(
                navArgument("eventID") { type = NavType.StringType },
                navArgument("maxTeamSize") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventID")
            val maxTeamSize = backStackEntry.arguments?.getInt("maxTeamSize")

            if (eventId != null && maxTeamSize != null) {
                CreateTeamScreen(
                    navController = navController,
                    eventId = eventId,
                    maxTeamSize = maxTeamSize
                )
            }
        }
        composable(Screen.JoinTeam.route) {
            JoinTeamScreen(
                navController = navController
            )
        }
        composable(
            route = Screen.TeamDetails.route,
            arguments = listOf(
                navArgument("eventID") { type = NavType.StringType },
                navArgument("teamID") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventID")
            val teamId = backStackEntry.arguments?.getString("teamID")

            if (eventId != null && teamId != null) {
                TeamDetailScreen(
                    navController = navController,
                    eventId = eventId,
                    teamId = teamId
                )
            }
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                navController = navController,
                onBackClick = { navController.popBackStack() },
                onLogOutClick = {
                    try {
                        auth.signOut()
                        navController.navigate("login_graph") {
                            popUpTo("main") { inclusive = true }
                        }
                    } catch (e: Exception) {
                        Log.e("Logout", "Logout failed: ${e.message}")
                    }
                }
            )
        }
    }
}