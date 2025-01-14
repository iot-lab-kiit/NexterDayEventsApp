package `in`.iotkiit.nexterdayevents.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object EventList : Screen("event-list")
    object EventDetail : Screen("event-detail/{eventId}") {
        fun createRoute(eventId: String) = "event-detail/$eventId"
    }
    object Profile : Screen("profile")
}