package com.mohit.weatherapp.data.di

import android.content.Context
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Dagger module that provides location-related dependencies. */
@Module
@InstallIn(SingletonComponent::class)
object LocationModule {

    /**
     * Provides a singleton instance of [FusedLocationProviderClient].
     *
     * @param context Application context used to create location client.
     */
    @Provides
    @Singleton
    fun provideFusedLocationProviderClient(
        @ApplicationContext context: Context
    ): FusedLocationProviderClient {
        return LocationServices.getFusedLocationProviderClient(context)
    }
}
