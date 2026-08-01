import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.ui.theme.Green
import `in`.iotkiit.nexterdayevents.ui.theme.LightBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.Yellow
import `in`.iotkiit.nexterdayevents.view.components.detail.TicketPrice
import `in`.iotkiit.nexterdayevents.view.util.PaymentStatus
import `in`.iotkiit.nexterdayevents.view.util.toCurrencyStringWithRupee

@Composable
fun BottomRegistrationBar(
    modifier: Modifier = Modifier,
    price: Double,
    status: Boolean,
    maxTeamSize: Int,
    isDeadlinePassed: Boolean,
    paymentStatus: String?,
    teamId: String? = null,
    onClick: () -> Unit = {},
    onCreateTeamClick: () -> Unit = {},
    onJoinTeamClick: () -> Unit = {},
    onRegisterEventClick: () -> Unit = {},
    onViewTeamClick: (String) -> Unit = {},
    onPaymentClick: (String) -> Unit = {},
    customButtonText: String? = null,
    customEnabled: Boolean? = null
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(WindowInsets.navigationBars.asPaddingValues()),
        color = LightBlack
    ) {
        HorizontalDivider(
            modifier = Modifier.fillMaxWidth(),
            thickness = Dp.Hairline,
            color = Color.DarkGray
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(
                top = 12.dp,
                bottom = 12.dp,
                start = 20.dp,
                end = 12.dp
            )
        ) {

            val ticketPriceText = if (price == 0.0) "Free" else price.toCurrencyStringWithRupee()
            TicketPrice(
                modifier = Modifier.weight(1f),
                price = ticketPriceText,
                companionText = "Ticket Price"
            )

            if (customButtonText != null) {
                // External-registration override: caller (typically
                // EventRegistrationBottomBarControl) decides what the single
                // button does via onClick.
                PrimaryButton(
                    modifier = Modifier,
                    text = customButtonText,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonColors(
                        containerColor = Purple,
                        contentColor = White,
                        disabledContainerColor = Color.Gray,
                        disabledContentColor = White
                    ),
                    enabled = customEnabled ?: true,
                    onClick = onClick
                )
            } else {
                // In-app flow: state machine over solo/team x free/paid x
                // joined/not-joined x payment-status.
                val buttonText = when {
                    price == 0.0 -> if (status) "Registered" else "Register"
                    status -> when (paymentStatus) {
                        PaymentStatus.UNPAID -> "Payment is Due"
                        PaymentStatus.UNDER_VERIFICATION -> "Payment Under Verification"
                        else -> "Registered"
                    }
                    else -> "Register"
                }

                // Solo Events
                if (maxTeamSize == 1) {
                    PrimaryButton(
                        modifier = Modifier,
                        text = buttonText,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonColors(
                            containerColor = if (paymentStatus == PaymentStatus.UNPAID) Green else Purple,
                            contentColor = White,
                            disabledContainerColor = if (paymentStatus == PaymentStatus.UNDER_VERIFICATION) Yellow else Color.Gray,
                            disabledContentColor = White
                        ),
                        enabled = !isDeadlinePassed && !((status && price == 0.0) || (status && paymentStatus != PaymentStatus.UNPAID)),
                        onClick = {
                            if (price > 0.0 && status && paymentStatus == PaymentStatus.UNPAID && teamId != null) {
                                onPaymentClick(teamId)
                            } else {
                                onRegisterEventClick()
                            }
                        }
                    )
                }
                // Team Events
                else {
                    if (status) {
                        // User is already in a team. Show the team-status
                        // button (View Team / Payment is Due / Under
                        // Verification / Registered), matching the solo
                        // branch's payment-state handling.
                        val teamButtonColor = when (paymentStatus) {
                            PaymentStatus.UNPAID -> Green
                            PaymentStatus.UNDER_VERIFICATION -> Yellow
                            else -> if (price == 0.0) Purple else Color.Gray
                        }
                        val teamButtonEnabled =
                            !isDeadlinePassed && (price == 0.0 || paymentStatus == PaymentStatus.UNPAID)
                        PrimaryButton(
                            modifier = Modifier,
                            text = buttonText,
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonColors(
                                containerColor = teamButtonColor,
                                contentColor = White,
                                disabledContainerColor = if (paymentStatus == PaymentStatus.UNDER_VERIFICATION) Yellow else Color.Gray,
                                disabledContentColor = White
                            ),
                            enabled = teamButtonEnabled,
                            onClick = {
                                when {
                                    price > 0.0 && paymentStatus == PaymentStatus.UNPAID && teamId != null ->
                                        onPaymentClick(teamId)
                                    teamId != null -> onViewTeamClick(teamId)
                                }
                            }
                        )
                    } else {
                        // User is not in a team, show create/join buttons
                        Row(
                            modifier = Modifier.weight(2.5f)
                        ) {
                            PrimaryButton(
                                enabled = !isDeadlinePassed,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(4.dp),
                                text = "Create Team",
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonColors(
                                    containerColor = Purple,
                                    contentColor = White,
                                    disabledContainerColor = Color.Gray,
                                    disabledContentColor = White
                                ),
                                onClick = onCreateTeamClick
                            )

                            PrimaryButton(
                                enabled = !isDeadlinePassed,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(4.dp),
                                text = "Join Team",
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonColors(
                                    containerColor = Purple,
                                    contentColor = White,
                                    disabledContainerColor = Color.Gray,
                                    disabledContentColor = White
                                ),
                                onClick = onJoinTeamClick
                            )
                        }
                    }
                }
            }
        }
    }
}
