package com.software.wikiapp.data.model
import com.software.wikiapp.domain.model.TerrariaPage
import com.software.wikiapp.domain.model.TocItem
import kotlinx.serialization.Serializable

@Serializable
data class WikiResponse(
    val parse: ParseData
)

@Serializable
data class ParseData(
    val title: String,
    val text: Map<String, String>, // HTML 内容通常在 text["*"]
    val sections: List<WikiSection>
)

@Serializable
data class WikiSection(
    val toclevel: Int,
    val level: String,
    val line: String,
    val anchor: String
)
fun ParseData.toDomain(): TerrariaPage {
    return TerrariaPage(
        title = this.title,
        htmlContent = this.text["*"] ?: "",
        tableOfContents = this.sections.map { it.toDomain() }
    )
}

fun WikiSection.toDomain(): TocItem {
    return TocItem(
        level = this.toclevel,
        title = this.line, // 此时将 line 映射为更有意义的 title
        anchor = this.anchor
    )
}