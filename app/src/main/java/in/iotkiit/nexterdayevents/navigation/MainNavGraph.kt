package `in`.iotkiit.nexterdayevents.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import `in`.iotkiit.nexterdayevents.view.screens.EventDetailScreen
import `in`.iotkiit.nexterdayevents.view.screens.EventListScreen
import `in`.iotkiit.nexterdayevents.view.screens.ParticipantFormScreen
import `in`.iotkiit.nexterdayevents.view.screens.ProfileScreen

fun NavGraphBuilder.mainNavGraph(navController: NavController) {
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
            ParticipantFormScreen(
                navController = navController
            )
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
        composable(Screen.Profile.route) {
            ProfileScreen(
                navController = navController,
                onBackClick = { navController.popBackStack() },
                onLogOutClick = {
                    navController.navigate("login_graph") {
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }
    }
}
