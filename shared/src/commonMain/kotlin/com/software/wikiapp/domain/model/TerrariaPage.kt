package com.software.wikiapp.domain.model


data class TerrariaPage(
    val title: String,
    val htmlContent: String,
    val tableOfContents: List<TocItem>
)

data class TocItem(
    val level: Int,
    val title: String,
    val anchor: String
)