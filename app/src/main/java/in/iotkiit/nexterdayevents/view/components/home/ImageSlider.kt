package `in`.iotkiit.nexterdayevents.view.components.home

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.navigation.Screen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@Composable
fun ImageSlider(
    sliderEvents: List<Event>,
    modifier: Modifier = Modifier,
    navController: NavController
) {

    val infinitePages = List(1000) { it % sliderEvents.size }
    val pagerState = rememberPagerState(
        pageCount = { infinitePages.size },
        initialPage = 500
    )
    val scope = rememberCoroutineScope()

    LaunchedEffect(pagerState) {
        while (true) {
            delay(4500)
            scope.launch {
                val nextPage = (pagerState.currentPage + 1) % infinitePages.size
                pagerState.animateScrollToPage(
                    page = nextPage,
                    animationSpec = tween(
                        durationMillis = 800,
                        easing = FastOutSlowInEasing
                    )
                )
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            HorizontalPager(
                state = pagerState,
                key = { index -> "${index}-${infinitePages[index]}"},
                pageSpacing = 16.dp,
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) { index ->
                val pageOffset = (
                        (pagerState.currentPage - index) + pagerState
                            .currentPageOffsetFraction
                        ).absoluteValue

                val currentEvent = sliderEvents[infinitePages[index]]

                Surface(
                    modifier = Modifier
                        .graphicsLayer {
                            val scale = lerp(
                                start = 0.85f,
                                stop = 1f,
                                fraction = 1f - pageOffset.coerceIn(0f, 1f)
                            )
                            scaleX = scale
                            scaleY = scale
                            alpha = lerp(
                                start = 0.5f,
                                stop = 1f,
                                fraction = 1f - pageOffset.coerceIn(0f, 1f)
                            )
                        }
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable {
                            navController.navigate(Screen.EventDetail.route + "/${currentEvent.id}"){
                                launchSingleTop = true
                            }
                        },
                    shape = RoundedCornerShape(20.dp),
                    color = Color.Transparent
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(model = currentEvent.images.firstOrNull()?.url ?: R.drawable.nexterdaylogo),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }
            }
        }

        AnimatedDotsIndicator(
            totalDots = sliderEvents.size,
            selectedIndex = infinitePages[pagerState.currentPage],
            modifier = Modifier.padding(bottom = 16.dp)
        )
    }
}

@Composable
fun AnimatedDotsIndicator(
    totalDots: Int,
    selectedIndex: Int,
    modifier: Modifier = Modifier
) {
    val transition = updateTransition(targetState = selectedIndex, label = "Dots Transition")

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 0 until totalDots) {
            val scale by transition.animateFloat(
                transitionSpec = {
                    tween(durationMillis = 300, easing = FastOutSlowInEasing)
                },
                label = "Dot Scale Animation"
            ) { target ->
                if (i == target) 1.4f else 1f
            }

            val alpha by transition.animateFloat(
                transitionSpec = {
                    tween(durationMillis = 300, easing = FastOutSlowInEasing)
                },
                label = "Dot Alpha Animation"
            ) { target ->
                if (i == target) 1f else 0.6f
            }

            Box(
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .size(6.dp * scale)
                    .background(
                        color = Color.White.copy(alpha = alpha),
                        shape = RoundedCornerShape(50)
                    )
            )
        }
    }
}