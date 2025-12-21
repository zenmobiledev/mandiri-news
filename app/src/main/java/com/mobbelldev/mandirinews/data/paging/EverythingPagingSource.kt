package com.mobbelldev.mandirinews.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.mobbelldev.mandirinews.data.mapper.toDomain
import com.mobbelldev.mandirinews.data.network.NewsApi
import com.mobbelldev.mandirinews.domain.model.Everything

class EverythingPagingSource(
    private val newsApi: NewsApi,
    private val query: String,
) :
    PagingSource<Int, Everything.ArticlesItem>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Everything.ArticlesItem> {

        val page = params.key ?: 1
        val pageSize = params.loadSize

        return try {
            val response = newsApi.getEverything(
                q = query,
                page = page,
                pageSize = pageSize,
            )

            val everythingNews = response.body()?.toDomain()?.articles?.filterNotNull().orEmpty()

            LoadResult.Page(
                data = everythingNews,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (everythingNews.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Everything.ArticlesItem>): Int? =
        state.anchorPosition
}