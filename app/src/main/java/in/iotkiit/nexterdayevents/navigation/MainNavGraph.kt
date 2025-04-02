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
import `in`.iotkiit.nexterdayevents.view.screens.PaymentScreen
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
        val createScreen = Screen.CreateTeam.route
        composable(
            route = "$createScreen/{eventId}/{maxTeamSize}/{paid}",
            arguments = listOf(
                navArgument("eventId") { type = NavType.StringType },
                navArgument("maxTeamSize") { type = NavType.IntType },
                navArgument ("paid"){ type = NavType.BoolType }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")
            val maxTeamSize = backStackEntry.arguments?.getInt("maxTeamSize")
            val paid = backStackEntry.arguments?.getBoolean("paid")

            if (eventId != null && maxTeamSize != null && paid!=null) {
                CreateTeamScreen(
                    navController = navController,
                    eventId = eventId,
                    maxTeamSize = maxTeamSize,
                    paid = paid
                )
            }
        }
        val joinScreen = Screen.JoinTeam.route
        composable(
            route = "$joinScreen/{eventId}",
            arguments = listOf(
                navArgument("eventId") { type = NavType.StringType}
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")
            if(eventId != null) {
                JoinTeamScreen(navController = navController, eventId = eventId)
            }
        }
        val teamDetail = Screen.TeamDetail.route
        composable(
            route = "$teamDetail/{eventId}/{teamId}/{isLeader}",
            arguments = listOf(
                navArgument ("eventId"){ type = NavType.StringType },
                navArgument("teamId") { type = NavType.StringType },
                navArgument ("isLeader"){ type = NavType.BoolType }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")
            val teamId = backStackEntry.arguments?.getString("teamId")
            val isLeader = backStackEntry.arguments?.getBoolean("isLeader")

            if (teamId != null && isLeader != null && eventId!=null) {
                TeamDetailScreen(
                    navController = navController,
                    eventId = eventId,
                    teamId = teamId,
                    isLeader = isLeader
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
        val paymentScreen = Screen.PaymentScreen.route
        composable(
            route = "$paymentScreen/{eventId}/{teamId}",
            arguments = listOf(
                navArgument("eventId") { type = NavType.StringType },
                navArgument ("teamId"){ type = NavType.StringType }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getString("eventId")
            val teamId = backStackEntry.arguments?.getString("teamId")

            if (teamId != null && eventId != null) {
                PaymentScreen(
                    navController = navController,
                    teamId = teamId,
                    eventId = eventId,
                )
            }
        }
    }
}