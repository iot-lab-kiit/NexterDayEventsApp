import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.view.components.core.BottomRegistrationBar
import `in`.iotkiit.nexterdayevents.view.util.LinkHandler
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod

@Composable
fun EventRegistrationBottomBarControl(
    event: Event,
    teamId: String?,
    paymentStatus: String?,
    isDeadlinePassed: Boolean,
    onCreateTeamClick: () -> Unit,
    onJoinTeamClick: () -> Unit,
    onViewTeamClick: (String) -> Unit,
    onRegisterEventClick: () -> Unit,
    onPaymentClick: (String) -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current

    // External registration path: prefer registrationUrl, fall back to
    // websiteUrl for backward compatibility with events that only set one.
    val rawUrl = event.registrationUrl?.takeIf { it.isNotBlank() } ?: event.websiteUrl

    val isUrlValid = !rawUrl.isNullOrBlank() && android.util.Patterns.WEB_URL.matcher(rawUrl).matches()

    val formattedUrl = rawUrl?.let { url ->
        if (isUrlValid) {
            if (url.startsWith("http://") || url.startsWith("https://")) url else "https://$url"
        } else {
            null
        }
    }

    if (isUrlValid && formattedUrl != null) {
        // External registration wins. Show a single "Register" button that
        // opens the URL; ignore in-app state (the user is expected to
        // register on the organizer's site).
        BottomRegistrationBar(
            price = if (event.paid) event.price else 0.0,
            status = event.joined,
            maxTeamSize = event.maxTeamSize,
            isDeadlinePassed = isDeadlinePassed,
            paymentStatus = paymentStatus,
            customButtonText = "Register",
            customEnabled = true,
            onClick = {
                LinkHandler().handleAction(LinkMethod.WEBSITE, formattedUrl, context, view)
            }
        )
    } else {
        // No external URL. Defer to the in-app state machine and wire every
        // callback through. If the URL was present but invalid, tell the
        // user once.
        if (!rawUrl.isNullOrBlank()) {
            Toast.makeText(
                context,
                "Registration website is currently unavailable.",
                Toast.LENGTH_SHORT
            ).show()
        }
        BottomRegistrationBar(
            price = if (event.paid) event.price else 0.0,
            status = event.joined,
            maxTeamSize = event.maxTeamSize,
            isDeadlinePassed = isDeadlinePassed,
            paymentStatus = paymentStatus,
            teamId = teamId,
            onCreateTeamClick = onCreateTeamClick,
            onJoinTeamClick = onJoinTeamClick,
            onRegisterEventClick = onRegisterEventClick,
            onViewTeamClick = onViewTeamClick,
            onPaymentClick = onPaymentClick
        )
    }
}
