package `in`.iotkiit.nexterdayevents.view.components.detail

import android.R.attr.description
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import `in`.iotkiit.nexterdayevents.view.util.LinkHandler
import `in`.iotkiit.nexterdayevents.view.util.PaymentStatus

@Composable
fun EventRegistrationBottomBarControl(
    context: Context,
    webSiteUrl:String?,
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
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(webSiteUrl))
            context.startActivity(intent)
        },
        onCreateTeamClick = { onCreateTeamClick() },
        onJoinTeamClick = { onJoinTeamClick() }
    )
}