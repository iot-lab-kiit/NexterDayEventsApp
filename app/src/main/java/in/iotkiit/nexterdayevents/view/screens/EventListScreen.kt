package `in`.iotkiit.nexterdayevents.view.screens

import android.app.Activity
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.LocalContext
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
import `in`.iotkiit.nexterdayevents.view.components.core.TagBar
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.home.ImageSlider
import `in`.iotkiit.nexterdayevents.view.components.home.PopularEvents
import `in`.iotkiit.nexterdayevents.view.util.parseDate
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import retrofit2.HttpException
import java.net.UnknownHostException
import java.time.LocalDateTime

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun EventListScreen(
    navController: NavController, viewModel: EventsFetchViewModel = hiltViewModel()
) {

    val currentDate = LocalDateTime.now()
    val sevenDaysFromNow = currentDate.plusDays(7)

    val user = remember { FirebaseAuth.getInstance().currentUser }
    val displayName = user?.displayName ?: "User"
    val profileImageUrl = user?.photoUrl?.toString()

    val eventsList = viewModel.eventsResponse.collectAsLazyPagingItems()
    val popularEventsState = viewModel.popularEvents.collectAsState().value
    val carouselEventsState = viewModel.carouselEvents.collectAsState().value

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val noInternetLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.internet_error_anim))
    val noEventsLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.no_events_anim))

    val activity = (LocalContext.current as? Activity)
    BackHandler {
        activity?.finish()
    }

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
                            Log.d("Carousel Events", "$carouselEvents")

                            val filteredEvents = carouselEvents.filter { event ->
                                !parseDate(event.to).isBefore(currentDate) && !parseDate(event.to).isAfter(
                                    sevenDaysFromNow
                                )
                            }

                            if (filteredEvents.isNotEmpty()) {
                                ImageSlider(
                                    filteredEvents,
                                    navController = navController
                                )
                            } else {
                                Column(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    LottieAnimation(
                                        composition = noEventsLottie,
                                        modifier = Modifier.size(220.dp),
                                        contentScale = ContentScale.Fit,
                                        iterations = LottieConstants.IterateForever
                                    )
                                }
                            }

                        }
                    }

                    is UiState.Failed -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                LottieAnimation(
                                    composition = noInternetLottie,
                                    modifier = Modifier.size(180.dp),
                                    contentScale = ContentScale.Fit,
                                    iterations = LottieConstants.IterateForever
                                )
                            }
                        }
                    }

                    else -> {}
                }



                item {

                    Spacer(modifier = Modifier.height(24.dp))

                    Header(
                        text = "Popular Events", modifier = Modifier.padding(
                            start = 16.dp, end = 16.dp, bottom = 4.dp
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

                            if (popularEvents.isNotEmpty()) {
                                PopularEvents(
                                    popularEvents, navController = navController
                                )
                            } else {
                                Column(
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    LottieAnimation(
                                        composition = noEventsLottie,
                                        modifier = Modifier.size(220.dp),
                                        contentScale = ContentScale.Fit,
                                        iterations = LottieConstants.IterateForever
                                    )
                                }
                            }

                        }
                    }

                    is UiState.Failed -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                LottieAnimation(
                                    composition = noInternetLottie,
                                    modifier = Modifier.size(180.dp),
                                    contentScale = ContentScale.Fit,
                                    iterations = LottieConstants.IterateForever
                                )
                            }
                        }
                    }

                    else -> {}
                }

                item {

                    Spacer(modifier = Modifier.height(24.dp))

                    Header(
                        text = "Upcoming Events", modifier = Modifier.padding(
                            start = 16.dp,
                            end = 16.dp,
                            top = 16.dp,
                        )
                    )
                }

                stickyHeader {
                    TagBar(
                        onTagSelected = { tag ->

                            // Tag: "Tech", "Non-Tech", etc., or null if deselected
                            Log.d("Selected Tag", tag ?: "null")
                            // TODO: Use tag in the query
                            // api/events?page=1&field=createdAt&direction=desc&tags=hackathon
                        }
                    )
                }

                items(eventsList.itemCount) { index ->
                    val event = eventsList[index]
                    event?.let {
                        val venue = when {
                            event.details.size > 1 -> "Multiple Venue"
                            event.details.isNotEmpty() && event.details[0].venue != null -> event.details[0].venue!!.name
                            else -> "Online Event"
                        }
                        EventCard(
                            eventName = event.name,
                            eventDate = event.from,
                            societyName = event.society.name,
                            imageUrl = event.images[0].url,
                            venue = venue,
                            onClick = {
                                navController.navigate(Screen.EventDetail.route + "/${event.id}") {
                                    launchSingleTop = true
                                }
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

                        loadState.refresh is LoadState.Error -> {
                            val error = (loadState.refresh as LoadState.Error).error
                            val errorMessage = when (error) {
                                is UnknownHostException -> "No Internet Connection"
                                is HttpException -> "Server error: ${error.code()}"
                                else -> "Unexpected error: ${error.localizedMessage ?: "Unknown error"}"
                            }
                            item {
                                Text(
                                    text = errorMessage,
                                    color = Color.Red,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        loadState.append is LoadState.Error -> {
                            val appendError = (loadState.append as LoadState.Error).error
                            val appendErrorMessage = when (appendError) {
                                is UnknownHostException -> "No Internet Connection"
                                is HttpException -> "Server error: ${appendError.code()}"
                                else -> "Unexpected error: ${appendError.localizedMessage ?: "Unknown error"}"
                            }
                            item {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = appendErrorMessage,
                                        color = Color.Red,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        textAlign = TextAlign.Center
                                    )
                                    Button(onClick = { eventsList.retry() }) {
                                        Text("Retry")
                                    }
                                }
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
                                    LottieAnimation(
                                        composition = noEventsLottie,
                                        modifier = Modifier.size(180.dp),
                                        contentScale = ContentScale.Fit,
                                        iterations = LottieConstants.IterateForever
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