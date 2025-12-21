package com.mobbelldev.mandirinews.domain.usecase

import com.mobbelldev.mandirinews.domain.repository.NewsRepository

class GetTopHeadlinesPagingUseCase(private val repository: NewsRepository) {
    operator fun invoke(
        country: String,
        category: String,
    ) = repository.getTopHeadlinesPaging(
        country = country,
        category = category
    )
}