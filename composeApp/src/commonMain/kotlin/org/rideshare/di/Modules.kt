package org.rideshare.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.rideshare.authentication.data.database.DatabaseFactory
import org.rideshare.authentication.data.database.UserDatabase
import org.rideshare.authentication.data.network.KtorRemoteUserDataSource
import org.rideshare.authentication.data.network.RemoteUserDataSource
import org.rideshare.authentication.data.repository.DefaultUserRepository
import org.rideshare.authentication.domain.UserRepository
import org.rideshare.authentication.presentation.sign_in_screen.SignInViewModel
import org.rideshare.core.data.HttpClientFactory
import org.rideshare.ride.presentation.home_screen.HomeViewModel
import org.rideshare.ride.presentation.ride_post_screen.RidePostViewModel

expect val platformModule: Module

val sharedModule = module {

    single {
        HttpClientFactory.create(get())
    }

    singleOf(::KtorRemoteUserDataSource).bind<RemoteUserDataSource>()
    singleOf(::DefaultUserRepository).bind<UserRepository>()

    single {
        get<DatabaseFactory>()
            .create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    single {
        get<UserDatabase>().authenticationDao
    }

    viewModelOf(::SignInViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::RidePostViewModel)
}