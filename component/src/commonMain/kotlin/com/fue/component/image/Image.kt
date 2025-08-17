package com.fue.component.image

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.fue.component.component.generated.resources.Res
import com.fue.component.component.generated.resources.icon_search_line_24
import org.jetbrains.compose.resources.painterResource


@Composable
fun ImageContainer(
    imageUri: String?,
    cornerRad: Int,
    height: Dp = 60.dp,
    width: Dp = 60.dp
) {
    val shape = RoundedCornerShape(cornerRad)
    ImageContainer(
        imageUri = imageUri,
        height = height,
        width = width,
        shape = shape,
        scale = ContentScale.Crop,
        colorFilter = null,
        filterQuality = FilterQuality.Low,
    )
}

@Composable
fun ImageContainer(
    imageUri: String?,
    cornerRad: Dp,
    height: Dp = 60.dp,
    width: Dp = 60.dp
) {
    val shape = RoundedCornerShape(cornerRad)
    ImageContainer(
        imageUri = imageUri,
        height = height,
        width = width,
        shape = shape,
        scale = ContentScale.Crop,
        colorFilter = null,
        filterQuality = FilterQuality.Low,
    )
}

@Composable
fun ImageContainer(
    imageUri: String?,
    height: Dp,
    width: Dp,
    scale: ContentScale,
    shape: Shape,
    colorFilter: ColorFilter?,
    filterQuality: FilterQuality
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalPlatformContext.current)
            .data(imageUri)
            .crossfade(false)
            .build(),
        placeholder = painterResource(Res.drawable.icon_search_line_24),
        contentDescription = null,
        contentScale = scale,
        modifier = Modifier
            .clip(shape)
            .height(height)
            .width(width),
        error = painterResource(Res.drawable.icon_search_line_24),
        alpha = 1f,
        colorFilter = colorFilter,
        filterQuality = filterQuality,
        clipToBounds = true,
    )
}