package com.mobbelldev.mandirinews.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.mobbelldev.mandirinews.data.mapper.toDomain
import com.mobbelldev.mandirinews.data.network.NewsApi
import com.mobbelldev.mandirinews.domain.model.TopHeadline

class TopHeadlinePagingSource(
    private val country: String,
    private val category: String,
    private val newsApi: NewsApi,
) :
    PagingSource<Int, TopHeadline.ArticlesItem>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, TopHeadline.ArticlesItem> {
        val page = params.key ?: 1
        val pageSize = params.loadSize

        return try {
            val response = newsApi.getTopHeadlines(
                country = country,
                category = category,
                page = page,
                pageSize = pageSize
            )

            val topHeadlineNews = response.body()?.toDomain()?.articles?.filterNotNull().orEmpty()

            LoadResult.Page(
                data = topHeadlineNews,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (topHeadlineNews.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, TopHeadline.ArticlesItem>): Int? =
        state.anchorPosition
}