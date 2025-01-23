package org.rideshare.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.rideshare.authentication.data.database.DatabaseFactory
import org.rideshare.authentication.data.database.UserDatabase
import org.rideshare.authentication.data.repository.AuthenticationRepository
import org.rideshare.authentication.domain.UserRepository
import org.rideshare.authentication.presentation.SignInViewModel

expect val platformModule: Module

val sharedModule = module {

    singleOf(::AuthenticationRepository).bind<UserRepository>()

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