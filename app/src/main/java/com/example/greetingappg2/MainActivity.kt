package com.example.greetingappg2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // WE START WORKING HERE, WE DON'T TOUCH THE AUTOMATICALLY GENERATED CODE
        // first we declare a new variable to interface with the relevant UI component
        // then we use a built-in method called findViewById to locate relevant item
        // we need to specify the type of item in <these brackets>, followed by the name (in.these.brackets)
        var lblHeading = findViewById<TextView>(R.id.lblHeading)
        var txtInput = findViewById<EditText>(R.id.txtInput)
        var lblOutput = findViewById<TextView>(R.id.lblOutput)
        var btnView = findViewById<Button>(R.id.btnView)
    }
}