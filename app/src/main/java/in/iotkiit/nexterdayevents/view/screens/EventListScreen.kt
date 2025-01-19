package `in`.iotkiit.nexterdayevents.view.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.rememberAsyncImagePainter
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.state.UiState
import `in`.iotkiit.nexterdayevents.view.components.core.EventCard
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.home.PopularEvents
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel

@Composable
fun EventListScreen(
    navController: NavController, viewModel: EventsFetchViewModel = hiltViewModel()
) {
    val user = remember { FirebaseAuth.getInstance().currentUser }
    val displayName = user?.displayName ?: "User"
    val profileImageUrl = user?.photoUrl?.toString()

    val eventsList = viewModel.eventsResponse.collectAsLazyPagingItems()
    val popularEventsState = viewModel.popularEvents.collectAsState().value
    val carouselEventsState = viewModel.carouselEvents.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))

    Scaffold(topBar = {
        TopBar(title = " 👋  Hi, $displayName!", actions = {
            IconButton(modifier = Modifier.padding(horizontal = 8.dp), onClick = {
                navController.navigate(Screen.Profile.route)
            }) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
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
        })
    }) { paddingValues ->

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

                    Spacer(modifier = Modifier.height(4.dp))

                    Header(
                        text = "Popular Events", modifier = Modifier.padding(
                            start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp
                        )
                    )

                }

                when (popularEventsState) {
                    is UiState.Idle -> {
                        viewModel.getPopularEventList()
                    }

                    is UiState.Loading -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                LottieAnimation(
                                    composition = loadingLottie,
                                    modifier = Modifier.size(180.dp),
                                    contentScale = ContentScale.Fit,
                                    iterations = LottieConstants.IterateForever
                                )
                            }
                        }
                    }

                    is UiState.Success -> {
                        item {
                            val popularEvents = popularEventsState.data.data!!.data

                            PopularEvents(
                                popularEvents, navController = navController
                            )

                        }
                    }

                    is UiState.Failed -> {
                        item {
                            Text(
                                text = popularEventsState.message ?: "Something went wrong!",
                                color = MaterialTheme.colorScheme.error)
                        }
                    }

                    else -> {}
                }

                item {

                    Spacer(modifier = Modifier.height(4.dp))

                    Header(
                        text = "Carousel Events", modifier = Modifier.padding(
                            start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp
                        )
                    )

                }

                when (carouselEventsState) {
                    is UiState.Idle -> {
                        viewModel.getCarouselEventList()
                    }

                    is UiState.Loading -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                LottieAnimation(
                                    composition = loadingLottie,
                                    modifier = Modifier.size(180.dp),
                                    contentScale = ContentScale.Fit,
                                    iterations = LottieConstants.IterateForever
                                )
                            }
                        }
                    }

                    is UiState.Success -> {
                        item {
                            val carouselEvents = carouselEventsState.data.data!!.data

                            PopularEvents(
                                carouselEvents, navController = navController
                            )

                        }
                    }

                    else -> {}
                }



                item {

                    Spacer(modifier = Modifier.height(8.dp))

                    Header(
                        text = "Upcoming Events", modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                        )
                    )
                }

                items(eventsList.itemCount) { index ->
                    val event = eventsList[index]
                    event?.let {
                        val venue =
                            if (event.details.isNotEmpty() && event.details[0].venue != null) {
                                event.details[0].venue!!.name
                            } else {
                                "Online"
                            }
                        EventCard(
                            eventName = event.name,
                            eventDate = event.from,
                            societyName = event.society.name,
                            imageUrl = event.images[0].url,
                            venue = venue,
                            onClick = {
                                navController.navigate(Screen.EventDetail.route + "/${event.id}")
                            },
                            modifier = Modifier.padding(
                                horizontal = 20.dp, vertical = 12.dp
                            )
                        )

                    }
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
                                    LottieAnimation(
                                        composition = loadingLottie,
                                        modifier = Modifier.size(180.dp),
                                        contentScale = ContentScale.Fit,
                                        iterations = LottieConstants.IterateForever
                                    )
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