package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.ui.theme.LightBlack
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.view.components.detail.TicketPrice
import `in`.iotkiit.nexterdayevents.view.util.toCurrencyStringWithRupee

@Composable
fun BottomRegistrationBar(
    price: Double,
    isTeam: Boolean = false,
    onRegisterClick: () -> Unit,
    modifier: Modifier = Modifier,
    status: Boolean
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
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(
                top = 12.dp,
                bottom = 24.dp,
                start = 24.dp,
                end = 24.dp
            )
        ) {


            // Shows the ticket price or "Free"
            val ticketPriceText = if (price == 0.0) "Free" else price.toCurrencyStringWithRupee()
            TicketPrice(
                price = ticketPriceText,
                companionText = "Ticket Price"
            )

            val buttonText = if (status) "Joined" else "Register"

            // Register Button
            PrimaryButton(
                modifier = Modifier,
                text = buttonText,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonColors(
                    containerColor = Purple,
                    contentColor = White,
                    disabledContainerColor = Color.Gray,
                    disabledContentColor = White
                ),
                enabled = !status,
                onClick = onRegisterClick,
                showIcon = isTeam
            )
        }
    }
}
@Composable
fun BottomTeamButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Purple // Your theme color
        )
    ) {
        Text("View Team Details")
    }
}

@Composable
fun BottomRegisteredButton(
    modifier: Modifier = Modifier
) {
    Button(
        onClick = {},
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        enabled = false,
        colors = ButtonDefaults.buttonColors(
            disabledContainerColor = Color.Gray,
            disabledContentColor = Color.White
        )
    ) {
        Text("Already Registered")
    }
}