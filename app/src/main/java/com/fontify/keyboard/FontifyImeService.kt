package com.fontify.keyboard

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.graphics.Typeface
import android.view.View
import android.view.ViewGroup
import android.view.Gravity
import android.view.inputmethod.EditorInfo
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class FontifyImeService : InputMethodService() {
    private var emojiMode = false
    private var hindiMode = false
    private lateinit var root: LinearLayout
    private lateinit var suggestionRow: LinearLayout

    override fun onCreateInputView(): View {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(4, 6, 4, 6)
            setBackgroundColor(Color.rgb(232, 234, 242))
        }
        suggestionRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        root.addView(suggestionRow, LinearLayout.LayoutParams(-1, 42))
        renderKeyboard()
        return root
    }

    private fun renderKeyboard() {
        while (root.childCount > 1) root.removeViewAt(1)
        suggestionRow.removeAllViews()
        val suggestions = if (hindiMode) listOf("नमस्ते", "कैसे", "हैं") else listOf("The", "Thanks", "Hello")
        suggestions.forEach { word ->
            val b = key(word, 0xFFFFFFFF.toInt())
            b.setOnClickListener { currentInputConnection.commitText(word, 1) }
            suggestionRow.addView(b, LinearLayout.LayoutParams(0, -1, 1f))
        }
        val rows = if (emojiMode) listOf(
            listOf("😀","😂","🥰","😍","😭","🔥","👍","🙏"),
            listOf("❤️","🎉","😎","🤔","😊","💯","✨","👏")
        ) else if (hindiMode) listOf(
            listOf("अ","आ","इ","ई","उ","ऊ","ए","ऐ"),
            listOf("क","ख","ग","घ","च","छ","ज","झ"),
            listOf("ट","ठ","ड","ढ","त","थ","द","ध")
        ) else listOf(
            listOf("q","w","e","r","t","y","u","i","o","p"),
            listOf("a","s","d","f","g","h","j","k","l"),
            listOf("⇧","z","x","c","v","b","n","m","⌫")
        )
        rows.forEach { chars ->
            val line = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER }
            chars.forEach { ch ->
                val button = key(ch, Color.WHITE)
                button.setOnClickListener {
                    when (ch) {
                        "⌫" -> currentInputConnection.deleteSurroundingText(1, 0)
                        "⇧" -> { }
                        else -> currentInputConnection.commitText(ch, 1)
                    }
                }
                line.addView(button, LinearLayout.LayoutParams(0, 46, 1f).apply { setMargins(2, 3, 2, 3) })
            }
            root.addView(line)
        }
        val bottom = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        addAction(bottom, if (emojiMode) "ABC" else "☺") { emojiMode = !emojiMode; renderKeyboard() }
        addAction(bottom, if (hindiMode) "EN" else "हिं") { hindiMode = !hindiMode; emojiMode = false; renderKeyboard() }
        addAction(bottom, ",") { currentInputConnection.commitText(",", 1) }
        addAction(bottom, "Space", 4f) { currentInputConnection.commitText(" ", 1) }
        addAction(bottom, ".") { currentInputConnection.commitText(".", 1) }
        addAction(bottom, "↵") { currentInputConnection.performEditorAction(currentInputEditorInfo?.imeOptions ?: EditorInfo.IME_ACTION_NONE) }
        root.addView(bottom)
    }

    private fun key(label: String, color: Int) = TextView(this).apply {
        text = label
        textSize = if (label.length > 2) 13f else 19f
        gravity = Gravity.CENTER
        setTextColor(Color.rgb(35, 38, 52))
        setBackgroundColor(color)
        typeface = Typeface.DEFAULT
        elevation = 2f
    }

    private fun addAction(parent: LinearLayout, label: String, weight: Float = 1f, action: () -> Unit) {
        val b = key(label, 0xFFD8DCE8.toInt())
        b.textSize = 15f
        b.setOnClickListener { action() }
        parent.addView(b, LinearLayout.LayoutParams(0, 46, weight).apply { setMargins(2, 3, 2, 3) })
    }
}
