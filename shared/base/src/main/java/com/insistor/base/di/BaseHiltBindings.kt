package com.insistor.base.di

import com.insistor.base.resource.AndroidResourceProvider
import com.insistor.base.resource.ResourceProvider
import com.insistor.base.threading.DispatchersProvider
import com.insistor.base.threading.InsistorDispatchersProvider
import com.insistor.base.time.TimeConverter
import com.insistor.base.time.TimeProvider
import com.insistor.base.time.impl.DeviceTimeProvider
import com.insistor.base.time.impl.StandardTimeConverter
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface BaseHiltBindings {
    @Binds
    fun dispatchersProvider(impl: InsistorDispatchersProvider): DispatchersProvider

    @Binds
    fun bindTimezoneProvider(impl: DeviceTimeProvider): TimeProvider

    @Binds
    fun bindTimeConverter(impl: StandardTimeConverter): TimeConverter

    @Binds
    fun resourceProvider(impl: AndroidResourceProvider): ResourceProvider
}