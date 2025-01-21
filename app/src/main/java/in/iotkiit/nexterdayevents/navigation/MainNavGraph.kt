package `in`.iotkiit.nexterdayevents.navigation

import android.util.Log
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.view.screens.EventDetailScreen
import `in`.iotkiit.nexterdayevents.view.screens.EventListScreen
import `in`.iotkiit.nexterdayevents.view.screens.EventRegistrationForm
import `in`.iotkiit.nexterdayevents.view.screens.ParticipantFormScreen
import `in`.iotkiit.nexterdayevents.view.screens.ProfileScreen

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

        val eventRegistrationForm = Screen.EventRegistrationForm.route
        composable(
            "$eventRegistrationForm/{eventID}",
            arguments = listOf(
                navArgument("eventID") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            backStackEntry.arguments?.getString("eventID").let {
                if (it != null)
                    EventRegistrationForm(
                        eventId = it,
                        navController = navController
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
