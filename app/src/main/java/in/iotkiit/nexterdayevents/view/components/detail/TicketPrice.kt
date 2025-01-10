package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun TicketPrice(
    companionText: String = "Starts from",
    price: String = "Free",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = companionText,
            color = Color.Gray,
            style = MaterialTheme.typography.bodySmall,
            fontFamily = metropolisFamily
        )
        Text(
            text = price,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.bodyLarge,
            fontFamily = metropolisFamily
        )
    }
}

