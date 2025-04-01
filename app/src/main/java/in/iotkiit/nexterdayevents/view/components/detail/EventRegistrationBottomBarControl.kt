package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.runtime.Composable
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar

@Composable
fun EventRegistrationBottomBarControl(
    event: Event,
    teamId: String?,
    onCreateTeamClick: () -> Unit,
    onJoinTeamClick: () -> Unit,
    onViewTeamClick: (String, Boolean) -> Unit,
    onRegisterEventClick: () -> Unit,
    onWebsiteRedirectClick: (String) -> Unit,
) {
    // Team or Solo event
    val isTeamEvent = event.maxTeamSize > 1

    // Registered or not
    val isRegistered = event.joined

    // Paid or Free
    val isPaidEvent = event.paid

    // Price
    val price = if (isPaidEvent) event.price else 0.0

    BottomRegistrationBar(
        price = price,
        status = isRegistered,
        maxTeamSize = event.maxTeamSize,
        onClick = {
            when {
                // Team event with a team already created/joined
                (isTeamEvent && teamId != null) ->
                    onViewTeamClick(teamId, event.isLeader)

                // Solo paid event
                (!isTeamEvent && isPaidEvent && !isRegistered) ->
                    onRegisterEventClick()

                // Solo paid event
                (!isTeamEvent && isPaidEvent && isRegistered) ->
                    event.registrationUrl?.let { onWebsiteRedirectClick(it) }

                // Solo free event
                (!isTeamEvent && !isPaidEvent) ->
                    onRegisterEventClick()

                else -> { }
            }
        },
        onCreateTeamClick = { onCreateTeamClick() },
        onJoinTeamClick = { onJoinTeamClick() }
    )
}