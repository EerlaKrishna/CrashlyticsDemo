package com.example.crashlyticsdemo

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.crashlytics.FirebaseCrashlytics

class MainActivity : AppCompatActivity() {
    private lateinit var crashButton:Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        FirebaseCrashlytics.getInstance().log("App started")

         crashButton=findViewById(R.id.crashButton)

        crashButton.setOnClickListener {
            throw RuntimeException("Test Crash") // Force a crash
        }

        val nullPointerButton=findViewById<Button>(R.id.nullPointerButton)
        nullPointerButton.setOnClickListener {
            val textString : String?=null
            val length = textString!!.length
        }
    }
}