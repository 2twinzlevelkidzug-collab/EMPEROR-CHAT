package com.emperor.chat

import android.os.Bundle
import android.view.Gravity
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val chatList = findViewById<LinearLayout>(R.id.chatList)
        val chatScroll = findViewByById<ScrollView>(R.id.chatScroll)
        val messageInput = findViewById<EditText>(R.id.messageInput)
        val sendButton = findViewById<Button>(R.id.sendButton)

        addMessage(chatList, "Welcome to Emperor Chat.", false)

        fun sendMessage() {
            val message = messageInput.text.toString().trim()
            if (message.isEmpty()) return

            addMessage(chatList, message, true)
            messageInput.text.clear()
            addMessage(chatList, "Your message has been received.", false)
            chatScroll.post { chatScroll.fullScroll(ScrollView.FOCUS_DOWN) }
        }

        sendButton.setOnClickListener { sendMessage() }
        messageInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                sendMessage()
                true
            } else {
                false
            }
        }
    }

    private fun addMessage(container: LinearLayout, text: String, isOutgoing: Boolean) {
        val bubble = TextView(this).apply {
            this.text = text
            textSize = 16f
            setPadding(32)
            setTextColor(if (isOutgoing) 0xFF17120A.toInt() else 0xFFFFF7E0.toInt())
            setBackgroundColor(if (isOutgoing) 0xFFD4AF37.toInt() else 0xFF3A3020.toInt())
        }

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = if (isOutgoing) Gravity.END else Gravity.START
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.bottomMargin = 16
            layoutParams = params
        }

        val bubbleParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        bubbleParams.width = 0
        bubbleParams.weight = 1f
        bubble.layoutParams = bubbleParams
        row.addView(bubble)

        val rowParams = bubble.layoutParams as LinearLayout.LayoutParams
        if (isOutgoing) {
            rowParams.leftMargin = 96
        } else {
            rowParams.rightMargin = 96
        }

        container.addView(row)
    }
}
