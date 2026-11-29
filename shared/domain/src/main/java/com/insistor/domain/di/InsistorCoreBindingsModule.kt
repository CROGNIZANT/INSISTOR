package com.insistor.domain.di

import com.insistor.domain.features.Features
import com.insistor.domain.features.InsistorFeatures
import dagger.Binds
import dagger.Module
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface InsistorCoreBindingsModule {
    @Binds
    fun bindFeatures(features: InsistorFeatures): Features
}

@EntryPoint
@InstallIn(SingletonComponent::class)
interface FeaturesEntryPoint {
    fun getFeatures(): Features
}
