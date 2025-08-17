package com.fue.multiplatform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.fue.multiplatform.mobile.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "FueMultiplatform",
        alwaysOnTop = true,

    ) {
        App()
    }
}