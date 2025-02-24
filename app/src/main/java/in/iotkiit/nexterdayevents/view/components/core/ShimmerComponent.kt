package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ShimmerComponent(modifier: Modifier = Modifier) {

    Box(
        modifier = modifier
            .shimmerEffect()
            .fillMaxSize(0.35f),
    )
}