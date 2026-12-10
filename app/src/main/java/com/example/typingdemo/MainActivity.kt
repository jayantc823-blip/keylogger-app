package com.example.typingdemo

import android.app.Activity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

/** A visible, in-app-only typing demo. Text is never persisted or sent anywhere. */
class MainActivity : Activity() {
    private lateinit var input: EditText
    private lateinit var counter: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val padding = (20 * resources.displayMetrics.density).toInt()
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
            gravity = Gravity.TOP
        }

        val title = TextView(this).apply {
            text = getString(R.string.title)
            textSize = 24f
            setTextColor(0xFF202124.toInt())
        }
        content.addView(title, matchWidth())

        val note = TextView(this).apply {
            text = getString(R.string.privacy_note)
            textSize = 15f
            setPadding(0, padding / 2, 0, padding)
        }
        content.addView(note, matchWidth())

        input = EditText(this).apply {
            hint = getString(R.string.input_hint)
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE or
                android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
            gravity = Gravity.TOP or Gravity.START
            minLines = 5
            setPadding(padding / 2, padding / 2, padding / 2, padding / 2)
        }
        content.addView(input, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ))

        counter = TextView(this).apply {
            textSize = 14f
            setPadding(0, padding / 2, 0, padding / 2)
            contentDescription = getString(R.string.counter_accessibility)
        }
        content.addView(counter, matchWidth())

        val clearButton = Button(this).apply {
            text = getString(R.string.clear)
            setOnClickListener { input.text?.clear() }
        }
        content.addView(clearButton, matchWidth())

        setContentView(content)
        updateCounter(0)
        input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateCounter(s?.length ?: 0)
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
    }

    private fun updateCounter(length: Int) {
        counter.text = getString(R.string.character_count, length)
    }

    private fun matchWidth() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}
