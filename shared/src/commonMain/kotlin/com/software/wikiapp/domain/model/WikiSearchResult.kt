package com.software.wikiapp.domain.model

data class WikiSearchResult(
    val title: String,
    val pageId: Int,
    val snippet: String
)