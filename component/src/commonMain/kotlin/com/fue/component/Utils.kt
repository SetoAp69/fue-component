package com.fue.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp

@Composable
fun getScreenWidth(): Dp {
    val currentWindowWidth = LocalWindowInfo.current.containerSize.width
    val density = LocalDensity.current

    return with(density) {
        currentWindowWidth.toDp()
    }
}