package com.mobbelldev.mandirinews.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.mobbelldev.mandirinews.data.network.NewsApi
import com.mobbelldev.mandirinews.data.paging.EverythingPagingSource
import com.mobbelldev.mandirinews.data.paging.TopHeadlinePagingSource
import com.mobbelldev.mandirinews.domain.model.Everything
import com.mobbelldev.mandirinews.domain.model.TopHeadline
import com.mobbelldev.mandirinews.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class NewsRepositoryImpl(private val newsApi: NewsApi) : NewsRepository {
    override fun getTopHeadlinesPaging(
        country: String,
        category: String,
    ): Flow<PagingData<TopHeadline.ArticlesItem>> {
        return Pager(
            config = PagingConfig(
                pageSize = 5,
                initialLoadSize = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                TopHeadlinePagingSource(
                    newsApi = newsApi,
                    country = country,
                    category = category
                )
            }
        ).flow
    }


    override fun getEverythingPaging(query: String): Flow<PagingData<Everything.ArticlesItem>> {
        return Pager(
            config = PagingConfig(
                pageSize = 5,
                initialLoadSize = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                EverythingPagingSource(
                    newsApi = newsApi,
                    query = query
                )
            }
        ).flow
    }
}