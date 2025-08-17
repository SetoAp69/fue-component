package com.fue.multiplatform.mobile.dashboard.ui.screen.dashboard.view

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import com.fue.component.model.Menu
import com.fue.component.topbar.TopAppBar2

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashBoardAppbar(
    scrollBehavior: TopAppBarScrollBehavior
) {
    TopAppBar2(
        listMenu = listOf(
            Menu.MENU,
            Menu.MENU
        ),
        title = "Sliggers",
        onClickAction = {},
        showSearch = true,
        showNavigateUp = true,
        onSearch = {},
        onNavigateUp = {}
    )
}