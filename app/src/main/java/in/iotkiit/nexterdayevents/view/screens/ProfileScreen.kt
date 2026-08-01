package `in`.iotkiit.nexterdayevents.view.screens

import android.util.Log
import android.widget.Toast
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.EventCard
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.ReloadCard
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.ProfileCardWithShimmer
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel
import retrofit2.HttpException
import java.net.UnknownHostException

@Composable
fun ProfileScreen(
    navController: NavController,
    onBackClick: () -> Unit,
    onLogOutClick: () -> Unit = {},
    eventsViewModel: EventsFetchViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()
    val currentUser = auth.currentUser

    val userName = currentUser?.displayName ?: "KIIT Student"
    val userEmail = currentUser?.email ?: "No Email"
    val image = currentUser?.photoUrl?.toString() ?: "drawable://profile"

    val joinedEventsList = eventsViewModel.joinedEventsState.collectAsLazyPagingItems()
    val favouriteEventsList = eventsViewModel.fetchFavoriteEventsState.collectAsLazyPagingItems()
    val viewedEventsList by eventsViewModel.viewedEvents.collectAsState()

    val loadingLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
    val noEventsLottie by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.no_events_anim))

    LaunchedEffect(Unit) {
        eventsViewModel.fetchJoinedEvents()
        eventsViewModel.fetchFavoriteEvents()
    }

    Scaffold(topBar = {
        TopBar(
            title = "Profile",
            modifier = Modifier,
            navigationIcon = {
                IconButton(onClick = {
                    onBackClick()
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = null
                    )
                }
            },
        )
    }) { innerPadding ->

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = DarkBlack
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.Top
            ) {
                ProfileCardWithShimmer(
                    userName = userName,
                    userEmail = userEmail,
                    imgUrl = image,
                    navController = navController
                )

                /*
                Header(
                    text = "Joined Events",
                    modifier = Modifier.padding(
                        top = 16.dp,
                        start = 16.dp,
                        end = 16.dp
                    )
                )

                //joined events row
                LazyRow(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .background(Color.Transparent)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(joinedEventsList.itemCount) { index ->
                        val event = joinedEventsList[index]
                        if (event != null) {
                            val venue = when {
                                event.details.size > 1 -> "Multiple Venue"
                                event.details.isNotEmpty() && event.details[0].venue != null -> event.details[0].venue!!.name
                                else -> "Online Event"
                            }
                            EventCard(
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .width(240.dp),
                                eventName = event.name,
                                eventStartDate = event.from,
                                eventEndDate = event.to,
                                societyName = event.society.name,
                                imageUrl = event.images.firstOrNull()?.url ?: R.drawable.nexterdaylogo,
                                onClick = {
                                    navController.navigate(Screen.EventDetail.route + "/${event.id}")
                                },
                                venue = venue
                            )
                        }
                    }

                    joinedEventsList.apply {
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
                                            iterations = LottieConstants.IterateForever,
                                            speed = 1.5f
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
                                    Log.d("Error", errorMessage)
                                        ReloadCard(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .weight(1f),
                                            tint = Color.Yellow
                                        ) { joinedEventsList.retry() }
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
                                    Log.d("Error", appendErrorMessage)
                                    ReloadCard(
                                        modifier = Modifier.weight(1f)
                                    ) { joinedEventsList.retry() }
                                }
                            }

                            loadState.refresh is LoadState.NotLoading && joinedEventsList.itemCount == 0 -> {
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
                                            iterations = LottieConstants.IterateForever,
                                            speed = 1.5f
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))
                */

                Header(
                    text = "Recently Viewed",
                    modifier = Modifier.padding(
                        top = 16.dp,
                        start = 16.dp,
                        end = 16.dp
                    )
                )

                // Recently Viewed events row
                LazyRow(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .background(Color.Transparent)
                        .fillMaxWidth(),
                    horizontalArrangement = if (viewedEventsList.size <= 1) Arrangement.Center else Arrangement.Start,
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    if (viewedEventsList.isEmpty()) {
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
                                    iterations = LottieConstants.IterateForever,
                                    speed = 1.5f
                                )
                                Text(
                                    text = "No viewed events yet.",
                                    color = Color.Gray,
                                    fontFamily = metropolisFamily,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                        }
                    } else {
                        items(viewedEventsList.size) { index ->
                            val event = viewedEventsList[index]
                            val venue = when {
                                (event.details?.size ?: 0) > 1 -> "Multiple Venue"
                                !event.details.isNullOrEmpty() && event.details[0].venue != null -> event.details[0].venue!!.name
                                else -> "Online Event"
                            }
                            EventCard(
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .width(240.dp),
                                eventName = event.name,
                                eventStartDate = event.from,
                                eventEndDate = event.to,
                                societyName = event.society?.name ?: "Unknown",
                                imageUrl = event.images?.getOrNull(0)?.url ?: "",
                                onClick = {
                                    navController.navigate(Screen.EventDetail.route + "/${event.id}")
                                },
                                venue = venue
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Header(
                    text = "Favourite Events",
                    modifier = Modifier.padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp
                    )
                )

                //favorite row
                LazyRow(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .background(Color.Transparent)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(favouriteEventsList.itemCount) { index ->
                        val event = favouriteEventsList[index]
                        if (event != null) {
                            val venue = when {
                                event.details.size > 1 -> "Multiple Venue"
                                event.details.isNotEmpty() && event.details[0].venue != null -> event.details[0].venue!!.name
                                else -> "Online Event"
                            }
                            EventCard(
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .width(240.dp),
                                eventName = event.name,
                                eventStartDate = event.from,
                                eventEndDate = event.to,
                                societyName = event.society.name,
                                imageUrl = event.images.firstOrNull()?.url ?: R.drawable.nexterdaylogo,
                                onClick = {
                                    navController.navigate(Screen.EventDetail.route + "/${event.id}")
                                },
                                venue = venue
                            )
                        }
                    }

                    favouriteEventsList.apply {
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
                                            iterations = LottieConstants.IterateForever,
                                            speed = 1.5f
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
                                Log.d("Error", errorMessage)
                                item {
                                    ReloadCard(
                                        tint = Color.Yellow,
                                        modifier = Modifier.weight(1f)
                                    ) { favouriteEventsList.retry() }
                                }
                            }

                            loadState.append is LoadState.Error -> {
                                val appendError = (loadState.append as LoadState.Error).error
                                val appendErrorMessage = when (appendError) {
                                    is UnknownHostException -> "No Internet Connection"
                                    is HttpException -> "Server error: ${appendError.code()}"
                                    else -> "Unexpected error: ${appendError.localizedMessage ?: "Unknown error"}"
                                }
                                Log.d("Error", appendErrorMessage)
                                item {
                                    ReloadCard(
                                        modifier = Modifier.weight(1f)
                                    ) { favouriteEventsList.retry() }
                                }
                            }

                            loadState.refresh is LoadState.NotLoading && favouriteEventsList.itemCount == 0 -> {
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

                Column(
                    modifier = Modifier.padding(top = 48.dp),
                    verticalArrangement = Arrangement.Bottom,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Coded with ❤\uFE0F and ☕ by IoT Lab",
                        fontSize = 12.sp,
                        color = LightGray,
                        fontFamily = metropolisFamily,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(8.dp)
                    )
                    PrimaryButton(
                        onClick = {
                            try {
                                eventsViewModel.clearViewedEvents()
                                onLogOutClick()
                            } catch (e: Exception) {
                                Toast.makeText(context, "Logout Failed", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier
                            .padding(vertical = 20.dp, horizontal = 20.dp)
                            .fillMaxWidth(),
                        text = "Logout",
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            contentColor = White,
                            containerColor = Color.Red.copy(0.69f),
                            disabledContainerColor = Purple.copy(alpha = 0.5f),
                            disabledContentColor = White.copy(alpha = 0.5f)
                        )
                    )
                }
            }
        }
    }
}
