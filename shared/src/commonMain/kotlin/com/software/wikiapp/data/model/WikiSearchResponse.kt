package com.software.wikiapp.data.model

import com.software.wikiapp.domain.model.WikiSearchResult
import kotlinx.serialization.Serializable

@Serializable
data class WikiSearchResponse(
    val query: Query? = null
)

@Serializable
data class Query(
    val search: List<SearchItem> = emptyList()
)

@Serializable
data class SearchItem(
    val title: String,
    val pageid: Int,
    val snippet: String
)

fun SearchItem.toDomain() = WikiSearchResult(
    title = this.title,
    pageId = this.pageid,
    snippet = this.snippet.replace("<span class=\"searchmatch\">", "").replace("</span>", "")
)