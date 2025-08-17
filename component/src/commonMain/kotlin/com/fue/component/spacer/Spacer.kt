package com.fue.component.spacer

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Int.HeightBox() {
    Box(
        modifier = Modifier.height(this.dp)
    )
}


@Composable
fun Int.WidthBox() {
    Box(
        modifier = Modifier.width(this.dp)
    )
}