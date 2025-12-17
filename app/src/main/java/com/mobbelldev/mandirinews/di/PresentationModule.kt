package com.mobbelldev.mandirinews.di

import com.mobbelldev.mandirinews.ui.screen.main.viewmodel.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::MainViewModel)
}