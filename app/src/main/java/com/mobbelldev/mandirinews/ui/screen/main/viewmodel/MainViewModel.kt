package com.mobbelldev.mandirinews.ui.screen.main.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mobbelldev.mandirinews.domain.model.Everything
import com.mobbelldev.mandirinews.domain.model.TopHeadline
import com.mobbelldev.mandirinews.domain.usecase.GetEverythingUseCase
import com.mobbelldev.mandirinews.domain.usecase.GetTopHeadlinesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val getTopHeadlinesUseCase: GetTopHeadlinesUseCase,
    private val getEverythingUseCase: GetEverythingUseCase,
) : ViewModel() {
    private val tag = "MainViewModel"

    private val _topHeadlineList: MutableStateFlow<List<TopHeadline.ArticlesItem?>> =
        MutableStateFlow(emptyList())
    val topHeadlineList: StateFlow<List<TopHeadline.ArticlesItem?>> = _topHeadlineList.asStateFlow()

    private val _everythingList: MutableStateFlow<List<Everything.ArticlesItem?>> =
        MutableStateFlow(emptyList())
    val everythingList: StateFlow<List<Everything.ArticlesItem?>> = _everythingList.asStateFlow()

    init {
        println("Initializing MainViewModel")
        loadTopHeadlines()
        loadEverything()
        viewModelScope.launch {
            getTopHeadlinesUseCase(country = "us", category = "business").collect {
                Log.d(tag, "Get top headline: ${it.articles}")
            }
            getEverythingUseCase(query = "Bank Mandiri").collect {
                Log.d(tag, "Get everything: $it")
            }
        }
    }

    private fun loadTopHeadlines() {
        viewModelScope.launch {
            getTopHeadlinesUseCase(
                country = "us",
                category = "business"
            ).collect {
                _topHeadlineList.value = it.articles.orEmpty()
            }
        }
    }

    private fun loadEverything() {
        viewModelScope.launch {
            getEverythingUseCase(query = "Bank Mandiri").collect {
                _everythingList.value = it.articles.orEmpty()
            }
        }
    }
}