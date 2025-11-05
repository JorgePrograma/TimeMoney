package org.next.level.software.timemoney.di

import org.koin.core.module.Module
import org.koin.dsl.module
import org.next.level.software.timemoney.features.auth.presentation.screen.login.LoginViewModel
import org.next.level.software.timemoney.features.auth.presentation.screen.register.RegisterUserViewModel
import org.next.level.software.timemoney.features.onboarding.OnboardingViewModel
import org.next.level.software.timemoney.features.splash.presentation.screen.SplashViewModel
import org.next.level.software.timemoney.features.user.presentation.screen.profile.ProfileViewModel


val presentationModule: Module = module {
    single { SplashViewModel(get(), get()) }
    single { LoginViewModel(get(), get(), get()) }
    single { RegisterUserViewModel(get()) }
    single { OnboardingViewModel(get()) }
    single { ProfileViewModel(get(), get()) }
}
