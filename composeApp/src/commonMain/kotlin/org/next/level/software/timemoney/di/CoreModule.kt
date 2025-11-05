package org.next.level.software.timemoney.di

import org.koin.dsl.module
import org.next.level.software.timemoney.features.core.store.AppStore

val coreModule = module {
    single { AppStore() }
}