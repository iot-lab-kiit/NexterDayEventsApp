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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.EventCard
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.core.TagBar
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.home.EventCarouselLoading
import `in`.iotkiit.nexterdayevents.view.components.home.EventPopularLoading
import `in`.iotkiit.nexterdayevents.view.components.home.EventUpcomingLoading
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

    // Use the tag from the ViewModel
    val selectedTag by viewModel.selectedTag.collectAsState()

    // Get the appropriate event list based on tag selection
    val eventsList = if (selectedTag == null) {
        viewModel.eventsResponse.collectAsLazyPagingItems()
    } else {
        viewModel.tagEventResponse.collectAsLazyPagingItems()
    }

    // Initialize the data when the screen loads
    LaunchedEffect(Unit) {
        if (selectedTag == null) {
            viewModel.fetchAllEvents()
        }
    }

    val popularEventsState = viewModel.popularEvents.collectAsState().value
    val carouselEventsState = viewModel.carouselEvents.collectAsState().value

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
                                EventCarouselLoading()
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
                            }
                        }
                    }

                    else -> {}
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
                                EventPopularLoading()
                            }
                        }
                    }

                    is UiState.Success -> {
                        item {
                            Spacer(modifier = Modifier.height(24.dp))

                            Header(
                                text = "Popular Events", modifier = Modifier.padding(
                                    start = 16.dp, end = 16.dp, bottom = 4.dp
                                )
                            )
                        }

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
                        selectedTag = selectedTag,
                        onTagSelected = { tag ->
                            viewModel.setSelectedTag(tag)
                        }
                    )
                }

                // Display loading/error states for the current list
                when {
                    eventsList.loadState.refresh is LoadState.Loading -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                EventUpcomingLoading()
                            }
                        }
                    }

                    eventsList.loadState.refresh is LoadState.Error -> {
                        val error = (eventsList.loadState.refresh as LoadState.Error).error
                        val errorMessage = when (error) {
                            is UnknownHostException -> "No Internet Connection"
                            is HttpException -> "Server error: ${error.code()}"
                            else -> "Unexpected error: ${error.localizedMessage ?: "Unknown error"}"
                        }
                        Log.d("Error", errorMessage)
                        item {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Spacer(modifier = Modifier.height(48.dp))

                                LottieAnimation(
                                    composition = noInternetLottie,
                                    modifier = Modifier
                                        .size(160.dp),
                                    contentScale = ContentScale.Fit,
                                    iterations = LottieConstants.IterateForever
                                )

                                Text(
                                    text = "No internet connection",
                                    fontFamily = metropolisFamily,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(12.dp),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "Please check your network",
                                    fontFamily = metropolisFamily,
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    eventsList.loadState.append is LoadState.Loading -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                EventUpcomingLoading()
                            }
                        }
                    }

                    eventsList.loadState.append is LoadState.Error -> {
                        val appendError = (eventsList.loadState.append as LoadState.Error).error
                        val appendErrorMessage = when (appendError) {
                            is UnknownHostException -> "No Internet Connection"
                            is HttpException -> "Server error: ${appendError.code()}"
                            else -> "Unexpected error: ${appendError.localizedMessage ?: "Unknown error"}"
                        }
                        Log.d("Error", appendErrorMessage)
                        item {
                            Column(
                                modifier = Modifier
                                    .padding(bottom = 16.dp)
                                    .fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                IconButton(onClick = { eventsList.retry() }) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "Refresh",
                                        modifier = Modifier.size(24.dp)
                                    )
                                }

                                Text(
                                    text = "Something went wrong",
                                    fontFamily = metropolisFamily,
                                    color = White,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 17.sp,
                                    textAlign = TextAlign.Center
                                )

                                Text(
                                    text = "Tap to retry",
                                    fontFamily = metropolisFamily,
                                    color = LightGray,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 13.sp,
                                    textAlign = TextAlign.Center
                                )

                            }
                        }
                    }

                    eventsList.loadState.refresh is LoadState.NotLoading && eventsList.itemCount == 0 -> {
                        item {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                LottieAnimation(
                                    composition = noEventsLottie,
                                    modifier = Modifier.size(180.dp),
                                    contentScale = ContentScale.Fit,
                                    iterations = LottieConstants.IterateForever
                                )

                                Text(
                                    text = if (selectedTag != null) "No events found for $selectedTag" else "No upcoming events found",
                                    fontFamily = metropolisFamily,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(12.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                // Display events
                items(
                    count = eventsList.itemCount,
                    key = { index -> eventsList[index]?.id ?: index }
                ) { index ->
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
            }
        }
    }
}