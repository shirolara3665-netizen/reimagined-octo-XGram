
package com.xgram.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private fun background(color: Int, radius: Float): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER_VERTICAL
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val black = Color.rgb(10, 10, 15)
        val white = Color.WHITE
        val gray = Color.LTGRAY
        val blue = Color.rgb(80, 150, 255)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 35, 22, 15)
            setBackgroundColor(black)
        }

        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
        }

        val title = text("XGram", 32f, white, true)
        header.addView(title, LinearLayout.LayoutParams(0, 65, 1f))

        val profile = text("●", 28f, blue)
        profile.gravity = Gravity.CENTER
        header.addView(profile, LinearLayout.LayoutParams(48, 48))

        root.addView(header)

        val subtitle = text("Messages", 15f, gray)
        root.addView(subtitle)

        val search = text("⌕   Search", 16f, gray)
        search.setPadding(16, 0, 16, 0)
        search.background = background(
            Color.rgb(35, 35, 45), 28f
        )
        root.addView(
            search,
            LinearLayout.LayoutParams(
                -1, 50
            ).apply {
                topMargin = 22
                bottomMargin = 22
            }
        )

        val chats = listOf(
            "Alex" to "Hey! What's up?",
            "Sarah" to "Sent you a photo",
            "David" to "See you tomorrow!",
            "Emma" to "Thank you ❤️",
            "Michael" to "Good morning!"
        )

        chats.forEachIndexed { index, chat ->
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(5, 12, 5, 12)
            }

            val avatar = TextView(this).apply {
                text = chat.first.take(1)
                textSize = 22f
                setTextColor(white)
                gravity = Gravity.CENTER
                background = background(
                    Color.rgb(45 + index * 10, 65, 110),
                    50f
                )
            }

            item.addView(
                avatar,
                LinearLayout.LayoutParams(52, 52)
            )

            val details = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(14, 0, 0, 0)
            }

            details.addView(
                text(chat.first, 17f, white, true)
            )
            details.addView(
                text(chat.second, 14f, gray)
            )

            item.addView(
                details,
                LinearLayout.LayoutParams(0, -2, 1f)
            )

            root.addView(item)
        }

        val space = android.view.View(this)
        root.addView(
            space,
            LinearLayout.LayoutParams(0, 0, 1f)
        )

        val nav = text(
            "   ◉ Chats          ◉ Calls          ◉ Settings   ",
            14f,
            white
        )
        nav.gravity = Gravity.CENTER
        nav.background = background(
            Color.rgb(40, 40, 55), 35f
        )

        root.addView(
            nav,
            LinearLayout.LayoutParams(-1, 60)
        )

        setContentView(root)
    }
}
