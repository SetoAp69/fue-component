package com.fue.multiplatform.mobile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight.Companion.W500
import androidx.compose.ui.unit.dp
import com.fue.component.provider.LocalTheme
import com.fue.component.theme.Theme
import com.fue.multiplatform.Greeting
import com.fue.multiplatform.di.initializeKoin
import com.fue.multiplatform.mobile.dashboard.navigation.AppNavHost
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import fuemultiplatform.composeapp.generated.resources.Res
import fuemultiplatform.composeapp.generated.resources.compose_multiplatform
import org.koin.compose.KoinContext

@Composable
@Preview
fun App() {
    initializeKoin()
    MaterialTheme {
        CompositionLocalProvider(
            LocalTheme provides Theme()
        ){
            KoinContext { AppNavHost() }
        }
    }
}