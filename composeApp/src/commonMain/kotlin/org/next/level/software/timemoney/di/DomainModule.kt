package org.next.level.software.timemoney.di

import org.koin.core.module.Module
import org.koin.dsl.module
import org.next.level.software.timemoney.features.auth.domain.repository.AuthRepository
import org.next.level.software.timemoney.features.auth.domain.usecase.LoginUseCase
import org.next.level.software.timemoney.features.auth.domain.usecase.LogoutUseCase
import org.next.level.software.timemoney.features.auth.domain.usecase.RegisterUserUseCase
import org.next.level.software.timemoney.features.auth.infrastructure.repository.AuthRepositoryImpl
import org.next.level.software.timemoney.features.core.domain.repository.preferences.PreferencesStorageRepository
import org.next.level.software.timemoney.features.core.domain.repository.token.TokenRepository
import org.next.level.software.timemoney.features.core.domain.usecase.GetTokenAndRefreshUseCase
import org.next.level.software.timemoney.features.core.domain.usecase.SaveTokenAndRefreshUseCase
import org.next.level.software.timemoney.features.core.infrastructure.repository.preferences.PreferencesStorageRepositoryImpl
import org.next.level.software.timemoney.features.core.infrastructure.repository.token.TokenRepositoryImpl
import org.next.level.software.timemoney.features.onboarding.domain.usecases.onboarding.SaveOnboardingStatusUseCase
import org.next.level.software.timemoney.features.splash.domain.usecases.onboarding.GetOnboardingStatusUseCase
import org.next.level.software.timemoney.features.splash.domain.usecases.theme.GetThemeCurrentUseCase
import org.next.level.software.timemoney.features.splash.domain.usecases.theme.SaveThemeStatusUseCase
import org.next.level.software.timemoney.features.splash.domain.usecases.token.GetTokenUseCase
import org.next.level.software.timemoney.features.user.domain.repository.UserRepository
import org.next.level.software.timemoney.features.user.domain.usecase.GetUserByIdUseCase
import org.next.level.software.timemoney.features.user.domain.usecase.SaveUserCase
import org.next.level.software.timemoney.features.user.infrastructure.repository.UserRepositoryImpl


val domainModule: Module = module {
    // Repositories
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
    single<UserRepository> { UserRepositoryImpl(get(), get()) }
    single<PreferencesStorageRepository> { PreferencesStorageRepositoryImpl(get()) }
    single<TokenRepository> { TokenRepositoryImpl(get()) }

    single { SaveUserCase(get()) }
    single { LoginUseCase(get()) }
    single { LogoutUseCase(get()) }
    single { GetTokenUseCase(get()) }

    single { GetOnboardingStatusUseCase(get()) }
    single { SaveOnboardingStatusUseCase(get()) }

    single { GetThemeCurrentUseCase(get()) }
    single { SaveThemeStatusUseCase(get()) }

    single { RegisterUserUseCase(get(), get()) }

    single { SaveTokenAndRefreshUseCase(get()) }
    single { GetTokenAndRefreshUseCase(get()) }

    single { GetUserByIdUseCase(get()) }

}
