package com.mobbelldev.mandirinews.ui.screen.main

import androidx.compose.runtime.Composable
import com.mobbelldev.mandirinews.ui.screen.main.content.MainScreenContent
import com.mobbelldev.mandirinews.ui.screen.main.viewmodel.MainViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(viewModel: MainViewModel = koinViewModel()) {
    MainScreenContent(
        viewModel = viewModel
    )
}