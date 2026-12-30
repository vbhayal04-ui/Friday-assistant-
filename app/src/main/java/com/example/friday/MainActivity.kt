package com.example.friday

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.view.Gravity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this).apply {
            text = "FRIDAY AI"
            textSize = 32f
            setTextColor(android.graphics.Color.CYAN)
            gravity = Gravity.CENTER
        }
        setContentView(textView)
    }
}
