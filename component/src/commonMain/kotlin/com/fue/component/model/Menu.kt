package com.fue.component.model

import com.fue.component.component.generated.resources.Res
import com.fue.component.component.generated.resources.icon_arrow_back_24
import com.fue.component.component.generated.resources.icon_menu_line_24
import com.fue.component.component.generated.resources.icon_search_line_24
import org.jetbrains.compose.resources.DrawableResource


enum class Menu(
    val icon: DrawableResource,
    val title: String = "",
) {
    MENU(
        icon = Res.drawable.icon_menu_line_24,
        title = "Menu"
    ),
    SEARCH(
        icon = Res.drawable.icon_search_line_24,
        title = "Search"
    ),
    NAVIGATE_UP(
        icon = Res.drawable.icon_arrow_back_24,
        title = "Navigate Up"
    )
}