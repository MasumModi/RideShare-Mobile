package org.rideshare

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.rideshare.di.initKoin

class RideShareApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@RideShareApplication)
        }
    }
}