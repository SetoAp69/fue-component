package com.fue.multiplatform.mobile.dashboard.ui.screen.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import com.fue.multiplatform.mobile.dashboard.model.DashboardCallback
import com.fue.multiplatform.mobile.dashboard.ui.screen.dashboard.uistate.DashboardUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DashboardViewmodel(): ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState = _uiState.asStateFlow()

    fun init(){
        _uiState.update {
            it.copy(
                initialMessage = "Dashboard Title"
            )
        }
    }

    fun getCallback(): DashboardCallback {
        return DashboardCallback(
            onUpdateMessage = ::updateMessage
        )
    }

    private fun updateMessage(message:String){
        _uiState.update {
            it.copy(
                message = message
            )
        }
    }
}