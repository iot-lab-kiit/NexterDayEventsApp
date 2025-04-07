package `in`.iotkiit.nexterdayevents.view.components.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerComponent
import androidx.compose.ui.Alignment

@Composable
fun EventCarouselLoading(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .padding(20.dp)
            .fillMaxWidth(0.95f)
    ) {
        ShimmerComponent(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(3) {
                ShimmerComponent(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                )
                if (it != 2) {
                    Spacer(modifier = Modifier.width(10.dp))
                }
            }
        }
    }
}
