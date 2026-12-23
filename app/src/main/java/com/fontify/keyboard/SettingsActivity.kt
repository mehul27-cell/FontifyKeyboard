package com.fontify.keyboard

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.*

class SettingsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(0xFFF7F7FB.toInt())
        }
        val title = TextView(this).apply {
            text = "Fontify Keyboard"
            textSize = 28f
            setTextColor(0xFF202033.toInt())
        }
        val subtitle = TextView(this).apply {
            text = "A simple multilingual keyboard starter"
            textSize = 15f
            setPadding(0, 10, 0, 28)
        }
        val enable = Button(this).apply {
            text = "1. Enable Fontify Keyboard"
            setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) }
        }
        val choose = Button(this).apply {
            text = "2. Select Fontify Keyboard"
            setOnClickListener {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.showInputMethodPicker()
            }
        }
        val note = TextView(this).apply {
            text = "Includes letter keys, delete, enter, space, emoji panel, language toggle and basic word suggestions. Use Android settings to enable it."
            textSize = 14f
            setPadding(0, 24, 0, 0)
        }
        layout.addView(title); layout.addView(subtitle); layout.addView(enable); layout.addView(choose); layout.addView(note)
        setContentView(layout)
    }
}
