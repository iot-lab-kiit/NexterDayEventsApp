package `in`.iotkiit.nexterdayevents.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import `in`.iotkiit.nexterdayevents.data.list.eventList
import `in`.iotkiit.nexterdayevents.view.screens.EventDetailScreen
import `in`.iotkiit.nexterdayevents.view.screens.EventListScreen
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
        composable(
            Screen.EventDetail.route,
            arguments = listOf(
                navArgument("eventId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getInt("eventId") ?: 0
            EventDetailScreen(
                event = eventList[0],
                navController = navController
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
