package `in`.iotkiit.nexterdayevents.view.components.detail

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
    onViewTeamClick: (String, Boolean) -> Unit,
    onRegisterEventClick: () -> Unit,
    onPaymentClick: (String) -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current

    // Extract raw URL: registrationUrl (preferred) or websiteUrl (fallback)
    val rawUrl = event.registrationUrl?.takeIf { it.isNotBlank() } ?: event.websiteUrl

    // Validate using Patterns.WEB_URL
    val isUrlValid = !rawUrl.isNullOrBlank() && android.util.Patterns.WEB_URL.matcher(rawUrl).matches()

    // Format URL with a scheme if it doesn't have one
    val formattedUrl = rawUrl?.let { url ->
        if (isUrlValid) {
            if (url.startsWith("http://") || url.startsWith("https://")) url else "https://$url"
        } else {
            null
        }
    }

    val buttonText = if (isUrlValid) "Register" else "Website Unavailable"

    BottomRegistrationBar(
        price = if (event.paid) event.price else 0.0,
        status = event.joined,
        maxTeamSize = event.maxTeamSize,
        isDeadlinePassed = isDeadlinePassed,
        paymentStatus = paymentStatus,
        customButtonText = buttonText,
        customEnabled = isUrlValid,
        onClick = {
            if (isUrlValid && formattedUrl != null) {
                LinkHandler().handleAction(LinkMethod.WEBSITE, formattedUrl, context, view)
            } else {
                Toast.makeText(context, "Registration website is currently unavailable.", Toast.LENGTH_SHORT).show()
            }
        }
    )
}