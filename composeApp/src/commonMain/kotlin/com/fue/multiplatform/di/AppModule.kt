package com.fue.multiplatform.di

import com.fue.multiplatform.mobile.dashboard.ui.screen.dashboard.viewmodel.DashboardViewmodel
import com.fue.multiplatform.mobile.dashboard.ui.screen.profile.viewmodel.ProfileViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module{
    viewModel {
        ProfileViewModel(get())
    }
    viewModel {
        DashboardViewmodel()
    }
}

fun initializeKoin(){
    startKoin {
        modules(
            appModule
        )
    }
}