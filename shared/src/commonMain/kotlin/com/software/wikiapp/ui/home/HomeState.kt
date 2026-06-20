package com.software.wikiapp.ui.home

import com.software.wikiapp.domain.model.TerrariaPage

data class HomeState(
    val errorMessage: String = "",
    val terrariaPage: TerrariaPage? = null
)