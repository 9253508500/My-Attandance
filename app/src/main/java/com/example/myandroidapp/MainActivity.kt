
package com.example.myandroidapp

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 50, 30, 30)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "My First Android App"
        title.textSize = 28f
        title.setTextColor(Color.BLACK)

        val button = Button(this)
        button.text = "Click Me"

        val message = TextView(this)
        message.textSize = 20f
        message.setTextColor(Color.BLACK)

        button.setOnClickListener {
            message.text = "Hello! My app is working!"
        }

        layout.addView(title)
        layout.addView(button)
        layout.addView(message)

        setContentView(layout)
    }
}
