package com.mobbelldev.mandirinews.di

import com.mobbelldev.mandirinews.data.repository.NewsRepositoryImpl
import com.mobbelldev.mandirinews.domain.repository.NewsRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<NewsRepository> {
        NewsRepositoryImpl(
            newsApi = get()
        )
    }
}