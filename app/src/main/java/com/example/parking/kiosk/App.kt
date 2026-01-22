package com.example.parking.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("barrier-booth", "engine ready=$ok ($message)") }
    }
}
