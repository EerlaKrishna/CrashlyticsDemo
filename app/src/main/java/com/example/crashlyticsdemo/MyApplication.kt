package com.example.crashlyticsdemo

import android.app.Application
import com.newrelic.agent.android.NewRelic

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        NewRelic.withApplicationToken(

            "AA31b8e339de282139eb46d32af25418fdf6b3a75c-NRMA"

        ).start(this.applicationContext)
    }
}