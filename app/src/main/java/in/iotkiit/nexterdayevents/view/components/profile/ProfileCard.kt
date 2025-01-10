package `in`.iotkiit.nexterdayevents.view.components.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.R
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily

@Composable
fun ProfileCard(modifier: Modifier = Modifier) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardColors(
            containerColor = Gray,
            contentColor = Color.White,
            disabledContainerColor = Gray,
            disabledContentColor = Color.White
        )
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(16.dp)
                        .size(84.dp)
                        .border(
                            width = 2.dp,
                            color = LightGray,
                            shape = CircleShape
                        )
                        .clip(CircleShape),
                    colorFilter = ColorFilter.tint(
                        color = Color.LightGray,
                        blendMode = BlendMode.ColorBurn
                    )
                )


                Column(
                    modifier = Modifier.padding(start = 8.dp),
                ) {
                    Text(
                        text = "Om Sharma",
                        modifier = Modifier.padding(4.dp),
                        fontFamily = metropolisFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = White,
                    )
                    Text(
                        text = "23053619",
                        modifier = Modifier.padding(4.dp),
                        fontSize = 14.sp,
                        fontFamily = metropolisFamily,
                        fontWeight = FontWeight.Medium,
                        color = LightGray
                    )

                }
            }
        }
    }
}