package com.mobbelldev.mandirinews.data.mapper

import com.mobbelldev.mandirinews.data.network.TopHeadlineResponse
import com.mobbelldev.mandirinews.domain.model.TopHeadline

fun TopHeadlineResponse.toDomain(): TopHeadline {
    return TopHeadline(
        status = status,
        totalResults = totalResults,
        articles = articles?.map { it?.asArticleDomain() }
    )
}

private fun TopHeadlineResponse.ArticlesItem.asArticleDomain(): TopHeadline.ArticlesItem {
    return TopHeadline.ArticlesItem(
        source = source?.asSourceDomain(),
        author = author,
        title = title,
        description = description,
        url = url,
        urlToImage = urlToImage,
        publishedAt = publishedAt,
        content = content
    )
}

private fun TopHeadlineResponse.Source.asSourceDomain(): TopHeadline.Source {
    return TopHeadline.Source(
        id = id,
        name = name
    )
}