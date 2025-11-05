// MainActivity.kt
package org.next.level.software.timemoney

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.next.level.software.timemoney.di.coreModule
import org.next.level.software.timemoney.di.domainModule
import org.next.level.software.timemoney.di.getPlatformModule
import org.next.level.software.timemoney.di.infrastructureModule
import org.next.level.software.timemoney.di.presentationModule

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@MainActivity)
            modules(
                getPlatformModule(),
                domainModule,
                infrastructureModule,
                presentationModule,
                coreModule
            )
        }

        setContent {
            App()
        }
    }
}