package com.fue.multiplatform.mobile.dashboard.navigation

sealed class NavigationRoute(val route:String){
    data object Dashboard: NavigationRoute(route = "dashboard")
    data object Profile: NavigationRoute(route = "dashboard/profile/{msg}"){
        fun navigate(msg:String):String{
            return  "dashboard/profile/$msg"
        }
    }
}