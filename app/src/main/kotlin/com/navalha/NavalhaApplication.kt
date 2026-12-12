package com.navalha

import android.app.Application
import com.navalha.di.AppContainer

class NavalhaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
