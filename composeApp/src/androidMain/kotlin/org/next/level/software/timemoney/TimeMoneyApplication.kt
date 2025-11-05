package org.next.level.software.timemoney

import android.app.Application
import android.content.Context

class TimeMoneyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        appContext = applicationContext

    }

    companion object {
        lateinit var appContext: Context
            private set
    }
}