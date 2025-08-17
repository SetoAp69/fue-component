package com.fue.multiplatform.mobile.dashboard.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.fue.multiplatform.mobile.dashboard.ui.screen.dashboard.view.DashboardScreen
import com.fue.multiplatform.mobile.dashboard.ui.screen.profile.view.ProfileScreen


fun NavGraphBuilder.dashboardGraph(
    navController: NavController,
) {
    composable(
        route = NavigationRoute.Dashboard.route
    ) {
        DashboardScreen(
            onNavigateTo = {
                navController.navigate(it)
            },
            onNavigateUp = {
                navController.popBackStack()
            }
        )
    }

    composable(
        route = NavigationRoute.Profile.route,
        arguments = listOf(
            navArgument("msg"){
                NavType.StringType
            }
        )
    ) {
        ProfileScreen(
            onNavigateTo = {
                navController.navigate(it)
            },
            onNavigateUp = {
                navController.popBackStack()
            }
        )
    }
}