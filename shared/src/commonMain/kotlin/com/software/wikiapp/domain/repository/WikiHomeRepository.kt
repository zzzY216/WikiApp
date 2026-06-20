package com.software.wikiapp.domain.repository

import com.software.wikiapp.data.model.toDomain
import com.software.wikiapp.data.remote.TerrariaApiService
import com.software.wikiapp.domain.model.TerrariaPage

class WikiHomeRepository(private val apiService: TerrariaApiService) {
    suspend fun getHomePage(): TerrariaPage {
        val response = apiService.getMainPage()
        // 在这里进行转换
        return response.parse.toDomain()
    }
}