package `in`.iotkiit.nexterdayevents.view.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.omsharma.eventsapp.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.data.list.eventDetailList
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.home.EventCard
import `in`.iotkiit.nexterdayevents.view.components.home.ImageSlider
import `in`.iotkiit.nexterdayevents.view.util.updateEventBookmark

@Composable
fun EventListScreen(navController: NavController) {
    var events by remember { mutableStateOf(eventDetailList) }

    Scaffold(
        topBar = {
            TopBar(
                title = " 👋  Hi, User007!",
                actions = {
                    IconButton(
                        modifier = Modifier.padding(horizontal = 8.dp),
                        onClick = { navController.navigate(Screen.Profile.route) }
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            shape = CircleShape
                        ) {
                            Image(
                                painter = painterResource(R.drawable.profile),
                                contentDescription = "Profile Icon",
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->

        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLowest
        ) {

            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .background(Color.Transparent)
                    .fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp),
            ) {

                item {
                    ImageSlider(
                        navController,
                        modifier = Modifier.padding(
                            top = 8.dp,
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 32.dp
                        )
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }


                // Header for LazyRow section
                item {

                    Header(
                        text = "Popular Events",
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                            bottom = 4.dp
                        )
                    )

                }

                // LazyRow section
                item {

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        modifier = Modifier
                            .fillMaxWidth(),
                    ) {
                        items(events) { event ->
                            EventCard(
                                eventName = event.title,
                                eventDate = event.date,
                                societyName = event.organizer,
                                bookMark = event.isFavorite,
                                onClick = {
                                    navController.navigate(
                                        Screen.EventDetail.createRoute(event.id)
                                    )
                                },
                                onBookmarkClick = { isBookmarked ->
                                    events = updateEventBookmark(events, event.id, isBookmarked)
                                },
                                societyImage = event.posterImage,
                                venue = event.venue,
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .width(200.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                }

                // Header for LazyColumn section
                item {
                    Header(
                        text = "Upcoming Events",
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                        )
                    )
                }

                // LazyColumn section
                items(events) { event ->
                    EventCard(
                        eventName = event.title,
                        eventDate = event.date,
                        societyName = event.organizer,
                        bookMark = event.isFavorite,
                        onClick = {
                            navController.navigate(
                                Screen.EventDetail.createRoute(event.id)
                            )
                        },
                        onBookmarkClick = { isBookmarked ->
                            events = updateEventBookmark(events, event.id, isBookmarked)
                        },
                        societyImage = event.posterImage,
                        venue = event.venue,
                        modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            bottom = 16.dp
                        )
                    )
                }

            }
        }
    }
}