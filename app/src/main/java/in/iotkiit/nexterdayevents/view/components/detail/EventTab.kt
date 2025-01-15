package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.data.model.Event
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import kotlinx.coroutines.launch

@Composable
fun EventTab(
    event: Event,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()

    // Group details by date (from field), and sort by date in ascending order
    val detailsByDate = remember(event) {
        event.details
            .groupBy { it.from?.split("T")?.first() ?: "Unknown Date" }
            .toSortedMap() // Sort dates in ascending order
    }

    // Create "Day 1", "Day 2", ... labels for the sorted dates
    val tabs = detailsByDate.keys.mapIndexed { index, _ -> "Day ${index + 1}" }
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val selectedTabIndex = remember { derivedStateOf { pagerState.currentPage } }

    Column(modifier = modifier) {
        // Static TabRow to avoid crashes
        TabRow(
            selectedTabIndex = selectedTabIndex.value,
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        ) {
            tabs.forEachIndexed { index, tabText ->
                Tab(
                    selected = selectedTabIndex.value == index,
                    onClick = {
                        scope.launch { pagerState.scrollToPage(index) }
                    },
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

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) { page ->
            val dayDetails = detailsByDate.values.toList()[page]
            Column(modifier = Modifier.fillMaxSize()) {
                dayDetails.forEach { detail ->
                    // Combine details into a list of descriptions
                    val descriptions = listOfNotNull(
                        "${detail.from} - ${detail.to}",
                        detail.about.orEmpty()
                    )
                    EventDescriptionCard(
                        icon = Icons.Outlined.Schedule,
                        iconColor = LightGray,
                        shape = RoundedCornerShape(12.dp),
                        backgroundColor = Gray,
                        label = detail.type ?: "Session",
                        descriptions = descriptions
                    )
                    detail.venue?.let {
                        EventDescriptionCard(
                            icon = Icons.Outlined.Place,
                            iconColor = LightGray,
                            shape = RoundedCornerShape(12.dp),
                            backgroundColor = Gray,
                            label = "Venue",
                            descriptions = listOf(it.name ?: "Unknown Venue")
                        )
                    }
                }
            }
        }
    }
}
