package com.software.wikiapp.data.remote

import com.software.wikiapp.data.model.WikiResponse
import com.software.wikiapp.data.model.WikiSearchResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter


class TerrariaApiService(private val client: HttpClient) {
    suspend fun getMainPage(): WikiResponse {
        return client.get("zh/api.php") {
            parameter("action", "parse")
            parameter("page", "Terraria_Wiki")
            parameter("format", "json")
            parameter("prop", "text|sections")
        }.body()
    }
    suspend fun fetchSearch(query: String): WikiSearchResponse {
        return client.get("zh/api.php") {
            parameter("action", "query")
            parameter("list", "search")
            parameter("srsearch", query)
            parameter("format", "json")
            parameter("origin", "*")
        }.body()
    }
}