package org.next.level.software.timemoney.di

import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory
import com.liftric.kvault.KVault
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import org.koin.core.module.Module
import org.koin.dsl.module
import org.next.level.software.timemoney.features.core.common.constants.Constants

actual fun getPlatformModule(): Module = module {

    single {
        KVault(
            context = get(), fileName = Constants.AppNameSecureStorage
        )
    }

    single<Settings> {
        SharedPreferencesSettings.Factory(get()).create(Constants.AppNamePreferencesStorage)
    }

    single<FirebaseAppCheck> {
        if (FirebaseApp.getApps(get()).isEmpty()) {
            FirebaseApp.initializeApp(get())
        }

        FirebaseAppCheck.getInstance().apply {
            installAppCheckProviderFactory(
                PlayIntegrityAppCheckProviderFactory.getInstance()
            )
        }
    }
}
