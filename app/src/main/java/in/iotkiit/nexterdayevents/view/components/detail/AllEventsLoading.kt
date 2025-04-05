
package `in`.iotkiit.nexterdayevents.view.components.detail
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerComponent
@Composable
fun UpcomingEventsShimmer() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        EventCardShimmer()
    }
}
@Composable
fun EventCardShimmer() {
    Surface(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            ShimmerComponent(
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                ShimmerComponent(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .height(16.dp)
                        .fillMaxWidth(0.8f)
                )
                ShimmerComponent(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .height(14.dp)
                        .fillMaxWidth(0.6f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ShimmerComponent(
                        modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    ShimmerComponent(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .height(12.dp)
                            .width(80.dp)
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ShimmerComponent(
                        modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    ShimmerComponent(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .height(12.dp)
                            .width(120.dp)
                    )
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun EventCardShimmerPreview() {
    EventCardShimmer()
}

@Preview(showBackground = true)
@Composable
fun UpcomingEventsShimmerPreview() {
    UpcomingEventsShimmer()
}