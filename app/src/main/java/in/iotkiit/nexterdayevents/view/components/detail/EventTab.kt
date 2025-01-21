package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Directions
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.outlined.Videocam
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.DarkGray
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightBlack
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil
import `in`.iotkiit.nexterdayevents.view.util.LinkMethod
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.temporal.ChronoUnit.HOURS

@Composable
fun EventTab(
    event: Event?,
    modifier: Modifier = Modifier
) {
    // Filter and sort details where no event is defined
    val filteredDetails = event?.details
        ?.filter { !it.name.isNullOrEmpty() || !it.about.isNullOrEmpty() }
        ?.sortedBy { it.from } // Sort by ascending order of 'from' date
        ?: return

    if (filteredDetails.isEmpty()) return

    val pagerState = rememberPagerState(pageCount = { filteredDetails.size })
    val scope = rememberCoroutineScope()


    Surface(
        modifier = modifier
            .border(
                width = 2.dp,
                color = Gray,
                shape = RoundedCornerShape(20.dp)
            )
            .clip(RoundedCornerShape(20.dp))
            .background(Color.LightGray)
    ) {
        Column(
            modifier = modifier.fillMaxSize()
        ) {

            TabRow(
                selectedTabIndex = pagerState.currentPage,
                modifier = Modifier.fillMaxWidth(),
                containerColor = LightBlack,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                filteredDetails.forEachIndexed { index, detail ->
                    Tab(
                        selected = pagerState.currentPage == index,
                        onClick = { scope.launch { pagerState.scrollToPage(index) } },
                        text = {
                            Text(
                                text = detail.from?.let { date ->
                                    "${DateTimeUtil.getDayOfMonth(date)} ${
                                        DateTimeUtil.getMonthAbbreviation(
                                            date
                                        )
                                    }"
                                } ?: "Day ${index + 1}",
                                fontFamily = metropolisFamily,
                                fontSize = 14.sp
                            )
                        }
                    )
                }
            }

            HorizontalPager(
                userScrollEnabled = false,
                state = pagerState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) { page ->
                val dayDetails = filteredDetails[page]

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    dayDetails.name?.let { name ->
                        Text(
                            text = name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            fontFamily = metropolisFamily,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }

                    // Description
                    if (!dayDetails.about.isNullOrEmpty()) {
                        Text(
                            text = "Description",
                            modifier = Modifier.padding(top = 4.dp),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            fontFamily = metropolisFamily,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = dayDetails.about,
                            fontSize = 14.sp,
                            fontFamily = metropolisFamily,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                        )
                    }

                    // Time
                    val timeDescription = buildString {
                        dayDetails.from?.let { append(DateTimeUtil.getFormattedTime(it)) }
                        append(" - ")
                        dayDetails.to?.let { append(DateTimeUtil.getFormattedTime(it)) }
                    }

                    EventDescriptionCard(
                        icon = Icons.Outlined.Schedule,
                        iconColor = White,
                        shape = RoundedCornerShape(16.dp),
                        backgroundColor = DarkGray,
                        label = "Time",
                        descriptions = listOf(timeDescription)
                    )


                    dayDetails.from?.let { start ->
                        dayDetails.to?.let { end ->
                            val duration = HOURS.between(
                                Instant.parse(start).atZone(ZoneId.systemDefault()),
                                Instant.parse(end).atZone(ZoneId.systemDefault())
                            )

                            EventDescriptionCard(
                                icon = Icons.Outlined.Timer,
                                iconColor = White,
                                shape = RoundedCornerShape(16.dp),
                                backgroundColor = DarkGray,
                                label = "Duration",
                                descriptions = listOf("$duration hours")
                            )
                        }
                    }

                    dayDetails.venue.let { venue ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if(venue == null) {
                                EventDescriptionCard(
                                    icon = Icons.Outlined.Videocam,
                                    iconColor = White,
                                    shape = RoundedCornerShape(16.dp),
                                    backgroundColor = DarkGray,
                                    label = "Venue",
                                    descriptions = listOf("Online Event"),
                                    venueIcon = Icons.Outlined.Directions,
                                    linkMethod = LinkMethod.MAP,
                                    mapsUrl = null
                                )
                            }
                            else {
                                EventDescriptionCard(
                                    icon = Icons.Outlined.LocationOn,
                                    iconColor = White,
                                    shape = RoundedCornerShape(16.dp),
                                    backgroundColor = DarkGray,
                                    label = "Venue",
                                    descriptions = listOf(venue.name),
                                    venueIcon = Icons.Outlined.Directions,
                                    linkMethod = LinkMethod.MAP,
                                    mapsUrl = venue.mapUrl
                                )
                            }

                        }
                    }

                }
            }

        }
    }
}