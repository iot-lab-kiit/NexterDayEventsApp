//package `in`.iotkiit.nexterdayevents.view.components.home
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.aspectRatio
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.pager.HorizontalPager
//import androidx.compose.foundation.pager.PageSize
//import androidx.compose.foundation.pager.rememberPagerState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.blur
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import coil.compose.rememberAsyncImagePainter
//import `in`.iotkiit.nexterdayevents.R
//import `in`.iotkiit.nexterdayevents.data.model.Event
//import kotlinx.coroutines.delay
//import kotlinx.coroutines.launch
//
//@Composable
//fun ImageSlider(
////    navController: NavController,
//    modifier: Modifier = Modifier
//) {
//
//    val sliderEvents: List<Event> = emptyList()
//
//    val infinitePages = List(1000) { it % sliderEvents.size }
//    val pagerState = rememberPagerState(
//        pageCount = { infinitePages.size },
//        initialPage = 500
//    )
//    val scope = rememberCoroutineScope()
//
//    LaunchedEffect(pagerState) {
//        while (true) {
//            delay(4500)
//            scope.launch {
//                val nextPage = (pagerState.currentPage + 1) % infinitePages.size
//                pagerState.animateScrollToPage(nextPage)
//            }
//        }
//    }
//
//    Box(
//        modifier = modifier
//            .fillMaxWidth()
//    ) {
//        // Horizontal Pager
//        HorizontalPager(
//            state = pagerState,
//            key = { infinitePages[it] },
//            pageSize = PageSize.Fill,
//        ) { index ->
//            val currentEvent = sliderEvents[infinitePages[index]]
//
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .clickable {
////                        navController.navigate("event-detail-route/${currentEvent.id}")
//                    }
//            ) {
//                // Blurred background image
//                Image(
//                    painter = rememberAsyncImagePainter(model = currentEvent.images.firstOrNull()?.url),
//                    contentDescription = null,
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .aspectRatio(1.4f)
//                        .blur(16.dp), // Adjust the blur radius as needed
//                    contentScale = ContentScale.FillWidth
//                )
//
//                // Original image overlay
//                Image(
//                    painter = rememberAsyncImagePainter(model = currentEvent.images.firstOrNull()?.url),
//                    contentDescription = null,
//                    modifier = Modifier
//                        .align(Alignment.Center)
//                        .fillMaxWidth()
//                        .aspectRatio(1.5f)
//                        .clip(RoundedCornerShape(8.dp)),
//                    contentScale = ContentScale.Fit // Ensure the image retains its aspect ratio
//                )
//            }
//        }
//
//        // Dots Indicator
//        Row(
//            modifier = Modifier
//                .align(Alignment.BottomCenter)
//                .padding(8.dp)
//        ) {
//            repeat(sliderEvents.size) { dotIndex ->
//                val isSelected = (pagerState.currentPage % sliderEvents.size) == dotIndex
//
//                Box(
//                    modifier = Modifier
//                        .padding(4.dp)
//                        .size(if (isSelected) 8.dp else 6.dp)
//                        .clip(RoundedCornerShape(50))
//                        .align(Alignment.CenterVertically)
//                        .background(if (isSelected) Color.White else Color.White.copy(alpha = 0.8f)),
//                )
//            }
//        }
//    }
//}