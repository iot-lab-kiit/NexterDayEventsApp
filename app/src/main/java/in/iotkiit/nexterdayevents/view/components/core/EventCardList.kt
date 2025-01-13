//package `in`.iotkiit.nexterdayevents.view.components.core
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.LazyRow
//import androidx.compose.foundation.lazy.items
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.unit.dp
//import `in`.iotkiit.nexterdayevents.view.components.home.EventCard
//import `in`.iotkiit.nexterdayevents.data.model.EventDetails
//
//@Composable
//fun AllEventList(
//    events: List<EventDetails>,
//    onEventClick: (Int) -> Unit,
//    onBookmarkToggle: (Int, Boolean) -> Unit,
//    modifier: Modifier = Modifier,
//    isHorizontal: Boolean = false // Parameter to determine the orientation
//) {
//
//    if (isHorizontal) {
//
//        // Vertical scroll for header and horizontal content
//        LazyColumn(
//            contentPadding = PaddingValues(bottom = 16.dp),
//            modifier = modifier
//                .fillMaxSize()
//                .background(Color.Transparent)
//        ) {
//            // Add the header at the top
//            item {
//                Header(
//                    text = "Upcoming Events",
//                    modifier = Modifier.padding(
//                        start = 16.dp,
//                        end = 16.dp,
//                        top = 16.dp,
//                        bottom = 8.dp
//                    )
//                )
//            }
//
//            // Horizontal LazyRow for scrolling event content
//            item {
//                LazyRow(
//                    contentPadding = PaddingValues(horizontal = 16.dp),
//                    modifier = Modifier.fillMaxWidth()
//                ) {
//                    items(events) { event ->
//                        EventCard(
//                            eventName = event.title,
//                            eventDate = event.date,
//                            societyName = event.organizer,
//                            bookMark = event.isFavorite,
//                            onClick = { onEventClick(event.id) },
//                            onBookmarkClick = { isBookmarked ->
//                                onBookmarkToggle(event.id, isBookmarked)
//                            },
//                            societyImage = event.posterImage,
//                            venue = event.venue,
//                            modifier = Modifier
//                                .padding(end = 16.dp)
//                                .width(200.dp) // Fix width for each card in the LazyRow
//                        )
//                    }
//                }
//            }
//        }
//    } else {
//
//        // Vertical scrolling for header and content
//        LazyColumn(
//            contentPadding = PaddingValues(bottom = 16.dp),
//            modifier = modifier.fillMaxSize()
//        ) {
//            item {
//                Header(
//                    text = "Upcoming Events",
//                    modifier = Modifier.padding(
//                        start = 16.dp,
//                        end = 16.dp,
//                        top = 16.dp,
//                        bottom = 8.dp
//                    )
//                )
//            }
//
//            items(events) { event ->
//                EventCard(
//                    eventName = event.title,
//                    eventDate = event.date,
//                    societyName = event.organizer,
//                    bookMark = event.isFavorite,
//                    onClick = { onEventClick(event.id) },
//                    onBookmarkClick = { isBookmarked ->
//                        onBookmarkToggle(event.id, isBookmarked)
//                    },
//                    societyImage = event.posterImage,
//                    venue = event.venue,
//                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 32.dp)
//                )
//            }
//        }
//    }
//}
//
