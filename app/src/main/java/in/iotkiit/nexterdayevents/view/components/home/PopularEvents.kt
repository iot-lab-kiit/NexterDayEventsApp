package `in`.iotkiit.nexterdayevents.view.components.home

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.view.components.core.EventCard
import kotlin.math.min

@Composable
fun PopularEvents(
    popularEvents: List<Event>,
    navController: NavController,
    modifier: Modifier = Modifier

) {

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        modifier = Modifier
            .fillMaxWidth(),
    ) {
        items( popularEvents.size) { index ->
            val popularEvent = popularEvents[index]
            popularEvent.let {
                Log.d("ImageURL", popularEvent.images.firstOrNull()?.url ?: "")
                val venue = when {
                    popularEvent.details.size > 1 -> "Multiple Venue"
                    popularEvent.details.isNotEmpty() && popularEvent.details[0].venue != null -> popularEvent.details[0].venue!!.name
                    else -> "Online Event"
                }
                EventCard(
                    modifier = Modifier
                        .padding(end = 16.dp)
                        .width(240.dp),
                    eventName = popularEvent.name,
                    eventStartDate = popularEvent.from,
                    eventEndDate = popularEvent.to,
                    societyName = popularEvent.society.name,
                    imageUrl = popularEvent.images.firstOrNull()?.url ?: R.drawable.nexterdaylogo,
                    onClick = {
                        navController.navigate(Screen.EventDetail.route + "/${popularEvent.id}") {
                            launchSingleTop = true
                        }
                    },
                    venue = venue
                )

            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))
}