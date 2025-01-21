package org.rideshare.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.rideshare.authentication.data.database.DatabaseFactory
import org.rideshare.authentication.data.database.UserDatabase
import org.rideshare.authentication.presentation.SignInViewModel

expect val platformModule: Module

val sharedModule = module {
    viewModelOf(::SignInViewModel)

    single {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    single {
        get<UserDatabase>().authenticationDao
    }
}