package com.mobbelldev.mandirinews.data.mapper

import com.mobbelldev.mandirinews.data.network.EverythingResponse
import com.mobbelldev.mandirinews.domain.model.Everything

fun EverythingResponse.toDomain(): Everything {
    return Everything(
        status = status,
        totalResults = totalResults,
        articles = articles?.map { it?.asArticleDomain() }
    )
}

private fun EverythingResponse.ArticlesItem.asArticleDomain(): Everything.ArticlesItem {
    return Everything.ArticlesItem(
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

private fun EverythingResponse.Source.asSourceDomain(): Everything.Source {
    return Everything.Source(
        id = id,
        name = name
    )
}