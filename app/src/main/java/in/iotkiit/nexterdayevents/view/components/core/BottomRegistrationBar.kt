package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.graphics.Color.Companion.Black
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
    status: Boolean,
    maxTeamSize: Int,
    onClick: () -> Unit = {},
    onCreateTeamClick: () -> Unit = {},
    onJoinTeamClick: () -> Unit = {},
    modifier: Modifier = Modifier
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
                modifier = Modifier.weight(1f),
                price = ticketPriceText,
                companionText = "Ticket Price"
            )

            // Button Text for solo event
            val buttonText = if (price == 0.0) {
                if (status) "Registered" else "Register"
            } else {
                if (status) "Visit Website" else "Register"
            }

            // Button Logic
            if (status) {
                if (maxTeamSize == 1) {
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
                        enabled = price != 0.0, // Enabled only if paid event
                        onClick = onClick
                    )
                } else {
                    PrimaryButton(
                        modifier = Modifier,
                        text = "View Team",
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonColors(
                            containerColor = Purple,
                            contentColor = White,
                            disabledContainerColor = Color.Gray,
                            disabledContentColor = White
                        ),
                        onClick = onClick
                    )
                }
            } else {
                if (maxTeamSize == 1) {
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
                        onClick = onClick
                    )
                } else {

                    Column(
                        modifier = Modifier.weight(2f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        PrimaryButton(
                            modifier = Modifier.fillMaxWidth().padding(4.dp),
                            text = "Create Team",
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonColors(
                                containerColor = White,
                                contentColor = Black,
                                disabledContainerColor = Color.Gray,
                                disabledContentColor = White
                            ),
                            onClick = onCreateTeamClick
                        )

                        PrimaryButton(
                            modifier = Modifier.fillMaxWidth().padding(4.dp),
                            text = "Join Team",
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonColors(
                                containerColor = White,
                                contentColor = Black,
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