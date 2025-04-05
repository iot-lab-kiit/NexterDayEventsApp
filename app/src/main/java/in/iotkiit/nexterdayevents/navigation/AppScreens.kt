package `in`.iotkiit.nexterdayevents.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object EventList : Screen("event-list")
    object EventDetail : Screen("event-detail")
    object ParticipantForm: Screen("participant-form")
    object Profile : Screen("profile")
    object CreateTeam : Screen("create-team")
    object JoinTeam: Screen("join-team")
    object TeamDetail: Screen("team-detail")
    object PaymentScreen: Screen("payment")
}