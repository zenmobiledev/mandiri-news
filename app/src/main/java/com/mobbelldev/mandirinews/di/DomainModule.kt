package com.mobbelldev.mandirinews.di

import com.mobbelldev.mandirinews.domain.usecase.GetEverythingUseCase
import com.mobbelldev.mandirinews.domain.usecase.GetTopHeadlinesUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetTopHeadlinesUseCase(repository = get()) }
    factory { GetEverythingUseCase(repository = get()) }
}