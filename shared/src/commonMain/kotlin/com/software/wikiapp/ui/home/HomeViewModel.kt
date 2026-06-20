package com.software.wikiapp.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.software.wikiapp.domain.repository.WikiHomeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val wikiHomeRepository: WikiHomeRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<HomeState>(HomeState())
    val uiState = _uiState.asStateFlow()

    fun fetchContent() {
        viewModelScope.launch {
            try {
                val page = wikiHomeRepository.getHomePage()
                _uiState.update {
                    it.copy(terrariaPage = page)
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(errorMessage = e.message.toString())
                }
            }
        }
    }
}