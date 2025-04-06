package `in`.iotkiit.nexterdayevents.view.components.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerComponent

@Composable
fun EventUpcomingLoading(modifier: Modifier = Modifier) {
    repeat(2) {
        EventUpcomingLoadingItem(modifier = modifier)
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun EventUpcomingLoadingItem(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(20.dp)
            .fillMaxWidth(0.95f)
    ) {
        // Image placeholder
        ShimmerComponent(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(20.dp))
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Date + Title + Subtitle
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Larger date box
            ShimmerComponent(
                modifier = Modifier
                    .size(width = 50.dp, height = 64.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Title line
                ShimmerComponent(
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(20.dp)
                        .clip(RoundedCornerShape(64.dp))
                )
                // Subtitle line
                ShimmerComponent(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .height(16.dp)
                        .clip(RoundedCornerShape(64.dp))
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Organizer/tag line
        ShimmerComponent(
            modifier = Modifier
                .fillMaxWidth(0.4f)
                .height(16.dp)
                .clip(RoundedCornerShape(64.dp))
        )
    }
}