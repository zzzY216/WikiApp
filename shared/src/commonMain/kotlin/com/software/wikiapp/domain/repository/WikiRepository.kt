package com.software.wikiapp.domain.repository

import com.software.wikiapp.data.model.toDomain
import com.software.wikiapp.data.remote.TerrariaApiService
import com.software.wikiapp.domain.model.WikiSearchResult

interface WikiRepository {
    suspend fun searchWiki(query: String): List<WikiSearchResult>
}

class WikiRepositoryImpl(
    private val apiService: TerrariaApiService
) : WikiRepository {
    override suspend fun searchWiki(query: String): List<WikiSearchResult> {
        return try {
            val response = apiService.fetchSearch(query)
            return response.query?.search?.map { it.toDomain() } ?: emptyList()
        } catch (e: Exception) {
            // 企业级开发中这里应该有更完善的错误处理
            emptyList()
        }
    }
}