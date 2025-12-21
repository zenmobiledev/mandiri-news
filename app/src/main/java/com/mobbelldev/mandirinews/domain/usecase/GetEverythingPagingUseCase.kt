package com.mobbelldev.mandirinews.domain.usecase

import com.mobbelldev.mandirinews.domain.repository.NewsRepository

class GetEverythingPagingUseCase(private val repository: NewsRepository) {
    operator fun invoke(query: String) = repository.getEverythingPaging(query = query)
}