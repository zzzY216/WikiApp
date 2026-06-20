package com.software.wikiapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform