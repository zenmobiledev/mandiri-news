package com.mobbelldev.mandirinews.domain.usecase

import com.mobbelldev.mandirinews.domain.repository.NewsRepository

class GetEverythingUseCase(private val repository: NewsRepository) {
    operator fun invoke(query: String) = repository.getEverything(query = query)
}