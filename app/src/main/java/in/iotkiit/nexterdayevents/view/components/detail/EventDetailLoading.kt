package `in`.iotkiit.nexterdayevents.view.components.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.view.components.core.ShimmerComponent

@Composable
fun EventDetailLoading(
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top,
        modifier = modifier
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        ShimmerComponent(
            modifier = Modifier
                .padding(vertical = 24.dp, horizontal = 8.dp)
                .clip(RoundedCornerShape(16.dp))
                .height(300.dp)
                .fillMaxWidth()
        )

        ShimmerComponent(
            modifier = Modifier
                .padding(4.dp)
                .clip(RoundedCornerShape(64.dp))
                .height(24.dp)
                .fillMaxWidth(0.3f)
        )

        ShimmerComponent(
            modifier = Modifier
                .padding(4.dp)
                .clip(RoundedCornerShape(64.dp))
                .height(24.dp)
                .fillMaxWidth(0.6f)
        )


        ShimmerComponent(
            modifier = Modifier
                .padding(4.dp)
                .clip(RoundedCornerShape(64.dp))
                .height(24.dp)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(28.dp))

        ShimmerComponent(
            modifier = Modifier
                .padding(4.dp)
                .clip(RoundedCornerShape(16.dp))
                .height(84.dp)
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(28.dp))

        ShimmerComponent(
            modifier = Modifier
                .padding(4.dp)
                .clip(RoundedCornerShape(64.dp))
                .height(24.dp)
                .fillMaxWidth(0.5f)
        )

        Spacer(modifier = Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ShimmerComponent(
                modifier = Modifier
                    .padding(4.dp)
                    .clip(RoundedCornerShape(64.dp))
                    .height(24.dp)
                    .fillMaxWidth()
                    .weight(1f)
            )

            ShimmerComponent(
                modifier = Modifier
                    .padding(4.dp)
                    .clip(RoundedCornerShape(64.dp))
                    .height(24.dp)
                    .fillMaxWidth()
                    .weight(0.25f)
            )
        }
    }
}