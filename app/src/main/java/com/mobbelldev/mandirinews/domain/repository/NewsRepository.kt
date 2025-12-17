package com.mobbelldev.mandirinews.domain.repository

import com.mobbelldev.mandirinews.domain.model.Everything
import com.mobbelldev.mandirinews.domain.model.TopHeadline
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getTopHeadlines(
        country: String,
        category: String,
    ): Flow<TopHeadline>

    fun getEverything(query: String): Flow<Everything>
}