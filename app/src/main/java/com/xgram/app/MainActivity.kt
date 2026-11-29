
package com.xgram.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private lateinit var root: LinearLayout
    private lateinit var content: LinearLayout
    private lateinit var header: TextView

    private val white = Color.WHITE
    private val gray = Color.LTGRAY
    private val blue = Color.rgb(100, 160, 255)
    private val black = Color.rgb(12, 12, 22)

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    private fun glassBackground(): GradientDrawable {
        return GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            intArrayOf(
                Color.argb(105, 150, 170, 220),
                Color.argb(45, 70, 80, 120),
                Color.argb(85, 120, 100, 160)
            )
        ).apply {
            cornerRadius = dp(24).toFloat()
            setStroke(
                dp(1),
                Color.argb(110, 255, 255, 255)
            )
        }
    }

    private fun bg(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun label(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            gravity = Gravity.CENTER_VERTICAL
        }
    }

    private fun button(
        value: String,
        action: () -> Unit
    ): TextView {
        return label(value, 15f, white).apply {
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = glassBackground()
            setOnClickListener { action() }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = black
        window.navigationBarColor = black

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(30), dp(18), dp(15))
            setBackground(
                GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    intArrayOf(
                        Color.rgb(35, 45, 80),
                        Color.rgb(12, 12, 22),
                        Color.rgb(55, 35, 75)
                    )
                )
            )
        }

        header = label("XGram", 30f, white, true).apply {
            setPadding(dp(16), 0, dp(16), 0)
            background = glassBackground()
        }

        root.addView(
            header,
            LinearLayout.LayoutParams(-1, dp(65)).apply {
                bottomMargin = dp(16)
            }
        )

        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        root.addView(
            content,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            background = glassBackground()
            setPadding(dp(4), dp(4), dp(4), dp(4))
        }

        listOf("Home", "Chats", "Calls", "Settings").forEach { page ->
            val item = label(page, 12f, white).apply {
                gravity = Gravity.CENTER
                setOnClickListener { showPage(page) }
            }

            nav.addView(
                item,
                LinearLayout.LayoutParams(0, dp(54), 1f)
            )
        }

        root.addView(
            nav,
            LinearLayout.LayoutParams(-1, dp(62)).apply {
                topMargin = dp(12)
            }
        )

        setContentView(root)
        showPage("Home")
    }

    private fun showPage(page: String) {

        header.text = when (page) {
            "Home" -> "XGram"
            else -> page
        }

        content.removeAllViews()

        when (page) {

            "Home" -> {

                content.addView(
                    label("Welcome to XGram", 22f, white, true)
                )

                content.addView(
                    label(
                        "Your messages, all in one place.",
                        14f,
                        gray
                    )
                )

                content.addView(
                    button("Open Chats") {
                        showPage("Chats")
                    },
                    LinearLayout.LayoutParams(-1, dp(55)).apply {
                        topMargin = dp(25)
                    }
                )
            }

            "Chats" -> {

                content.addView(
                    label("Messages", 22f, white, true)
                )

                val search = EditText(this).apply {
                    hint = "Search chats"
                    setHintTextColor(gray)
                    setTextColor(white)
                    textSize = 15f
                    setSingleLine(true)
                    background = glassBackground()
                    setPadding(dp(15), 0, dp(15), 0)
                }

                content.addView(
                    search,
                    LinearLayout.LayoutParams(-1, dp(50)).apply {
                        topMargin = dp(15)
                        bottomMargin = dp(15)
                    }
                )

                val names = listOf(
                    "Alex" to "Hey! What's up?",
                    "Sarah" to "Sent you a photo",
                    "David" to "See you tomorrow!",
                    "Emma" to "Thank you ❤️",
                    "Michael" to "Good morning!"
                )

                names.forEach { chat ->

                    val card = LinearLayout(this).apply {
                        orientation = LinearLayout.HORIZONTAL
                        gravity = Gravity.CENTER_VERTICAL
                        setPadding(dp(14), dp(8), dp(14), dp(8))
                        background = glassBackground()
                        setOnClickListener {
                            openChat(chat.first)
                        }
                    }

                    val avatar = TextView(this).apply {
                        text = chat.first.take(1)
                        textSize = 20f
                        setTextColor(white)
                        gravity = Gravity.CENTER
                        background = bg(blue, 50)
                    }

                    card.addView(
                        avatar,
                        LinearLayout.LayoutParams(dp(48), dp(48))
                    )

                    val details = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        setPadding(dp(12), 0, 0, 0)

                        addView(
                            label(chat.first, 16f, white, true)
                        )

                        addView(
                            label(chat.second, 13f, gray)
                        )
                    }

                    card.addView(
                        details,
                        LinearLayout.LayoutParams(0, -2, 1f)
                    )

                    content.addView(
                        card,
                        LinearLayout.LayoutParams(-1, dp(70)).apply {
                            bottomMargin = dp(9)
                        }
                    )
                }
            }

            "Calls" -> {

                content.addView(
                    label("Recent Calls", 22f, white, true)
                )

                content.addView(
                    label("No calls yet", 15f, gray)
                )

                content.addView(
                    button("Start a call") {
                        Toast.makeText(
                            this,
                            "Call feature coming soon",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    LinearLayout.LayoutParams(-1, dp(55)).apply {
                        topMargin = dp(20)
                    }
                )
            }

            "Settings" -> {

                content.addView(
                    label("Settings", 22f, white, true)
                )

                listOf(
                    "My Profile",
                    "Notifications",
                    "Privacy & Security",
                    "Appearance",
                    "About XGram"
                ).forEach { setting ->

                    content.addView(
                        button(setting) {
                            Toast.makeText(
                                this,
                                "$setting coming soon",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        LinearLayout.LayoutParams(-1, dp(55)).apply {
                            topMargin = dp(10)
                        }
                    )
                }
            }
        }
    }

    private fun openChat(name: String) {

        content.removeAllViews()
        header.text = name

        content.addView(
            button("← Back to Chats") {
                showPage("Chats")
            },
            LinearLayout.LayoutParams(-1, dp(48)).apply {
                bottomMargin = dp(12)
            }
        )

        content.addView(
            label("Chat with $name", 20f, white, true)
        )

        val messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(
            messages,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        val input = EditText(this).apply {
            hint = "Message..."
            setHintTextColor(gray)
            setTextColor(white)
            setSingleLine(true)
            background = glassBackground()
            setPadding(dp(15), 0, dp(15), 0)
        }

        val send = button("Send") {

            val message = input.text.toString().trim()

            if (message.isNotEmpty()) {

                messages.addView(
                    label("You: $message", 15f, white),
                    LinearLayout.LayoutParams(-1, dp(45))
                )

                input.text.clear()
            }
        }

        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL

            addView(
                input,
                LinearLayout.LayoutParams(0, dp(52), 1f)
            )

            addView(
                send,
                LinearLayout.LayoutParams(dp(85), dp(52))
            )
        }

        content.addView(bar)
    }
}
