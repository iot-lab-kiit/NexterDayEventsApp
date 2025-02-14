package `in`.iotkiit.nexterdayevents.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import `in`.iotkiit.nexterdayevents.view.screens.LoginScreen
import `in`.iotkiit.nexterdayevents.vm.LoginViewModel

fun NavGraphBuilder.loginNavGraph(navController: NavController, loginViewModel: LoginViewModel) {
    navigation(
        startDestination = Screen.Login.route,
        route = "login_graph"
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    // Navigate to the main navigation graph after login
                    navController.navigate("main") {
                        popUpTo("login_graph") {
                            inclusive = true
                            saveState = true
                        }
                    }
                },
                loginViewModel = loginViewModel
            )
        }
    }
}
