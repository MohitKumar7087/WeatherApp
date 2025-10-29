package com.mohit.weatherapp.data.di

import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/** Dagger module that provides Firebase authentication dependencies. */
@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    /** Provides a singleton instance of [FirebaseAuth]. */
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()
}
