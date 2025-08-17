package com.fue.multiplatform.mobile.dashboard.ui.screen.profile.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fue.multiplatform.mobile.dashboard.navigation.NavigationRoute
import com.fue.multiplatform.mobile.dashboard.ui.screen.profile.viewmodel.ProfileViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileScreen (
    onNavigateTo:(String)->Unit,
    onNavigateUp:(String)->Unit
) {
    val viewModel: ProfileViewModel = koinViewModel()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value

    LaunchedEffect(Unit){
        viewModel.init()
    }

    Scaffold { innerPadding->
        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
            ,
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Profile",
            )
            Text(
                text = "Message : ${uiState.message}",
            )
            Spacer(
                modifier = Modifier.padding(15.dp)
            )
            Button(
                onClick = {
                    onNavigateTo(NavigationRoute.Dashboard.route)
                },
            ){
                Text(
                    text = "To Dashboard"
                )
            }
        }

    }
}