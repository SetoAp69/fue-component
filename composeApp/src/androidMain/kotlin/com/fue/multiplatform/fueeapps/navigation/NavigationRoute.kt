package com.fue.multiplatform.fueeapps.navigation

sealed class NavigationRoute(val route:String){
    data object FueeApp: NavigationRoute(route = "Fuee/")
}
