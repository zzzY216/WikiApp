package com.software.wikiapp.di

import com.software.wikiapp.domain.repository.WikiHomeRepository
import com.software.wikiapp.domain.repository.WikiRepository
import com.software.wikiapp.domain.repository.WikiRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {
    single<WikiRepository> {
        WikiRepositoryImpl(get())
    }
    single<WikiHomeRepository> {
        WikiHomeRepository(get())
    }
}