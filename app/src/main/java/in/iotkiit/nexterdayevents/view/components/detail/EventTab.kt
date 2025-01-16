package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color.Companion.DarkGray
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.components.core.Header
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil
import `in`.iotkiit.nexterdayevents.view.util.calculateEventDuration
import `in`.iotkiit.nexterdayevents.view.util.calculateEventHours
import kotlinx.coroutines.launch

@Composable
fun EventTab(
    event: Event?, // Make event nullable for better error handling
    modifier: Modifier = Modifier
) {
    // Handle event details safely, check for nulls
    val eventDuration = event?.calculateEventDuration() ?: 0
    val tabs = mutableListOf<String>()
    val pagerState = rememberPagerState(pageCount = { eventDuration })
    val scope = rememberCoroutineScope()

    // Prepare tabs with date only if the day contains data
    event?.details?.forEachIndexed { index, dayDetails ->
        if (dayDetails.from != null) {
            val formattedDate =
                DateTimeUtil.getDayOfMonth(dayDetails.from!!) + " " + DateTimeUtil.getMonthAbbreviation(
                    dayDetails.from!!
                )
            tabs.add(formattedDate)
        }
    }

    // Prevent crashing if no tabs exist
    if (tabs.isEmpty()) return

    // If there's only one tab, don't show HorizontalPager
    if (tabs.size == 1) {
        val dayDetails = event?.details?.getOrNull(0)

        Surface(
            modifier = modifier
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.background),
        ) {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                // Display event details for the single day
                dayDetails?.let {
                    val timeDescription =
                        "${it.from?.let { DateTimeUtil.getFormattedTime(it) }} - ${
                            it.to?.let { DateTimeUtil.getFormattedTime(it) }
                        }"
                    val eventHours = event.calculateEventHours().toString().plus(" hours")

                    // Description Section
                    if (!it.about.isNullOrEmpty()) {
                        Header(text = "Description")
                        Spacer(modifier = Modifier.height(20.dp))
                        TextBody(it.about)
                    }

                    // Event time card
                    EventDescriptionCard(
                        icon = Icons.Outlined.Schedule,
                        iconColor = White,
                        shape = RoundedCornerShape(12.dp),
                        backgroundColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        label = "Time",
                        descriptions = listOf(timeDescription)
                    )

                    // Event duration card
                    EventDescriptionCard(
                        icon = Icons.Outlined.Timer,
                        iconColor = White,
                        shape = RoundedCornerShape(12.dp),
                        backgroundColor = DarkGray,
                        label = "Duration",
                        descriptions = listOf(eventHours)
                    )
                }
            }
        }
    } else {
        Surface(
            modifier = modifier
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.background),
        ) {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                // Tab row for event days
                TabRow(
                    selectedTabIndex = pagerState.currentPage,
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentColor = MaterialTheme.colorScheme.onBackground
                ) {
                    tabs.forEachIndexed { index, tabText ->
                        Tab(
                            selected = pagerState.currentPage == index,
                            onClick = { scope.launch { pagerState.scrollToPage(index) } },
                            text = {
                                Text(
                                    text = tabText,
                                    fontFamily = metropolisFamily,
                                    fontSize = 14.sp
                                )
                            }
                        )
                    }
                }

                // HorizontalPager to display content for each day
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                ) { page ->

                    // Safely get event details for the current day (page)
                    val dayDetails = event?.details?.getOrNull(page)

                    if (dayDetails != null) {
                        Column(modifier = Modifier.fillMaxSize()) {

                            // Format time range for the event (from - to)
                            val timeDescription =
                                "${dayDetails.from?.let { DateTimeUtil.getFormattedTime(it) }} - ${
                                    dayDetails.to?.let { DateTimeUtil.getFormattedTime(it) }
                                }"

                            // Calculate event duration in hours
                            val eventHours = event.calculateEventHours().toString().plus(" hours")

                            // Description Section
                            if (!dayDetails.about.isNullOrEmpty()) {
                                Header(text = "Description")
                                Spacer(modifier = Modifier.height(20.dp))
                                TextBody(dayDetails.about)
                            }

                            // Event time card
                            EventDescriptionCard(
                                icon = Icons.Outlined.Schedule,
                                iconColor = White,
                                shape = RoundedCornerShape(12.dp),
                                backgroundColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                                label = "Time",
                                descriptions = listOf(timeDescription)
                            )

                            // Event duration card
                            EventDescriptionCard(
                                icon = Icons.Outlined.Timer,
                                iconColor = White,
                                shape = RoundedCornerShape(12.dp),
                                backgroundColor = DarkGray,
                                label = "Duration",
                                descriptions = listOf(eventHours)
                            )

                        }
                    } else {
                        // Fallback message for missing details
                        Text(
                            text = "No details available for this day",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }
        }
    }
}