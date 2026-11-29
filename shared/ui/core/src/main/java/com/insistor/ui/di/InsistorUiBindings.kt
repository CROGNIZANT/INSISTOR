package com.insistor.ui.di

import com.insistor.ui.time.DevicePreferences
import com.insistor.ui.time.TimeFormatter
import com.insistor.ui.time.impl.AndroidDateTimePicker
import com.insistor.ui.time.impl.AndroidDevicePreferences
import com.insistor.ui.time.impl.DateTimePicker
import com.insistor.ui.time.impl.InsistorTimeFormatter
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface InsistorUiBindings {
    @Binds
    fun timeFormatter(impl: InsistorTimeFormatter): TimeFormatter

    @Binds
    fun deviceTimePreferences(impl: AndroidDevicePreferences): DevicePreferences

    @Binds
    fun dateTimePicker(impl: AndroidDateTimePicker): DateTimePicker
}