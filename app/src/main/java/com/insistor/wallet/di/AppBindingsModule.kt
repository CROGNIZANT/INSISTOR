package com.insistor.wallet.di

import com.insistor.domain.AppStarter
import com.insistor.wallet.InsistorAppStarter
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AppBindingsModule {
    @Binds
    abstract fun appStarter(appStarter: InsistorAppStarter): AppStarter
}
