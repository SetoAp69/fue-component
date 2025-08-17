package com.fue.multiplatform.mobile.dashboard.model

data class DashboardCallback(
    val onRefresh: () -> Unit = {},
    val onUpdateMessage: (String) -> Unit = {}
)
