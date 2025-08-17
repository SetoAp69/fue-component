package com.fue.multiplatform.fueeapps.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

fun NavGraphBuilder.fueeAppGraph(
    navController: NavController,
    showSnackBar: (String, Boolean) -> Unit
) {

    composable(route = NavigationRoute.FueeApp.route) {
        Column {
            Text(
                text = "Test"
            )
        }
    }
}