package com.fue.component.provider

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.dp
import com.fue.component.getScreenWidth
import com.fue.component.theme.Theme

val LocalTheme = compositionLocalOf<Theme> {
    error("LocalTheme not found")
}

val isCompact: Boolean
    @Composable
    get() = getScreenWidth() < 600.dp

val theme: Theme
    @Composable
    get() = LocalTheme.current


