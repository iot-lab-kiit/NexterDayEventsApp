package com.omsharma.eventsapp.view.components.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.data.model.EventDetails
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ImageSlider(navController: NavHostController,
                modifier: Modifier = Modifier) {

    val sliderEvents = listOf(
        EventDetails(
            id = 0,
            title = "Innovance 3.0",
            posterImage = R.drawable.poster1,
            description = "After two game-changing events, Innovance is back—bigger, bolder, and more groundbreaking! Our previous Innovance events set the bar high, with none other than Striver (Raj Vikramaditya) headlining Innovance 2.0.\nInnovance 3.0 is here to raise it even higher, bringing top-notch insights, hands-on projects, and career-shaping strategies—courtesy of IoT Lab, KIIT! Network with like-minded peers, learn from industry experts, gain hands-on experience, and boost your career prospects! Striver set the bar high last year, and this year, we’re taking it to new heights.",
            venue = "Campus 6 Auditorium",
            address = "6, Campus 15 Rd, Chandaka Industrial Estate, KIIT University, Patia, Bhubaneswar, Odisha, 751024",
            date = "Sun, 15 Dec, 2024",
            time = "10 AM onwards",
            duration = "6 hours",
            organizer = "IoT Lab",
            ticketPrice = 200,
            categories = listOf("Technology", "Innovation", "Networking"),
            contactInfo = "iot.lab@kiit.ac.in",
            isFavorite = false,
            language = "Hindi, English",
            guidelines = "1. Carry your college ID card for verification.\n" +
                    "2. Entry is restricted to registered participants and authorized personnel.\n" +
                    "3. Respect the event timings; late entries may not be entertained.\n" +
                    "4. Pre-registration is mandatory; on-spot registration depends on availability.\n" +
                    "5. Provide accurate details during registration.\n" +
                    "6. Registration fees (if applicable) are non-refundable.\n" +
                    "7. Maintain decorum and discipline throughout the event.\n" +
                    "8. Avoid any disruptive behavior or misconduct.\n" +
                    "9. Follow instructions from event coordinators and volunteers.\n" +
                    "10. Adhere to the schedule provided by the organizers."
        ),
        EventDetails(
            id = 1,
            title = "Hackathon 2024",
            posterImage = R.drawable.poster2,
            description = "Join us for Hackathon 2024, a premier event for coders, creators, and innovators! Showcase your skills, solve real-world problems, and compete for exciting prizes. Learn from experts, network with peers, and bring your ideas to life.",
            venue = "Campus 5 Auditorium",
            address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
            date = "Sat, 16 Dec, 2024",
            time = "9 AM onwards",
            duration = "8 hours",
            organizer = "KIIT Coding Club",
            ticketPrice = 150,
            categories = listOf("Coding", "Problem Solving", "Innovation"),
            contactInfo = "codingclub@kiit.ac.in",
            isFavorite = false,
            language = "English",
            guidelines = "1. Form teams of up to 4 members.\n" +
                    "2. Bring your own laptop and necessary software.\n" +
                    "3. Respect the time limits for each challenge.\n" +
                    "4. Maintain professionalism and respect towards others.\n" +
                    "5. Adhere to the rules set by the organizers."
        ),
        EventDetails(
            id = 2,
            title = "IoT Workshop",
            posterImage = R.drawable.poster3,
            description = "Dive into the fascinating world of the Internet of Things! Learn about IoT applications, build real-time projects, and gain hands-on experience with industry-standard tools. This workshop is perfect for students passionate about technology and innovation.",
            venue = "Campus 7 Seminar Hall",
            address = "KIIT University, Patia, Bhubaneswar, Odisha, 751024",
            date = "Mon, 17 Dec, 2024",
            time = "11 AM onwards",
            duration = "5 hours",
            organizer = "IoT Lab",
            ticketPrice = 100,
            categories = listOf("IoT", "Technology", "Hands-On Learning"),
            contactInfo = "iot.lab@kiit.ac.in",
            isFavorite = false,
            language = "Hindi, English",
            guidelines = "1. Bring your laptop and charger.\n" +
                    "2. Pre-install software as instructed before the event.\n" +
                    "3. Follow the hands-on exercises carefully.\n" +
                    "4. Respect the event timings.\n" +
                    "5. Ask questions and interact with trainers for better learning."
        )
    )

    // Endless scroll logic
    val infinitePages = List(1000) { it % sliderEvents.size }
    val pagerState = rememberPagerState(
        pageCount = { infinitePages.size },
        initialPage = 500
    ) // Start near the middle for smooth scrolling
    val scope = rememberCoroutineScope()

    // Auto-scroll effect
    LaunchedEffect(pagerState) {
        while (true) {
            delay(4500) // Delay for auto-scroll
            scope.launch {
                val nextPage = (pagerState.currentPage + 1) % infinitePages.size
                pagerState.animateScrollToPage(nextPage)
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
    ) {
        // Horizontal Pager
        HorizontalPager(
            state = pagerState,
            key = { infinitePages[it] },
            pageSize = PageSize.Fill,
        ) { index ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable {
                        navController.navigate("event-detail-route/${sliderEvents[infinitePages[index]].id}")
                    }
            ) {
                // Blurred background image
                Image(
                    painter = painterResource(id = sliderEvents[infinitePages[index]].posterImage),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .aspectRatio(1.4f)
                        .blur(16.dp), // Adjust the blur radius as needed
                    contentScale = ContentScale.FillWidth
                )

                // Original image overlay
                Image(
                    painter = painterResource(id = sliderEvents[infinitePages[index]].posterImage),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth()
                        .aspectRatio(1.5f)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Fit // Ensure the image retains its aspect ratio
                )
            }
        }

        // Dots Indicator
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(8.dp)
        ) {
            repeat(sliderEvents.size) { dotIndex ->
                val isSelected = (pagerState.currentPage % sliderEvents.size) == dotIndex


                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(if (isSelected) 8.dp else 6.dp)
                        .clip(RoundedCornerShape(50))
                        .align(Alignment.CenterVertically)
                        .background(if (isSelected) Color.White else Color.White.copy(alpha = 0.8f)),
                )

            }
        }
    }
}
