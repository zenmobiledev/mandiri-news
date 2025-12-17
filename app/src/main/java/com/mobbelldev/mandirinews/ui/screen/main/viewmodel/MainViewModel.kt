package com.mobbelldev.mandirinews.ui.screen.main.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mobbelldev.mandirinews.domain.usecase.GetEverythingUseCase
import com.mobbelldev.mandirinews.domain.usecase.GetTopHeadlinesUseCase
import kotlinx.coroutines.launch

class MainViewModel(
    private val getTopHeadlinesUseCase: GetTopHeadlinesUseCase,
    private val getEverythingUseCase: GetEverythingUseCase,
) : ViewModel() {
    private val tag = "MainViewModel"

    init {
        println("Initializing MainViewModel")
        viewModelScope.launch {
            getTopHeadlinesUseCase(
                country = "us",
                category = "business"
            ).collect {
                Log.d(tag, "Get top headlines: $it")
            }

            getEverythingUseCase(query = "Bank Mandiri").collect {
                Log.d(tag, "Get everything: $it")
            }
        }
    }
}