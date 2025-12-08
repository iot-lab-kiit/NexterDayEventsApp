package `in`.iotkiit.nexterdayevents.view.components.core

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
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.Green
import `in`.iotkiit.nexterdayevents.ui.theme.LightBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.Yellow
import `in`.iotkiit.nexterdayevents.view.components.detail.TicketPrice
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil.isDeadlinePassed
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
    onClick: () -> Unit = {},
    onCreateTeamClick: () -> Unit = {},
    onJoinTeamClick: () -> Unit = {}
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

            // Define button text
            val buttonText = "Register Now"

            PrimaryButton(
                modifier = Modifier,
                text = buttonText,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonColors(Green,White, Gray,White),
                enabled = if(isDeadlinePassed)true else false,
                onClick = onClick
            )
        }
    }
}
