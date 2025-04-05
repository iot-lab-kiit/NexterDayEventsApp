package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import `in`.iotkiit.nexterdayevents.ui.theme.DarkBlack
import `in`.iotkiit.nexterdayevents.ui.theme.LightBlack
import `in`.iotkiit.nexterdayevents.view.util.EventTag
import `in`.iotkiit.nexterdayevents.view.util.LinkHandler


@Composable
fun TagBar(
    modifier: Modifier = Modifier,
    onTagSelected: (String?) -> Unit // returns tag like "Tech"
) {
    val allTags = remember { EventTag.values().toList() }
    var selectedTag by remember { mutableStateOf<EventTag?>(null) }
    val view = LocalView.current
    val listState = rememberLazyListState()

    val displayTags = remember(selectedTag) {
        if (selectedTag == null) allTags
        else listOf(selectedTag!!) + allTags.filter { it != selectedTag }
    }

    LaunchedEffect(selectedTag) {
        listState.animateScrollToItem(0)
        onTagSelected(selectedTag?.label) // String or null
    }

    Surface(
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .background(LightBlack)
            .fillMaxWidth()
    ) {
        LazyRow(
            state = listState,
            modifier = modifier.background(DarkBlack),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(displayTags) { tag ->
                FilterChip(
                    text = tag.label,
                    selected = selectedTag == tag,
                    onClick = {
                        LinkHandler().performHapticFeedback(view)
                        selectedTag = if (selectedTag == tag) null else tag
                    }
                )
            }
        }
    }
}
