package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.ui.theme.DarkGray
import `in`.iotkiit.nexterdayevents.ui.theme.Gray
import `in`.iotkiit.nexterdayevents.ui.theme.LightBlack
import `in`.iotkiit.nexterdayevents.ui.theme.LightGray
import `in`.iotkiit.nexterdayevents.ui.theme.White
import `in`.iotkiit.nexterdayevents.ui.theme.metropolisFamily
import `in`.iotkiit.nexterdayevents.view.util.DateTimeUtil

@Composable
fun DateCard(
    isoDateTime: String,
    modifier: Modifier = Modifier
) {
    val dayOfWeek = DateTimeUtil.getDayOfWeekAbbreviation(isoDateTime) // "Sun"
    val dayOfMonth = DateTimeUtil.getDayOfMonth(isoDateTime)           // "18"
    val month = DateTimeUtil.getMonthAbbreviation(isoDateTime)         // "Jan"

    Box(
            modifier = modifier
                .border(
                    width = 2.dp,
                    color = Color(0xFF161618),
                    shape = RoundedCornerShape(10.dp)
                )
                .clip(RoundedCornerShape(10.dp))
                .background(LightBlack)
    ) {
        Column(
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = dayOfWeek,
                fontFamily = metropolisFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                modifier = Modifier
                    .background(color = Color(0xFF1A1A1C))
                    .padding(horizontal = 14.dp)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = dayOfMonth,
                fontFamily = metropolisFamily,
                color = White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
            )

            Text(
                text = month,
                fontFamily = metropolisFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                color = LightGray,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}
