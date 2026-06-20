package com.software.wikiapp.log

import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier

fun setupLogging() {
    Napier.base(DebugAntilog())
}