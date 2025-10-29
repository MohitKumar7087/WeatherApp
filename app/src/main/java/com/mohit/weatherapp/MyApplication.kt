package com.mohit.weatherapp

import android.app.Application
import com.google.firebase.FirebaseApp
import dagger.hilt.android.HiltAndroidApp
/**
 * Application class for initializing Hilt and Firebase.
 */
@HiltAndroidApp
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        /**
         * Initializes Firebase when the application starts.
         */
        FirebaseApp.initializeApp(this)

    }
}