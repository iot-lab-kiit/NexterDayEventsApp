package `in`.iotkiit.nexterdayevents.view.components.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.DarkGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun VenueCard(
    venue: String,
    mapUrl: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    fun openGoogleMaps() {
        val gmmIntentUri = Uri.parse(mapUrl)
        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
        mapIntent.setPackage("com.google.android.apps.maps")

        // Check if Google Maps is installed
        if (mapIntent.resolveActivity(context.packageManager) != null) {
            context.startActivity(mapIntent)
        } else {
            // If Google Maps isn't installed, open in browser
            val browserIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(mapUrl)
            )
            context.startActivity(browserIntent)
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(4.dp, vertical = 4.dp),
        colors = CardColors(
            containerColor = DarkGray,
            contentColor = MaterialTheme.colorScheme.onBackground,
            disabledContainerColor = Color.Unspecified,
            disabledContentColor = Color.Unspecified,
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = null,
                tint = White,
                modifier = modifier.padding(horizontal = 8.dp)
            )

            Column(
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = venue,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
                )

                Text(
                    text = venue,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
                )

                Text(
                    text = "Get directions",
                    fontFamily = metropolisFamily,
                    fontSize = 12.sp,
                    color = Color.White,
                    modifier = Modifier
                        .clickable { openGoogleMaps() }
                        .padding(horizontal = 4.dp, vertical = 4.dp)
                )
            }
        }
    }
}