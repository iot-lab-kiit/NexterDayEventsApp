package `in`.iotkiit.nexterdayevents.view.components.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.omsharma.eventsapp.view.components.profile.EventGridCard
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.data.model.EventDetails
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton

@Composable
fun EventGrid(
    headerText: String,
    events: List<EventDetails>,
    profileCard: @Composable () -> Unit = {}
) {
    var showAllEvents by remember { mutableStateOf(false) }

    val eventsToShow = if (showAllEvents) events else events.take(4)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        item {
            profileCard()
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {

                Header(
                    modifier = Modifier,
                    text = headerText
                )

                if (events.size > 4) {
                    Text(
                        text = if (showAllEvents) "Show Less" else "Show More",
                        modifier = Modifier
                            .clickable { showAllEvents = !showAllEvents },
                        color = Purple,
                        fontSize = 12.sp,
                        fontFamily = metropolisFamily
                    )
                }
            }
        }

        // Lazy grid for events
        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .heightIn(
                        min = 0.dp,
                        max = 1000.dp
                    ) // Set a height for the grid to avoid taking up infinite space
            ) {
                items(eventsToShow) { event ->
                    EventGridCard(event = event)
                }
            }
        }

        item {
            PrimaryButton(
                text = "Log Out",
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Purple,
                    contentColor = Color.White
                )
            )
        }
    }
}
