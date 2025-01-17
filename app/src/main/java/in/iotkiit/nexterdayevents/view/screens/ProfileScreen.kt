package `in`.iotkiit.nexterdayevents.view.screens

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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.google.firebase.auth.FirebaseAuth
import `in`.iotkiit.nexterdayevents.navigation.Screen
import `in`.iotkiit.nexterdayevents.ui.theme.Purple
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.view.components.core.EventCard
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.components.core.PrimaryButton
import `in`.iotkiit.nexterdayevents.view.components.core.TopBar
import `in`.iotkiit.nexterdayevents.view.components.profile.ProfileCardWithShimmer
import `in`.iotkiit.nexterdayevents.vm.EventsFetchViewModel

@Composable
fun ProfileScreen(
    navController: NavController, onBackClick: () -> Unit, onLogOutClick: () -> Unit = {},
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
            color = MaterialTheme.colorScheme.surfaceContainerLowest
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.Top
            ) {
                ProfileCardWithShimmer(userName = userName, userEmail = userEmail, imgUrl = image)

                Header(
                    text = "Joined Events",
                    modifier = Modifier.padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp,
                    )
                )

                LazyRow(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .background(Color.Transparent)
                        .fillMaxWidth()
                        .height(200.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(joinedEventsList.itemCount) { index ->
                        val event = joinedEventsList[index]
                        if (event != null) {
                            EventCard(
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .width(240.dp),
                                eventName = event.name,
                                eventDate = event.from,
                                societyName = event.society.name,
                                imageUrl = event.images[0].url,
                                onClick = {
                                    navController.navigate(Screen.EventDetail.route + "/${event.id}")
                                },
                                venue = event.details.getOrNull(0)?.venue?.name ?: "N/A"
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

                            loadState.refresh is LoadState.NotLoading && joinedEventsList.itemCount == 0 -> {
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

                Header(
                    text = "Favourite Events",
                    modifier = Modifier.padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 16.dp,
                    )
                )

                LazyRow(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .background(Color.Transparent)
                        .fillMaxWidth()
                        .height(200.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(favouriteEventsList.itemCount) { index ->
                        val event = favouriteEventsList[index]
                        if (event != null) {
                            EventCard(
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .width(240.dp),
                                eventName = event.name,
                                eventDate = event.from,
                                societyName = event.society.name,
                                imageUrl = event.images[0].url,
                                onClick = {
                                    navController.navigate(Screen.EventDetail.route + "/${event.id}")
                                },
                                venue = event.details.getOrNull(0)?.venue?.name ?: "N/A"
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

                            loadState.refresh is LoadState.NotLoading && favouriteEventsList.itemCount == 0 -> {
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
                                            text = "No favourite events.",
                                            modifier = Modifier.padding(top = 16.dp),
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }
                            }
                        }
                    }
                }


                PrimaryButton(
                    onClick = {
                        try {
                            auth.signOut()
                            onLogOutClick()
                        } catch (e: Exception) {
                            Toast.makeText(context, "Logout Failed", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    text = "Logout",
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = White,
                        containerColor = Purple,
                        disabledContainerColor = Purple.copy(alpha = 0.5f),
                        disabledContentColor = White.copy(alpha = 0.5f)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                PrimaryButton(
                    onClick = {
                        navController.navigate(Screen.ParticipantForm.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    text = "Update Details",
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        contentColor = White,
                        containerColor = Purple,
                        disabledContainerColor = Purple.copy(alpha = 0.5f),
                        disabledContentColor = White.copy(alpha = 0.5f)
                    )
                )
            }

        }
    }

}
