package `in`.iotkiit.nexterdayevents.view.components.core

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.CachePolicy
import coil.request.ImageRequest
import com.google.android.play.integrity.internal.y


@Composable
fun ShimmerImage(imgUrl: String, modifier: Modifier) {
    val showShimmer = remember { mutableStateOf(true) }

    // Create an ImageLoader with SVG support
    val imageLoader = ImageLoader.Builder(LocalContext.current)
        .components {
            add(SvgDecoder.Factory()) // Adds SVG support
        }
        .crossfade(true) // Enables crossfade animation
        .diskCachePolicy(CachePolicy.ENABLED) // Enables disk caching
        .memoryCachePolicy(CachePolicy.ENABLED) // Enables memory caching
        .build()

    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(imgUrl)
            .diskCacheKey(imgUrl) // Unique key for disk cache
            .memoryCacheKey(imgUrl) // Unique key for memory cache
            .build(),
        contentDescription = "Shimmer loading",
        imageLoader = imageLoader,
        modifier = modifier
            .background(shimmerBrush(targetValue = 1300f, showShimmer = showShimmer.value))
            .width(150.dp)
            .heightIn(min = 220.dp),
        onSuccess = { showShimmer.value = false },
        onError = { showShimmer.value = false },
        contentScale = ContentScale.Crop
    )
}

@Composable
fun shimmerBrush(showShimmer: Boolean = true, targetValue: Float = 1000f): Brush {
    return if (showShimmer) {
        val shimmerColors = listOf(
            Color.White.copy(alpha = 0.3f),
            Color.LightGray.copy(alpha = 0.2f),
            Color.White.copy(alpha = 0.3f),
        )

        val transition = rememberInfiniteTransition()
        val translateAnimation = transition.animateFloat(
            initialValue = -targetValue,
            targetValue = targetValue,
            animationSpec = infiniteRepeatable(
                animation = tween(800), repeatMode = RepeatMode.Restart
            ), label = ""
        )
        Brush.linearGradient(
            colors = shimmerColors,
            start = Offset(x = translateAnimation.value, y = 0f),
            end = Offset(x = translateAnimation.value + 300f, y = 0f)
        )
    } else {
        Brush.linearGradient(
            colors = listOf(Color.Transparent, Color.Transparent),
            start = Offset.Zero,
            end = Offset.Zero
        )
    }
}