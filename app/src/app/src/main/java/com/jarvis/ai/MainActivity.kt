package com.jarvis.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 40, 30, 40)
        layout.setBackgroundColor(Color.rgb(5, 12, 25))

        val title = TextView(this)
        title.text = "J.A.R.V.I.S"
        title.textSize = 36f
        title.setTextColor(Color.CYAN)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "PERSONAL AI ASSISTANT"
        subtitle.textSize = 15f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "नमस्ते सलमान! मैं जार्विस हूँ।"
        status.textSize = 19f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "🎙 हिंदी में बोलें"

        button.setOnClickListener {
            status.text = "नमस्ते! वॉइस सुविधा जल्द जोड़ी जाएगी।"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
