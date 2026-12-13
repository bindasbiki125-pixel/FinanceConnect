package com.financeconnect.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val blue = Color.rgb(21, 101, 192)
        val white = Color.WHITE

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(Color.rgb(245, 248, 255))

        val header = LinearLayout(this)
        header.orientation = LinearLayout.VERTICAL
        header.setPadding(24, 45, 24, 35)
        header.setBackgroundColor(blue)

        val title = TextView(this)
        title.text = "Finance Connect"
        title.textSize = 28f
        title.setTextColor(white)
        title.setTypeface(null, Typeface.BOLD)

        val subtitle = TextView(this)
        subtitle.text = "Your Finance, Our Connection"
        subtitle.textSize = 15f
        subtitle.setTextColor(white)

        header.addView(title)
        header.addView(subtitle)
        root.addView(header)

        val content = LinearLayout(this)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(20, 25, 20, 20)

        fun addCard(heading: String, description: String) {
            val card = LinearLayout(this)
            card.orientation = LinearLayout.VERTICAL
            card.setPadding(20, 18, 20, 18)
            card.setBackgroundColor(white)

            val h = TextView(this)
            h.text = heading
            h.textSize = 20f
            h.setTextColor(blue)
            h.setTypeface(null, Typeface.BOLD)

            val d = TextView(this)
            d.text = description
            d.textSize = 14f
            d.setTextColor(Color.DKGRAY)

            card.addView(h)
            card.addView(d)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.bottomMargin = 16
            content.addView(card, params)
        }

        addCard("Welcome!", "Welcome to Finance Connect.")
        addCard("Loan Information", "Explore finance and loan services.")
        addCard("Customer Support", "We are here to help you.")
        addCard("Contact Us", "Connect with our team.")

        val bengali = TextView(this)
        bengali.text = "আপনার আর্থিক সহযোগিতায় আমরা পাশে আছি।"
        bengali.textSize = 17f
        bengali.setTextColor(blue)
        bengali.gravity = Gravity.CENTER
        bengali.setPadding(10, 20, 10, 20)
        content.addView(bengali)

        val scroll = ScrollView(this)
        scroll.addView(content)

        root.addView(scroll)
        setContentView(root)
    }
}
