package com.mobbelldev.mandirinews.domain.usecase

import com.mobbelldev.mandirinews.domain.repository.NewsRepository

class GetTopHeadlinesUseCase(private val repository: NewsRepository) {
    operator fun invoke(
        country: String,
        category: String,
    ) = repository.getTopHeadlines(
        country = country,
        category = category
    )
}