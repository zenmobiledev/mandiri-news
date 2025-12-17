package com.mobbelldev.mandirinews.data.repository

import com.mobbelldev.mandirinews.data.mapper.toDomain
import com.mobbelldev.mandirinews.data.network.NewsApi
import com.mobbelldev.mandirinews.domain.model.Everything
import com.mobbelldev.mandirinews.domain.model.TopHeadline
import com.mobbelldev.mandirinews.domain.repository.NewsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class NewsRepositoryImpl(private val newsApi: NewsApi) : NewsRepository {
    override fun getTopHeadlines(
        country: String,
        category: String,
    ): Flow<TopHeadline> {
        return flow {
            val response = newsApi.getTopHeadlines(
                country = country,
                category = category,
            )
            if (response.isSuccessful) {
                response.body()?.toDomain()?.let {
                    emit(value = it)
                }
            }
        }.flowOn(context = Dispatchers.IO)
    }

    override fun getEverything(query: String): Flow<Everything> {
        return flow {
            val response = newsApi.getEverything(q = query)
            if (response.isSuccessful) {
                response.body()?.toDomain()?.let {
                    emit(value = it)
                }
            }
        }.flowOn(context = Dispatchers.IO)
    }
}