package com.mobbelldev.mandirinews.domain.repository

import androidx.paging.PagingData
import com.mobbelldev.mandirinews.domain.model.Everything
import com.mobbelldev.mandirinews.domain.model.TopHeadline
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getTopHeadlinesPaging(
        country: String,
        category: String,
    ): Flow<PagingData<TopHeadline.ArticlesItem>>

    fun getEverythingPaging(query: String): Flow<PagingData<Everything.ArticlesItem>>
}