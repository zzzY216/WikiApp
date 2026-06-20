package com.software.wikiapp.di

import org.koin.core.context.startKoin

fun initKoin() {
    startKoin {
        modules(networkModule, repositoryModule, viewModelModule)
    }
}