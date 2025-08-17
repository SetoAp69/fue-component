package com.fue.multiplatform.fueeapps.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
) {
    val snackBarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    fun showSnackBar(msg: String, isShow: Boolean) {
        coroutineScope.launch {
            snackBarHostState.showSnackbar(
                message = msg
            )
        }
    }

    NavHost(
        navController = navController,
        startDestination = NavigationRoute.FueeApp.route
    ) {
        fueeAppGraph(
            navController = navController,
            showSnackBar = ::showSnackBar
        )
    }


}