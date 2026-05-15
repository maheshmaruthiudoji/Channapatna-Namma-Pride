package com.example.channapatnanammapride

import android.app.Application
import com.google.firebase.FirebaseApp

class ChannapatnaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
