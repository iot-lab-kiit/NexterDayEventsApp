package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.runtime.Composable
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import `in`.iotkiit.nexterdayevents.view.util.PaymentStatus

@Composable
fun EventRegistrationBottomBarControl(
    event: Event,
    teamId: String?,
    paymentStatus: String?,
    isDeadlinePassed: Boolean,
    onCreateTeamClick: () -> Unit,
    onJoinTeamClick: () -> Unit,
    onViewTeamClick: (String, Boolean) -> Unit,
    onRegisterEventClick: () -> Unit,
    onPaymentClick: (String) -> Unit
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
        isDeadlinePassed = isDeadlinePassed,
        price = price,
        status = isRegistered,
        maxTeamSize = event.maxTeamSize,
        paymentStatus = paymentStatus,
        onClick = {
            when {
                // Team event with a team already created/joined
                (isTeamEvent && teamId != null) ->
                    onViewTeamClick(teamId, event.isLeader)
                // Solo paid event registered but not paid
                (!isTeamEvent && isPaidEvent && teamId != null && paymentStatus == PaymentStatus.UNPAID && isRegistered) ->
                    onPaymentClick(teamId)
                //Solo Paid event but not registered
                (!isTeamEvent && isPaidEvent && !isRegistered) ->
                    onRegisterEventClick()
                // Solo free event
                (!isTeamEvent && !isPaidEvent && !isRegistered) ->
                    onRegisterEventClick()
                else -> { }
            }
        },
        onCreateTeamClick = { onCreateTeamClick() },
        onJoinTeamClick = { onJoinTeamClick() }
    )
}