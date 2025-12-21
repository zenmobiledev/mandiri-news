package com.mobbelldev.mandirinews.ui.screen.main.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.mobbelldev.mandirinews.domain.usecase.GetEverythingPagingUseCase
import com.mobbelldev.mandirinews.domain.usecase.GetTopHeadlinesPagingUseCase

class MainViewModel(
    getTopHeadlinesPagingUseCase: GetTopHeadlinesPagingUseCase,
    getEverythingPagingUseCase: GetEverythingPagingUseCase,
) : ViewModel() {
    val topHeadlinePaging = getTopHeadlinesPagingUseCase(
        country = "us",
        category = "business"
    )

    val everythingPaging =
        getEverythingPagingUseCase(query = "Bank Mandiri").cachedIn(viewModelScope)
}