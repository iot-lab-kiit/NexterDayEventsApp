package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.view.components.core.EventCard
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import kotlin.math.min

@Composable
fun EventListScreen(
    navController: NavController,
    viewModel: EventsFetchViewModel = hiltViewModel()
) {
    val user = remember { FirebaseAuth.getInstance().currentUser }
    val displayName = user?.displayName ?: "User"
    val profileImageUrl = user?.photoUrl?.toString()

    val eventsList = viewModel.eventsResponse.collectAsLazyPagingItems()
    val popularEventsState = viewModel.popularEvents.collectAsState().value

    Scaffold(
        topBar = {
            TopBar(
                title = " 👋  Hi, $displayName!",
                actions = {
                    IconButton(
                        modifier = Modifier.padding(horizontal = 8.dp),
                        onClick = {
                            Log.d("EventListScreen", eventsList.toString())
                            navController.navigate(Screen.Profile.route)
                        }
                    ) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            shape = CircleShape
                        ) {
                            if (profileImageUrl != null) {
                                Image(
                                    painter = rememberAsyncImagePainter(profileImageUrl),
                                    contentDescription = "Profile Icon",
                                    modifier = Modifier.size(32.dp)
                                )
                            } else {
                                Image(
                                    painter = painterResource(R.drawable.profile),
                                    contentDescription = "Profile Icon",
                                    modifier = Modifier.size(32.dp)
                                )
                            }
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

//                item {
//                    ImageSlider()
//                }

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

                when (popularEventsState) {
                    is UiState.Idle -> {
                        viewModel.getPopularEventList()
                    }

                    is UiState.Loading -> {
                        item {
                            CircularProgressIndicator()
                        }
                    }

                    is UiState.Success -> {
                        val popularEvents = popularEventsState.data.data!!.data
                        item {

                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 16.dp),
                                modifier = Modifier
                                    .fillMaxWidth(),
                            ) {
                                items(min(5, popularEvents.size)) { index ->
                                    val popularEvent = popularEvents[index]
                                    popularEvent.let {
                                        Log.d("ImageURL", popularEvent.images[0].url)
                                        val venue = if (popularEvent.details.get(0).venue != null)
                                            popularEvent.details[0].venue!!.name
                                        else "N/A"
                                        EventCard(
                                            modifier = Modifier
                                                .padding(end = 16.dp)
                                                .width(240.dp),
                                            eventName = popularEvent.name,
                                            eventDate = popularEvent.from,
                                            societyName = popularEvent.society.name,
                                            imageUrl = popularEvent.images[0].url,
                                            onClick = {
                                                navController.navigate(Screen.EventDetail.route + "/${popularEvent.id}")
                                            },
                                            venue = venue
                                        )

                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                        }
                    }

                    else -> {}
                }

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

                items(eventsList.itemCount) { index ->
                    val event = eventsList[index]
                    event?.let {
                        Log.d("ImageURL", event.images[0].url)
                        val venue = if (event.details.get(0).venue != null)
                            event.details[0].venue!!.name
                        else "N/A"
                        EventCard(
                            eventName = event.name,
                            eventDate = event.from,
                            societyName = event.society.name,
                            imageUrl = event.images[0].url,
                            onClick = {
                                navController.navigate(Screen.EventDetail.route + "/${event.id}")
                            },
                            venue = venue
                        )

                    }
                    Log.d("EventListScreen", event.toString())
                }

                eventsList.apply {
                    when {
                        loadState.refresh is LoadState.Loading || loadState.append is LoadState.Loading -> {
                            item {
                                Column(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    LinearProgressIndicator()
//                                    LottieAnimation(
//                                        composition = loadingAnimComposition,
//                                        modifier = Modifier.size(128.dp),
//                                        contentScale = ContentScale.Fit,
//                                        iterations = LottieConstants.IterateForever
//                                    )
                                }
                            }
                        }

                        loadState.refresh is LoadState.Error || loadState.append is LoadState.Error -> {
                            item {
                                Text(
                                    text = "Error occurred while loading events",
                                    color = Color.Red,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        loadState.refresh is LoadState.NotLoading && eventsList.itemCount == 0 -> {
                            item {
                                Column(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
//                                    LottieAnimation(
//                                        composition = noInternetAnimComposition,
//                                        modifier = Modifier.size(128.dp),
//                                        contentScale = ContentScale.Fit,
//                                        iterations = LottieConstants.IterateForever
//                                    )
                                    Text(
                                        text = "No events available",
                                        modifier = Modifier.padding(top = 16.dp),
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }

            }
        }
    }
}