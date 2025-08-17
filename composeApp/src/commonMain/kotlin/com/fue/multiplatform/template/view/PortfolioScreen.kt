package com.fue.multiplatform.template.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fue.multiplatform.template.viewmmodel.PortfolioViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PortfolioScreen (
    onNavigateUp:()->Unit,
    onNavigateTo:(String)->Unit
) {

    val viewModel = koinViewModel<PortfolioViewModel>()
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

}