package `in`.iotkiit.nexterdayevents.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
) {
    val isUserLoggedIn = Firebase.auth.currentUser != null
    val startDestination = if (isUserLoggedIn) "main" else "login_graph"

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        loginNavGraph(navController)
        mainNavGraph(navController)
    }
}
