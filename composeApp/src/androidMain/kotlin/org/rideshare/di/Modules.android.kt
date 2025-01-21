package org.rideshare.di

import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.Module
import org.koin.dsl.module
import org.rideshare.authentication.data.database.DatabaseFactory

actual val platformModule: Module
    get() = module {
        single { DatabaseFactory(androidApplication()) }
    }