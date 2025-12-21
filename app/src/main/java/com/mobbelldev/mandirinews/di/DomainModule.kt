package com.mobbelldev.mandirinews.di

import com.mobbelldev.mandirinews.domain.usecase.GetEverythingPagingUseCase
import com.mobbelldev.mandirinews.domain.usecase.GetTopHeadlinesPagingUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetTopHeadlinesPagingUseCase(repository = get()) }
    factory { GetEverythingPagingUseCase(repository = get()) }
}