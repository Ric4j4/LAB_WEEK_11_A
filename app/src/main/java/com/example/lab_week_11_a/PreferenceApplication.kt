package com.example.lab_week_11_a

import android.app.Application
import android.content.Context

class PreferenceApplication : Application() {
    lateinit var preferenceWrapper: PreferenceWrapper
        private set

    override fun onCreate() {
        super.onCreate()

        val sharedPrefs = getSharedPreferences("prefs", Context.MODE_PRIVATE)
        preferenceWrapper = PreferenceWrapper(sharedPrefs)
    }
}
