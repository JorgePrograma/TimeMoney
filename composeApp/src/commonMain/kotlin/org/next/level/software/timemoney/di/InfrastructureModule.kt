package org.next.level.software.timemoney.di

import org.koin.core.module.Module
import org.koin.dsl.module
import org.next.level.software.timemoney.features.auth.infrastructure.datasource.AuthDatasource
import org.next.level.software.timemoney.features.auth.infrastructure.datasource.AuthDatasourceImpl
import org.next.level.software.timemoney.features.auth.infrastructure.mapper.AccountMapper
import org.next.level.software.timemoney.features.core.infrastructure.datasource.preferences.PreferencesStorageDatasource
import org.next.level.software.timemoney.features.core.infrastructure.datasource.preferences.PreferencesStorageDatasourceImpl
import org.next.level.software.timemoney.features.core.infrastructure.datasource.secure.SecureStorageDatasource
import org.next.level.software.timemoney.features.core.infrastructure.datasource.secure.SecureStorageDatasourceImpl
import org.next.level.software.timemoney.features.user.infrastructure.datasource.UserDataSource
import org.next.level.software.timemoney.features.user.infrastructure.datasource.remote.UserRemoteDataSourceImpl
import org.next.level.software.timemoney.features.user.infrastructure.mapper.UserMapper


val infrastructureModule: Module = module {
    single<AccountMapper> { AccountMapper() }
    single<UserMapper> { UserMapper() }

    single<AuthDatasource> { AuthDatasourceImpl() }
    single<UserDataSource> { UserRemoteDataSourceImpl() }

    single<SecureStorageDatasource> { SecureStorageDatasourceImpl(get()) }
    single<PreferencesStorageDatasource> { PreferencesStorageDatasourceImpl(get()) }
}
