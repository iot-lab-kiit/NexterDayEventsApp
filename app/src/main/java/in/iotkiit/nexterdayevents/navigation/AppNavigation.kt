package `in`.iotkiit.nexterdayevents.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import `in`.iotkiit.nexterdayevents.view.screens.EventDetailScreen
import com.omsharma.eventsapp.view.screens.EventListScreen
import com.omsharma.eventsapp.view.screens.ProfileScreen

internal const val EVENT_LIST_ROUTE = "event-list-route"
internal const val EVENT_DETAIL_ROUTE = "event-detail-route"

const val PROFILE_ROUTE = "profile-root-route"


@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
) {

    NavHost(
        navController = navController,
        startDestination = EVENT_LIST_ROUTE
    ) {


        // Event List Screen
        composable(
            route = EVENT_LIST_ROUTE,
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None }
        ) {
            EventListScreen(
                navController = navController,
            )
        }


        // Event Detail Screen
        composable(
            route = "$EVENT_DETAIL_ROUTE/{eventId}",
            arguments = listOf(
                navArgument("eventId") { type = NavType.IntType }
            ),

            enterTransition = {
                slideInHorizontally (
                    initialOffsetX = { it }, // Slide in from the bottom
                    animationSpec = tween(durationMillis = 400)
                )
            },

            exitTransition = {
                slideOutHorizontally (
                    targetOffsetX = { it }, // Slide out towards the bottom
                    animationSpec = tween(durationMillis = 500)
                )
            },

            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it }, // New screen slides in from the left
                    animationSpec = tween(durationMillis = 400)
                )
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it }, // Current screen slides out to the right
                    animationSpec = tween(durationMillis = 450)
                )
            }


        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getInt("eventId") ?: 0
            EventDetailScreen(
                eventId = eventId,
                onBackClick = { navController.popBackStack() }
            )
        }



        // Profile Screen
        composable(
            route = PROFILE_ROUTE,
            enterTransition = {
                slideInVertically(
                    initialOffsetY = { it }, // Slide in from the bottom
                    animationSpec = tween(durationMillis = 350)
                )
            },

            exitTransition = {
                slideOutVertically (
                    targetOffsetY = { -it }, // Slide out towards the bottom
                    animationSpec = tween(durationMillis = 400)
                )
            },

            popEnterTransition = {
                slideInVertically(
                    initialOffsetY = { it }, // Slide in from the bottom
                    animationSpec = tween(durationMillis = 350)
                )
            },

            popExitTransition = {
                slideOutVertically (
                    targetOffsetY = { it }, // Slide out towards the bottom
                    animationSpec = tween(durationMillis = 400)
                )
            }

        ) {
            ProfileScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
