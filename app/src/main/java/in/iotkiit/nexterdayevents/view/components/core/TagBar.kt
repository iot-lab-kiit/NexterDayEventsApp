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
    selectedTag: String?, // This is the tag from the ViewModel
    modifier: Modifier = Modifier,
    onTagSelected: (String?) -> Unit // This will update the ViewModel
) {
    val allTags = remember { EventTag.values().toList() }
    val listState = rememberLazyListState()
    val view = LocalView.current

    // Convert the String tag to EventTag object
    val selectedEventTag = remember(selectedTag) {
        if (selectedTag == null) null
        else allTags.find { it.label == selectedTag }
    }

    // Reorganize tags to show selected tag first
    val displayTags = remember(selectedEventTag) {
        if (selectedEventTag == null) allTags
        else listOf(selectedEventTag) + allTags.filter { it != selectedEventTag }
    }

    // Only scroll to beginning when tag changes
    LaunchedEffect(selectedEventTag) {
        listState.animateScrollToItem(0)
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
                    selected = selectedEventTag == tag,
                    onClick = {
                        LinkHandler().performHapticFeedback(view)
                        // Update the ViewModel's state
                        onTagSelected(if (selectedEventTag == tag) null else tag.label)
                    }
                )
            }
        }
    }
}